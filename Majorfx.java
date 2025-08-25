package proj1;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;


import java.util.Optional;

public class Majorfx {


    public Button insertmajor() {
        Button insertButton = new Button("Insert");
        insertButton.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-color: #4CAF50; -fx-text-fill: white;");
        insertButton.setOnAction(e -> {
            Stage insertStage = new Stage();
            insertStage.setTitle("Insert Major");


            GridPane grid = new GridPane();
            grid.setVgap(10);
            grid.setHgap(10);


            TextField nameText = new TextField();
            TextField gradeText = new TextField();
            TextField twText = new TextField();
            TextField placementText = new TextField();


            Label nameLabel = new Label("Name:");
            Label gradeLabel = new Label("Acceptance Grade:");
            Label twLabel = new Label("Tawjihi Weight:");
            Label placementLabel = new Label("Placement Test Weight:");


            grid.add(nameLabel, 0, 0);
            grid.add(nameText, 1, 0);
            grid.add(gradeLabel, 0, 1);
            grid.add(gradeText, 1, 1);
            grid.add(twLabel, 0, 2);
            grid.add(twText, 1, 2);
            grid.add(placementLabel, 0, 3);
            grid.add(placementText, 1, 3);


            Button addButton = new Button("ADD");
            grid.add(addButton, 1, 4);


            addButton.setOnAction(ev -> {

                String major = nameText.getText().trim();
                double grade = Double.parseDouble(gradeText.getText().trim());
                double taw = Double.parseDouble(twText.getText().trim());
                double placement = Double.parseDouble(placementText.getText().trim());


                Major m = new Major(major, grade, taw, placement);


                if (Main.list.Search(m.getMajorName()) != null) {

                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Warning");
                    alert.setHeaderText("Major already exists");
                    alert.setContentText("The major " + major + " is already in the list.");
                    alert.showAndWait();
                } else {

                    Main.list.addsort(m);

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Success");
                    alert.setHeaderText("Major Added");
                    alert.setContentText("The major " + major + " has been added successfully.");
                    alert.showAndWait();

                    nameText.clear();
                    gradeText.clear();
                    twText.clear();
                    placementText.clear();
                }
            });


            Scene scene = new Scene(grid, 400, 280);
            insertStage.setScene(scene);
            insertStage.show();
        });

        return insertButton;
    }

    public Button Updatemajor() {
        Button Updatebutton = new Button("Update");
        Updatebutton.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");

        Updatebutton.setOnAction(e -> {
            Button up = new Button("Update");
            Stage upStage = new Stage();
            GridPane grid = new GridPane();
            grid.setVgap(10);
            grid.setHgap(10);

            TextField nameText = new TextField();
            TextField GradeText = new TextField();
            TextField twText = new TextField();
            TextField placemntText = new TextField();


            String originalMajorName;
            if (Main.current != null) {
                originalMajorName = Main.current.getData().getMajorName();
                nameText.setText(originalMajorName);
                GradeText.setText(Main.current.getData().getAcceptanceGrade() + "");
                twText.setText(Main.current.getData().getTawjihiWeight() + "");
                placemntText.setText(Main.current.getData().getPlacementTestWeight() + "");
            } else {
                showAlert("Error", "No major selected for update.", Alert.AlertType.ERROR);
                return;
            }

            Label namelabel = new Label("Name");
            Label Gradelabel = new Label("Acceptance Grade");
            Label twlabel = new Label("Tawjihi Weight");
            Label placemntlabel = new Label("Placement Test Weight");


            grid.add(namelabel, 0, 0);
            grid.add(nameText, 1, 0);
            grid.add(Gradelabel, 0, 1);
            grid.add(GradeText, 1, 1);
            grid.add(twlabel, 0, 2);
            grid.add(twText, 1, 2);
            grid.add(placemntlabel, 0, 3);
            grid.add(placemntText, 1, 3);
            grid.add(up, 1, 4);

            Scene scene = new Scene(grid, 400, 280);

            up.setOnAction(ev -> {
                String major = nameText.getText().trim();
                String gradeStr = GradeText.getText().trim();
                String tawStr = twText.getText().trim();
                String placeStr = placemntText.getText().trim();


                if (major.isEmpty() || gradeStr.isEmpty() || tawStr.isEmpty() || placeStr.isEmpty()) {
                    showAlert("Error", "All fields must be filled out.", Alert.AlertType.ERROR);
                    return;
                }
                if (!major.equals(originalMajorName)) {
                    showAlert("Error", "The major name cannot be changed.", Alert.AlertType.ERROR);
                    return;
                }


                double grade;
                double taw;
                double place;
                try {
                    grade = Double.parseDouble(gradeStr);
                    taw = Double.parseDouble(tawStr);
                    place = Double.parseDouble(placeStr);
                    if (Math.abs((taw + place) - 1.0) > 0.001) {
                        showAlert("Error", "The sum of Tawjihi and Placement weights must equal 1.", Alert.AlertType.ERROR);
                        return;
                    }
                    if (taw < 0 || taw > 1 || place < 0 || place > 1) {
                        showAlert("Error", "Tawjihi and Placement weights must be between 0 and 1.", Alert.AlertType.ERROR);
                        return;
                    }
                } catch (NumberFormatException ex) {
                    showAlert("Error", "Please enter valid numeric values for grades and weights.", Alert.AlertType.ERROR);
                    return;
                }



                Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
                confirmationAlert.setTitle("Confirm Update");
                confirmationAlert.setHeaderText("Are you sure you want to update this major?");
                confirmationAlert.setContentText("Major: " + major);
                Optional<ButtonType> result = confirmationAlert.showAndWait();

                if (result.isPresent() && result.get() == ButtonType.OK) {
                    Main.current.getData().setAcceptanceGrade(grade);
                    Main.current.getData().setTawjihiWeight(taw);
                    Main.current.getData().setPlacementTestWeight(place);


                    Main.fillStudentTableBasedOnMajor(Main.tableMAJOR);
                    Main.tableMAJOR.refresh();

                    showAlert("Success", "Major updated successfully.", Alert.AlertType.INFORMATION);
                }
            });

            upStage.setTitle("Update Major");
            upStage.setScene(scene);
            upStage.show();
        });
        return Updatebutton;
    }



    public Button Searchmajor() {

        Button Searchbutton = new Button("Search");
        Searchbutton.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-color: #4CAF50; -fx-text-fill: white;");
        Searchbutton.setOnAction(e -> {
            String majo=text.getText().trim();
            if(Main.list.Search(majo)==null){
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Major Not Found");
                alert.setHeaderText(null);
                alert.setContentText("The major '" + majo + "' does not exist in the system.");
                alert.showAndWait();
            }else{

                Alert foundAlert = new Alert(Alert.AlertType.INFORMATION);
                foundAlert.setTitle("Major Found");
                foundAlert.setHeaderText(null);
                foundAlert.setContentText("The major '" + majo + "' was found in the system.");
                foundAlert.showAndWait();
                Mnode cur=Main.list.first;
                while(cur.getNext()!=Main.list.first){
                    if(cur.getData().getMajorName().equalsIgnoreCase(majo)){
                        break;
                    }
                    cur=cur.getNext();
                }
                Main.current=cur;
                Main.fillStudentTableBasedOnMajor(Main.tableMAJOR);
                Main.label.setText(Main.current.getData().getMajorName());
            }
        });
        return Searchbutton;
    }

    TextField text = new TextField();
    public TextField SearchTextfeild() {

        return text;
    }

    public Button Delete() {
        Button deleteButton = new Button("Delete");
        deleteButton.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");

        deleteButton.setOnAction(e -> {

            if (Main.current != null) {

                Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
                confirmationAlert.setTitle("Confirm Deletion");
                confirmationAlert.setHeaderText("Are you sure you want to delete this major?");
                confirmationAlert.setContentText("Major: " + Main.current.getData().getMajorName());


                Optional<ButtonType> result = confirmationAlert.showAndWait();


                if (result.isPresent() && result.get() == ButtonType.OK) {

                    Main.list.remove(Main.current.getData().getMajorName());


                    Main.current = Main.list.first;


                    if (Main.current != null) {
                        Main.label.setText(Main.current.getData().getMajorName());
                    } else {
                        Main.label.setText("No major selected");
                    }
                    Main.fillStudentTableBasedOnMajor(Main.tableMAJOR);

                    Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                    successAlert.setTitle("Deletion Successful");
                    successAlert.setHeaderText("Major Deleted");
                    successAlert.setContentText("The major has been deleted successfully.");
                    successAlert.showAndWait();
                }
            } else {

                Alert warningAlert = new Alert(Alert.AlertType.WARNING);
                warningAlert.setTitle("Warning");
                warningAlert.setHeaderText("No Major Selected");
                warningAlert.setContentText("Please select a major to delete.");
                warningAlert.showAndWait();
            }
        });

        return deleteButton;
    }

    Button nextButton = new Button("get Next");

    public Button getNext() {
        nextButton.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");

        nextButton.setOnAction(e -> {
                Main.current=Main.current.getNext();{
                Main.fillStudentTableBasedOnMajor(Main.tableMAJOR);
                Main.label.setText(Main.current.getData().getMajorName());
            }

        });

        return nextButton;
    }
    Button prevButton = new Button("get Previous");
    public Button getPrev() {
        prevButton .setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");

        prevButton.setOnAction(e -> {

            Main.current=Main.current.getPrev();
            Main.fillStudentTableBasedOnMajor(Main.tableMAJOR);
            Main.label.setText(Main.current.getData().getMajorName());
        });

        return prevButton;
    }
    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

}
