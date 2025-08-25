package proj1;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class Main extends Application {

    static TableView<Student> tableMAJOR = new TableView<>();
    static Label label;
    static MajorDLL list=new  MajorDLL();
    public static StudentSLL Slist= new StudentSLL();
    Majorfx majorfx= new Majorfx();
    Studentfx studentfx = new Studentfx();
    public static TableView<Student> tableView = new TableView<>();
    private boolean isFileRead = false;
    public static Mnode current;
    @Override
    public void start(Stage stage) throws Exception {
        Stage s1 = mainStage();
        s1.setFullScreen(true);
        s1.show();
    }
    public Button loadButton() {
        Button load = new Button("Load Data");
        load.setStyle("-fx-font-size: 14px; -fx-background-color: red; -fx-text-fill: white; -fx-font-weight: bold;");

        load.setOnAction(e -> {
            readFile();
            System.out.println("Data loaded successfully");
        });
        return load;
    }

    public Button manageButton() {
        Button manage = new Button("Major Management");
        manage.setStyle("-fx-font-size: 14px; -fx-background-color: black; -fx-text-fill: white; -fx-font-weight: bold;");


        manage.setOnAction(e -> {
            Stage majorStage = new Stage();
            majorStage.setTitle("Major Management");

            label=new Label(current.getData().getMajorName());

            BorderPane pane = new BorderPane();
            pane.setTop(label);
            pane.setStyle("-fx-background-color: white;");
            HBox hbox = new HBox(20, majorfx.getPrev(), majorfx.insertmajor(), majorfx.Updatemajor(), majorfx.Delete(), majorfx.Searchmajor(), majorfx.SearchTextfeild(), majorfx.getNext());
            hbox.setAlignment(Pos.BOTTOM_CENTER);
            hbox.setPadding(new Insets(0, 0, 20, 0));
            pane.setBottom(hbox);
            TableColumn<Student, String> studentIDColumn = new TableColumn<>("Student ID");
            studentIDColumn.setPrefWidth(100);
            TableColumn<Student, String> studentNameColumn = new TableColumn<>("Student Name");
            studentNameColumn.setPrefWidth(120);
            TableColumn<Student, Double> tawjihiGradeColumn = new TableColumn<>("Tawjihi Grade");
            tawjihiGradeColumn.setPrefWidth(120);
            TableColumn<Student, Double> placementTestGradeColumn = new TableColumn<>("Placement Test Grade");
            placementTestGradeColumn.setPrefWidth(150);
            TableColumn<Student, String> chosenMajor = new TableColumn<>("Chosen Major");
            chosenMajor.setPrefWidth(140);
            TableColumn<Student, Double> admissionMark = new TableColumn<>("Admission Mark");
            admissionMark.setPrefWidth(120);

            studentIDColumn.setCellValueFactory(new PropertyValueFactory<>("studentID"));
            studentNameColumn.setCellValueFactory(new PropertyValueFactory<>("studentName"));
            tawjihiGradeColumn.setCellValueFactory(new PropertyValueFactory<>("tawjihiGrade"));
            placementTestGradeColumn.setCellValueFactory(new PropertyValueFactory<>("placementTestGrade"));
            chosenMajor.setCellValueFactory(new PropertyValueFactory<>("chosenMajor"));
            admissionMark.setCellValueFactory(new PropertyValueFactory<>("admissionMark"));


            tableMAJOR.getColumns().clear();
            tableMAJOR.getItems().clear();

            tableMAJOR.getColumns().addAll(studentIDColumn, studentNameColumn, tawjihiGradeColumn,
                    placementTestGradeColumn, chosenMajor, admissionMark);


            fillStudentTableBasedOnMajor(tableMAJOR);
            tableMAJOR.setPrefHeight(610);

            VBox vBox = new VBox(tableMAJOR);
            pane.setCenter(vBox);


            Scene scene = new Scene(pane, 850, 700);
            majorStage.setScene(scene);
            majorStage.show();
        });
        return manage;
    }



    private Stage mainStage() {
        BorderPane pane = new BorderPane();
        Stage stage = new Stage();
        stage.setTitle("Major Screen");
        HBox hbox = new HBox(30,createSaveFileButton(),createStatisticsButton() ,loadButton(), manageButton(),Studentstag());
        hbox.setAlignment(Pos.CENTER);
        hbox.setPadding(new Insets(0, 0, 30, 0));
        pane.setBottom(hbox);
        Image image = new Image(getClass().getResourceAsStream("/resources/bzu.png"));
         ImageView imageView = new ImageView(image);
        pane.setCenter(imageView);
        pane.setStyle("-fx-background-color: white;");
        Scene scene = new Scene(pane, 940, 700);
        stage.setScene(scene);

        return stage;
    }
    private Button createStatisticsButton() {
        Button st = new Button("Statistics");
        st.setStyle("-fx-font-size: 14px; -fx-background-color: black; -fx-text-fill: white; -fx-font-weight: bold;");

        st.setOnAction(event -> {
            BorderPane pane = new BorderPane();

            System.out.println("Statistics button clicked!");
            Stage statisticsStage = new Stage();
            statisticsStage.setTitle("Statistics Report");

            pane.setStyle("-fx-background-color: white;");

            TextField number = new TextField();
            number.setPromptText("Enter Top N");
            number.setPrefWidth(200);
            number.setMaxWidth(200);
            number.setMinWidth(200);
            Button getTopN = new Button("Get Top N");
            Label areaLabel = new Label();
            areaLabel.setWrapText(true);
            areaLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: black;");

            Label titleLabel = new Label("Statistics Report");
            titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

            ComboBox<String> majorComboBox = new ComboBox<>();
            majorComboBox.setPromptText("Select a Major");

            Label acceptedLabel = new Label("Accepted Students: ");
            Label rejectedLabel = new Label("Rejected Students: ");
            Label acceptanceRateLabel = new Label("Acceptance Rate: ");

            Button generateButton = new Button("Generate Statistics");
            generateButton.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-weight: bold;");

            Mnode currentm = list.getFirst();
            for (int i = 0; i < list.count; i++) {
                majorComboBox.getItems().add(currentm.getData().getMajorName());
                currentm = currentm.getNext();
            }

            generateButton.setOnAction(e -> {
                String selectedMajor = majorComboBox.getValue();

                if (selectedMajor != null) {
                    acceptedLabel.setText("Accepted Students:  " + list.Search(selectedMajor).accepted);
                    rejectedLabel.setText("Rejected Students: " + list.Search(selectedMajor).rejected);
                    int totalCount = list.Search(selectedMajor).accepted + list.Search(selectedMajor).rejected;
                    double acceptanceRate;
                    if (totalCount > 0) {
                        acceptanceRate = ((double) list.Search(selectedMajor).accepted / totalCount) * 100;
                    } else {
                        acceptanceRate = 0;
                    }

                    acceptanceRateLabel.setText(String.format("Acceptance Rate: %.2f%%", acceptanceRate));

                    System.out.println("Accepted Count: " + list.Search(selectedMajor).accepted);
                    System.out.println("Rejected Count: " + list.Search(selectedMajor).rejected);
                } else {
                    acceptedLabel.setText("Accepted Students: ");
                    rejectedLabel.setText("Rejected Students: ");
                    acceptanceRateLabel.setText("Acceptance Rate: ");
                    System.out.println("No Major Selected.");
                }
            });

            getTopN.setOnAction(e -> {
                StringBuilder students = new StringBuilder();
                Snode current = list.Search(majorComboBox.getSelectionModel().getSelectedItem()).getStudentlist().getFirst();
                for (int i = 0; i < Integer.parseInt(number.getText().trim()); i++) {
                    students.append(current.getData().toString()).append("\n");
                    current = current.getNext();
                    if (current == list.Search(majorComboBox.getSelectionModel().getSelectedItem()).getStudentlist().getFirst())
                        break;
                }
                areaLabel.setText(students.toString());
            });


            VBox bottomContent = new VBox(10);
            bottomContent.getChildren().addAll(
                    majorComboBox,
                    generateButton,
                    acceptedLabel,
                    rejectedLabel,
                    acceptanceRateLabel,
                    number,
                    getTopN,
                    areaLabel
            );
            bottomContent.setAlignment(Pos.CENTER);
               Image  image = new Image(getClass().getResourceAsStream("/resources/Al-Deif.jpg"));
                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(300);
                imageView.setPreserveRatio(true);
                pane.setCenter(imageView);
            pane.setBottom(bottomContent);
            pane.setTop(titleLabel);
            BorderPane.setAlignment(titleLabel, Pos.CENTER);
            Scene scene = new Scene(pane, 700, 690);
            statisticsStage.setScene(scene);
            statisticsStage.show();
        });
        return  st;
    }

    private Button Studentstag() {

        Button std = new Button("Student Management");
        std.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-color: #4CAF50; -fx-text-fill: white; ");


        std.setOnAction(e -> {
            Stage stdStage = new Stage();

            stdStage.setTitle("Student Operation");
            BorderPane pane = new BorderPane();
            pane.setStyle("-fx-background-color: white;");

            TableColumn<Student, String> studentIDColumn = new TableColumn<>("Student ID");
            studentIDColumn.setPrefWidth(100);
            TableColumn<Student, String> studentNameColumn = new TableColumn<>("Student Name");
            studentNameColumn.setPrefWidth(120);
            TableColumn<Student, Double> tawjihiGradeColumn = new TableColumn<>("Tawjihi Grade");
            tawjihiGradeColumn.setPrefWidth(120);
            TableColumn<Student, Double> placementTestGradeColumn = new TableColumn<>("Placement Test Grade");
            placementTestGradeColumn.setPrefWidth(150);
            TableColumn<Student, String> chosenMajor = new TableColumn<>("Chosen Major");
            chosenMajor.setPrefWidth(140);
            TableColumn<Student, Double> admissionMark = new TableColumn<>("Admission Mark");
            admissionMark.setPrefWidth(120);

            studentIDColumn.setCellValueFactory(new PropertyValueFactory<>("studentID"));
            studentNameColumn.setCellValueFactory(new PropertyValueFactory<>("studentName"));
            tawjihiGradeColumn.setCellValueFactory(new PropertyValueFactory<>("tawjihiGrade"));
            placementTestGradeColumn.setCellValueFactory(new PropertyValueFactory<>("placementTestGrade"));
            chosenMajor.setCellValueFactory(new PropertyValueFactory<>("chosenMajor"));
            admissionMark.setCellValueFactory(new PropertyValueFactory<>("admissionMark"));




            tableView.getColumns().addAll(studentIDColumn, studentNameColumn, tawjihiGradeColumn,
                    placementTestGradeColumn, chosenMajor, admissionMark);


            System.out.println("Filling student TableView");
            fillStudentTableView(tableView);
            tableView.setPrefHeight(640);



            VBox vbox = new VBox(tableView);
            HBox hbox = new HBox(20, studentfx.insertStudent(), studentfx.updateStudent(), studentfx.deleteStudent(), studentfx.searchStudent());
            hbox.setAlignment(Pos.BOTTOM_CENTER);
            hbox.setPadding(new Insets(0, 0, 20, 0));
            pane.setBottom(hbox);
            pane.setCenter(vbox);
            std.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-color: #4CAF50; -fx-text-fill: white; ");

            Scene scene = new Scene(pane, 850, 700);

            stdStage.setScene(scene);
            stdStage.show();
        });
        return std;
    }

    public static void fillStudentTableView(TableView<Student> tableView) {

        tableView.getItems().clear();
        System.out.println("Cleared TableView items");

        if (Slist.first != null) {
            Snode current = Slist.first;

            for (int i = 0; i <     Slist.count; i++) {
                Student student = (Student) current.getData();
                tableView.getItems().add(student);
                current = current.getNext();
            }
        } else {
            System.out.println("The student list is empty.");
        }
        tableView.refresh();
    }
    public static void fillStudentTableBasedOnMajor(TableView<Student> table) {

        table.getItems().clear();


        Snode stud = current.getData().getStudentlist().first;


        if (stud != null && current.getData().getStudentlist().count != 0) {
            do {

                table.getItems().add(stud.getData());
                stud = stud.getNext();
            } while (stud != current.getData().getStudentlist().first);
        } else {
            System.out.println("No students found in the current major's list.");
        }


        table.refresh();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING, message, ButtonType.OK);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.showAndWait();
    }
    public void readFile() {
        try {
            if (isFileRead) {
                showAlert("The file has already been read.");
                return;
            }

            File fileMajor = new FileChooser().showOpenDialog(new Stage());
            if (fileMajor == null) {
                showAlert("No file selected for majors.");
                return;
            }

            Scanner inputMajor = new Scanner(fileMajor);


            while (inputMajor.hasNextLine()) {
                String line = inputMajor.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] data = line.split("\\|");
                if (data.length < 4 || data[0].trim().isEmpty()) {

                    continue;
                }

                try {
                    String name = data[3].trim();
                    double ag = Double.parseDouble(data[2].trim());
                    double tw = Double.parseDouble(data[0].trim());
                    double pw = Double.parseDouble(data[1].trim());
                    list.addsort(new Major(name, ag, tw, pw));
                    System.out.println("Major added: " + name);
                } catch (NumberFormatException e) {

                }
            }
            inputMajor.close();

            File file = new FileChooser().showOpenDialog(new Stage());
            if (file == null) {
                showAlert("No file selected for students.");
                return;
            }

            Scanner input = new Scanner(file);
            if (input.hasNextLine()) input.nextLine();

            while (input.hasNextLine()) {
                String line = input.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] data = line.split("\\|");
                if (data.length < 5 || data[0].trim().isEmpty()) {

                    continue;
                }

                try {
                    String id = data[0].trim();
                    String name = data[1].trim();
                    double tg = Double.parseDouble(data[2].trim());
                    double pt = Double.parseDouble(data[3].trim());
                    String major = data[4].trim();

                    Major foundMajor = list.Search(major);
                    if (foundMajor != null) {
                        double admissionMark = foundMajor.calcAdmissionMark(new Student(id, name, tg, pt, major, 0));

                        Student s = new Student(id, name, tg, pt, major, admissionMark);

                        if (admissionMark > foundMajor.getAcceptanceGrade()) {
                            foundMajor.validated(s);
                            foundMajor.getStudentlist().addSort(s);
                        } else {
                            Major notAcceptedMajor = list.Search("Not Accepted");
                            if (notAcceptedMajor == null) {
                                notAcceptedMajor = new Major("Not Accepted", 0, 0, 0);
                                list.addsort(notAcceptedMajor);
                            }
                            notAcceptedMajor.validated(s);
                            notAcceptedMajor.getStudentlist().addSort(s);
                        }
                        Slist.addSort(s);
                    } else {
                        System.out.println("Major not found: " + major);
                    }
                } catch (NumberFormatException e) {

                }
            }
            input.close();

            current=list.getFirst();
            while (!current.getNext().equals(list.getFirst())){
                current=current.getNext();
            }
            current=list.getFirst();
            isFileRead = true;
        } catch (Exception e) {
            System.out.println("Error reading file");
            e.printStackTrace();
        }
    }

    private Button createSaveFileButton() {
        Button saveButton = new Button("Save File");
        saveButton.setStyle("-fx-font-size: 14px; -fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");


        saveButton.setOnAction(e -> writeFile());

        return saveButton;
    }

    public static void writeFile(){
        try {
            FileWriter write=new FileWriter("major.txt");
            FileWriter writStudents=new FileWriter("students.txt");
            Mnode cu=list.first;
            for(int i=0;i< list.count;i++){
                write.write(cu.getData().toStringPrint()+"\n");
                Snode s=cu.getData().getStudentlist().first;

                for(int j=0;j<cu.getData().getStudentlist().count;j++){
                    writStudents.write(s.getData().toStringPrint()+"\n");
                    s=s.getNext();
                }
                cu=cu.getNext();
            }
            write.close();
            writStudents.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {

        launch(args);
    }


}
