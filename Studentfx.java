package proj1;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;


import java.util.Optional;

public class Studentfx {


    public Button insertStudent() {
        Button insertButton = new Button("Insert");
        insertButton.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-color: #4CAF50; -fx-text-fill: white;");
        insertButton.setOnAction(e -> {
            Stage insertStage = new Stage();
            GridPane grid = new GridPane();
            grid.setStyle("-fx-background-color: white;");
            grid.setVgap(10);
            grid.setHgap(10);


            TextField idText = new TextField();
            idText.setPrefWidth(150);
            idText.setMaxWidth(150);
            idText.setMinWidth(150);

            TextField nameText = new TextField();
            nameText.setPrefWidth(150);
            nameText.setMaxWidth(150);
            nameText.setMinWidth(150);

            TextField tawjihiText = new TextField();
            tawjihiText.setPrefWidth(150);
            tawjihiText.setMaxWidth(150);
            tawjihiText.setMinWidth(150);

            TextField placementText = new TextField();
            placementText.setPrefWidth(150);
            placementText.setMaxWidth(150);
            placementText.setMinWidth(150);

            TextField chosenText = new TextField();
            chosenText.setPrefWidth(150);
            chosenText.setMaxWidth(150);
            chosenText.setMinWidth(150);

            ComboBox<String> eligibleMajorsCombo = new ComboBox<>();
            eligibleMajorsCombo.setPromptText("Eligible Majors");


            Label admissionStatusLabel = new Label();
            admissionStatusLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: blue; -fx-font-weight: bold;");
            admissionStatusLabel.setPrefWidth(250);
            admissionStatusLabel.setWrapText(true);


            Label idLabel = new Label("ID");
            idLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: black; -fx-font-weight: bold;");
            Label nameLabel = new Label("Student Name");
            nameLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: black; -fx-font-weight: bold;");
            Label tawjihiLabel = new Label("Tawjihi Grade");
            tawjihiLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: black; -fx-font-weight: bold;");
            Label placementLabel = new Label("Placement Test Grade");
            placementLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: black; -fx-font-weight: bold;");
            Label chosenLabel = new Label("Chosen Major");
            chosenLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: black; -fx-font-weight: bold;");

            VBox admissionBox = new VBox(admissionStatusLabel);
            grid.add(idLabel, 0, 0);
            grid.add(idText, 1, 0);
            grid.add(nameLabel, 0, 1);
            grid.add(nameText, 1, 1);
            grid.add(tawjihiLabel, 0, 2);
            grid.add(tawjihiText, 1, 2);
            grid.add(placementLabel, 0, 3);
            grid.add(placementText, 1, 3);
            grid.add(chosenLabel, 0, 4);
            grid.add(chosenText, 1, 4);
            grid.add(eligibleMajorsCombo, 1, 5);
            grid.add(admissionBox, 1, 6);


            eligibleMajorsCombo.setOnAction(ev -> {
                String selectedMajor = eligibleMajorsCombo.getSelectionModel().getSelectedItem();
                if (selectedMajor != null) {
                    chosenText.setText(selectedMajor);
                }
            });

            Button addButton = new Button("ADD");
            addButton.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-weight: bold;");

            addButton.setOnAction(ev -> {
                String studentID = idText.getText().trim();
                String name = nameText.getText().trim();
                double tawjihiGrade;
                double placementGrade;


                try {
                    tawjihiGrade = Double.parseDouble(tawjihiText.getText().trim());
                    if (tawjihiGrade < 0 || tawjihiGrade > 100) {
                        showAlert("Invalid Input", "Tawjihi Grade must be between 0 and 100.");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    showAlert("Invalid Input", "Tawjihi Grade must be a number.");
                    return;
                }


                try {
                    placementGrade = Double.parseDouble(placementText.getText().trim());
                    if (placementGrade < 0 || placementGrade > 100) {
                        showAlert("Invalid Input", "Placement Test Grade must be between 0 and 100.");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    showAlert("Invalid Input", "Placement Test Grade must be a number.");
                    return;
                }

                if (studentID.isEmpty() || name.isEmpty() || chosenText.getText().isEmpty()) {
                    showAlert("Input Error", "All fields must be filled.");
                    return;
                }
                if (Main.Slist.Search(studentID) != null) {
                    showAlert("ID Exists", "Student ID already exists. Please use a different ID.");
                    return;
                }


                Major major = Main.list.Search(chosenText.getText());
                if (major == null) {
                    showAlert("Failed", "No major found!");
                    return;
                }

                Student tempStudent = new Student(studentID, name, tawjihiGrade, placementGrade, chosenText.getText(), 0);
                double admissionMark = major.calcAdmissionMark(tempStudent);


                admissionStatusLabel.setText("Admission Mark: " + admissionMark);


                if (!major.validated(tempStudent)) {
                    admissionStatusLabel.setText("Admission Mark: " + admissionMark + " - Not Accepted for " + chosenText.getText());
                    showAlert("Ineligible", "Student does not meet the admission criteria for the chosen major.");


                    eligibleMajorsCombo.getItems().clear();
                    Mnode current = Main.list.getFirst();
                    if (current != null) {
                        do {
                            if (current.getData().validated(tempStudent)) {
                                eligibleMajorsCombo.getItems().add(current.getData().getMajorName());
                            }
                            current = current.getNext();
                        } while (current != Main.list.getFirst());
                    }

                    if (eligibleMajorsCombo.getItems().isEmpty()) {
                        showAlert("No Eligible Majors", "Student does not qualify for any available major.");
                    } else {
                        eligibleMajorsCombo.setVisible(true);
                    }


                    return;
                }


                admissionStatusLabel.setText("Admission Mark: " + admissionMark + " - Accepted for " + chosenText.getText());

                Student newStudent = new Student(studentID, name, tawjihiGrade, placementGrade, chosenText.getText(), admissionMark);
                Main.Slist.addSort(newStudent);
                major.getStudentlist().addSort(newStudent);
                Main.fillStudentTableView(Main.tableView);
                showAlert("Success", "Student added successfully!");

                insertStage.close();
            });

            grid.add(addButton, 1, 7);
            Scene scene = new Scene(grid, 400, 350);
            insertStage.setTitle("Insert Student");
            insertStage.setScene(scene);
            insertStage.show();
        });

        return insertButton;
    }
    public Button updateStudent() {
        Button updateButton = new Button("Update Student");
        updateButton.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");

        updateButton.setOnAction(e -> {
            Stage updateStage = new Stage();
            GridPane grid = new GridPane();
            grid.setVgap(10);
            grid.setHgap(10);

            TextField idText = new TextField();
            TextField nameText = new TextField();
            TextField tawjihiText = new TextField();
            TextField placementText = new TextField();
            TextField majorTextField = new TextField();
            ComboBox<String> majorComboBox = new ComboBox<>();
            Label admissionMarkLabel = new Label("Admission Mark: ");

            grid.add(new Label("Student ID"), 0, 0);
            grid.add(idText, 1, 0);
            grid.add(new Label("Student Name"), 0, 1);
            grid.add(nameText, 1, 1);
            grid.add(new Label("Tawjihi Grade"), 0, 2);
            grid.add(tawjihiText, 1, 2);
            grid.add(new Label("Placement Test Grade"), 0, 3);
            grid.add(placementText, 1, 3);
            grid.add(new Label("Chosen Major"), 0, 4);
            grid.add(majorTextField, 1, 4);
            grid.add(majorComboBox, 1, 5);
            grid.add(admissionMarkLabel, 0, 6, 2, 1);

            Button searchButton = new Button("Search");
            searchButton.setOnAction(ev -> {
                String studentID = idText.getText().trim();
                if (!studentID.isEmpty()) {
                    Snode found = Main.Slist.Search(studentID);
                    if (found != null) {
                        nameText.setText(found.getData().getStudentName());
                        tawjihiText.setText(String.valueOf(found.getData().getTawjihiGrade()));
                        placementText.setText(String.valueOf(found.getData().getPlacementTestGrade()));
                        String chosenMajor = found.getData().getChosenMajor();
                        majorTextField.setText(chosenMajor);

                        Major selectedMajor = Main.list.Search(chosenMajor);
                        double admissionMark = selectedMajor.calcAdmissionMark(found.getData());
                        admissionMarkLabel.setText("Admission Mark: " + admissionMark);

                        majorComboBox.getItems().clear();
                        Mnode currentMajor = Main.list.getFirst();
                        if (currentMajor != null) {
                            do {
                                if (currentMajor.getData().validated(found.getData())) {
                                    majorComboBox.getItems().add(currentMajor.getData().getMajorName());
                                }
                                currentMajor = currentMajor.getNext();
                            } while (currentMajor != null && currentMajor != Main.list.getFirst());
                        }
                    } else {
                        clearFields(nameText, tawjihiText, placementText, majorTextField, majorComboBox, admissionMarkLabel);
                    }
                } else {
                    clearFields(nameText, tawjihiText, placementText, majorTextField, majorComboBox, admissionMarkLabel);
                }
            });

            grid.add(searchButton, 1, 7);

            majorComboBox.setOnAction(event -> {
                String selectedMajor = majorComboBox.getSelectionModel().getSelectedItem();
                if (selectedMajor != null) {
                    majorTextField.setText(selectedMajor);
                }
            });

            Button updateBtn = new Button("Update");
            updateBtn.setOnAction(ev -> {
                if (nameText.getText().isEmpty() || tawjihiText.getText().isEmpty() ||
                        placementText.getText().isEmpty() || majorTextField.getText().isEmpty()) {
                    showAlert("Input Error", "All fields must be filled.");
                    return;
                }

                String studentID = idText.getText().trim();
                Snode found = Main.Slist.Search(studentID);
                if (found == null) {
                    showAlert("Not Found", "Student ID does not exist.");
                    return;
                }

                try {
                    double tawjihiGrade = Double.parseDouble(tawjihiText.getText().trim());
                    double placementGrade = Double.parseDouble(placementText.getText().trim());

                    if (tawjihiGrade < 0 || tawjihiGrade > 100) {
                        showAlert("Invalid Grade", "Tawjihi Grade must be between 0 and 100.");
                        return;
                    }
                    if (placementGrade < 0 || placementGrade > 100) {
                        showAlert("Invalid Grade", "Placement Test Grade must be between 0 and 100.");
                        return;
                    }


                    String oldMajorName = found.getData().getChosenMajor();
                    Major oldMajor = Main.list.Search(oldMajorName);
                    Major newMajor = Main.list.Search(majorTextField.getText().trim());


                    found.getData().setStudentName(nameText.getText().trim());
                    found.getData().setTawjihiGrade(tawjihiGrade);
                    found.getData().setPlacementTestGrade(placementGrade);


                    if (newMajor != null && !oldMajorName.equals(majorTextField.getText().trim())) {

                        if (oldMajor != null) {
                            oldMajor.studentlist.remove(found.getData().getStudentName());
                        }


                        found.getData().setChosenMajor(newMajor.getMajorName());
                        newMajor.studentlist.addSort(found.getData());
                        Main.fillStudentTableView(Main.tableView);


                        double admissionMark = newMajor.calcAdmissionMark(found.getData());
                        found.getData().setAdmissionMark(admissionMark);


                        if (admissionMark < newMajor.getAcceptanceGrade()) {
                            admissionMarkLabel.setText("Admission Mark: " + admissionMark + " - Not Accepted");
                        } else {
                            admissionMarkLabel.setText("Admission Mark: " + admissionMark + " - Accepted");
                            Main.fillStudentTableView(Main.tableView);
                        }
                    } else {
                        double admissionMark = oldMajor.calcAdmissionMark(found.getData());
                        found.getData().setAdmissionMark(admissionMark);
                        admissionMarkLabel.setText("Admission Mark: " + admissionMark);


                        Main.fillStudentTableView(Main.tableView);
                    }



                    showAlert("Success", "Student updated successfully!");
                    Main.fillStudentTableView(Main.tableView);
                } catch (NumberFormatException ex) {
                    showAlert("Input Error", "Please enter valid numbers for grades.");
                }
            });

            grid.add(updateBtn, 1, 8);
            Scene scene = new Scene(grid, 400, 400);
            updateStage.setTitle("Update Student");
            updateStage.setScene(scene);
            updateStage.show();
        });

        return updateButton;
    }


    private void clearFields(TextField nameText, TextField tawjihiText, TextField placementText, TextField majorTextField, ComboBox<String> majorComboBox, Label admissionMarkLabel) {
        nameText.clear();
        tawjihiText.clear();
        placementText.clear();
        majorTextField.clear();
        majorComboBox.getItems().clear();
        admissionMarkLabel.setText("Admission Mark: ");
    }



    public Button searchStudent() {
        Button searchButton = new Button("Search Student");
        searchButton.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-color: #4CAF50; -fx-text-fill: white;");

        searchButton.setOnAction(e -> {
            System.out.println("Search button clicked");
            Stage searchStage = new Stage();
            GridPane grid = new GridPane();
            grid.setStyle("-fx-background-color: white;");
            grid.setVgap(10);
            grid.setHgap(10);

            TextField idText = new TextField();
            grid.add(new Label("ID"), 0, 0);
            grid.add(idText, 1, 0);


            Label feedbackLabel = new Label();
            grid.add(feedbackLabel, 0, 1, 2, 1);

            Button searchBtn = new Button("Search");
            searchBtn.setStyle(
                    "-fx-background-color: black; " +
                            "-fx-text-fill: white; " +
                            "-fx-font-weight: bold; " );


            searchBtn.setOnAction(ev -> {
                String studentID = idText.getText().trim();
                feedbackLabel.setText("Searching...");
                searchBtn.setDisable(true);
                System.out.println("Searching for ID: " + studentID);


                Snode found = Main.Slist.Search(studentID);
                if (found == null) {
                    feedbackLabel.setText("Student ID does not exist.");
                    System.out.println("Student ID not found");
                } else {
                    Student student = found.getData();
                    feedbackLabel.setText("Student Found: " + student.getStudentName());
                    showAlert("Student Found", "Name: " + student.getStudentName() +
                            "\nTawjihi Grade: " + student.getTawjihiGrade() +
                            "\nPlacement Test Grade: " + student.getPlacementTestGrade() +
                            "\nChosen Major: " + student.getChosenMajor() +
                            "\nAdmission Mark: " + student.getAdmissionMark());
                    System.out.println("Student found: " + student.getStudentName());
                }

                searchBtn.setDisable(false);
                idText.clear();
            });

            grid.add(searchBtn, 1, 2);
            Scene scene = new Scene(grid, 350, 150);
            searchStage.setTitle("Search Student");
            searchStage.setScene(scene);
            searchStage.show();
        });
        return searchButton;
    }






    public Button deleteStudent() {
        Button deleteButton = new Button("Delete Student");
        deleteButton.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");

        deleteButton.setOnAction(e -> {
            Stage deleteStage = new Stage();
            GridPane grid = new GridPane();
            grid.setStyle("-fx-background-color: white;");
            grid.setVgap(10);
            grid.setHgap(10);
            grid.setPadding(new Insets(20, 20, 20, 20));

            TextField idText = new TextField();
            idText.setPromptText("Enter Student ID");

            Label idLabel = new Label("Student ID:");
            idLabel.setStyle("-fx-font-weight: bold;");

            Button deleteBtn = new Button("Delete");
            deleteBtn.setStyle("-fx-background-color: #FF6347; -fx-text-fill: white; -fx-font-weight: bold;");

            deleteBtn.setOnAction(ev -> {
                String studentID = idText.getText().trim();


                Snode found = Main.Slist.Search(studentID);
                if (found == null) {
                    showAlert("Not Found", "Student ID does not exist.");
                    return;
                }
                String studentName = found.getData().getStudentName();

                Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
                confirmationAlert.setTitle("Confirm Deletion");
                confirmationAlert.setHeaderText("Are you sure you want to delete this student?");
                confirmationAlert.setContentText("Student ID: " + studentID + "\n name :"+studentName);


                Optional<ButtonType> result = confirmationAlert.showAndWait();
                if (result.isPresent() && result.get() == ButtonType.OK) {

                    Main.Slist.remove(studentID);


                    Main.fillStudentTableView(Main.tableView);

                    showAlert("Success", "Student deleted successfully!");
                    deleteStage.close();
                }
            });

            grid.add(idLabel, 0, 0);
            grid.add(idText, 1, 0);
            grid.add(deleteBtn, 1, 1);

            Scene scene = new Scene(grid, 350, 150);
            deleteStage.setTitle("Delete Student");
            deleteStage.setScene(scene);
            deleteStage.initModality(Modality.APPLICATION_MODAL);
            deleteStage.show();
        });
        return deleteButton;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
