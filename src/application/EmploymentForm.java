package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

import java.math.BigDecimal;

public class EmploymentForm {

    // ===== Personal Information =====
    private TextField txtName = new TextField();
    private TextField txtAddress = new TextField();
    private TextField txtContact = new TextField();
    private TextField txtEmail = new TextField();
    private ComboBox<String> cboEducation = new ComboBox<>();

    private RadioButton rbMale = new RadioButton("Male");
    private RadioButton rbFemale = new RadioButton("Female");
    private RadioButton rbOther = new RadioButton("Other");

    // ===== Employment Eligibility =====
    private DatePicker dpDateAvailable = new DatePicker();
    private TextField txtPosition = new TextField();
    private TextField txtSalary = new TextField();

    private RadioButton rbAuthYes = new RadioButton("Yes");
    private RadioButton rbAuthNo = new RadioButton("No");

    private RadioButton rbRelYes = new RadioButton("Yes");
    private RadioButton rbRelNo = new RadioButton("No");

    private TextArea txtExplanation = new TextArea();

    private Button btnSubmit = new Button("Submit Application");

    public Parent getUI() {

        BorderPane root = new BorderPane();

     // ===== HEADER (TWO ZONE LAYOUT) =====

     // ---------- LEFT: Logo + Company ----------
     ImageView logo = new ImageView(new Image(
             getClass().getResourceAsStream("/resources/company_logo.png")));
     logo.setFitHeight(40);
     logo.setPreserveRatio(true);

     Label lblCompanyName = new Label("MDR");
     Label lblCompanySub = new Label("Company");

     lblCompanyName.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
     lblCompanySub.setStyle("-fx-font-size: 12px;");

     VBox companyTextBox = new VBox(2, lblCompanyName, lblCompanySub);
     companyTextBox.setAlignment(Pos.CENTER_LEFT);

     HBox leftHeader = new HBox(10, logo, companyTextBox);
     leftHeader.setAlignment(Pos.CENTER_LEFT);
     leftHeader.setPadding(new Insets(10));
     leftHeader.setPrefWidth(250);   // Controls left section width
     leftHeader.setStyle("-fx-background-color: white;");


     // ---------- RIGHT: Title ----------
     Label titleLabel = new Label("Employment Application");
     titleLabel.setStyle(
             "-fx-text-fill: white;" +
             "-fx-font-size: 20px;" +
             "-fx-font-weight: bold;"
     );

     StackPane rightHeader = new StackPane(titleLabel);
     rightHeader.setAlignment(Pos.CENTER);
     rightHeader.setPadding(new Insets(10));
     rightHeader.setStyle("-fx-background-color: black;");
     HBox.setHgrow(rightHeader, Priority.ALWAYS);


     // ---------- MAIN HEADER ----------
     HBox header = new HBox(leftHeader, rightHeader);
     header.setMinHeight(70);

     root.setTop(header);

        // ===== PERSONAL INFORMATION =====
        GridPane personalGrid = new GridPane();
        personalGrid.setHgap(15);
        personalGrid.setVgap(10);
        personalGrid.setPadding(new Insets(10));

        ToggleGroup genderGroup = new ToggleGroup();
        rbMale.setToggleGroup(genderGroup);
        rbFemale.setToggleGroup(genderGroup);
        rbOther.setToggleGroup(genderGroup);
        HBox genderBox = new HBox(10, rbMale, rbFemale, rbOther);

        cboEducation.getItems().addAll(
                "Masters", "Bachelors", "College Diploma"
        );

        personalGrid.add(new Label("Full Name"), 0, 0);
        personalGrid.add(txtName, 1, 0, 3, 1);

        personalGrid.add(new Label("Current Address"), 0, 1);
        personalGrid.add(txtAddress, 1, 1, 3, 1);

        personalGrid.add(new Label("Contact Number"), 0, 2);
        personalGrid.add(txtContact, 1, 2);

        personalGrid.add(new Label("Email Address"), 2, 2);
        personalGrid.add(txtEmail, 3, 2);

        personalGrid.add(new Label("Highest Educational Attainment"), 0, 3);
        personalGrid.add(cboEducation, 1, 3);

        personalGrid.add(new Label("Gender"), 2, 3);
        personalGrid.add(genderBox, 3, 3);

        // ===== EMPLOYMENT ELIGIBILITY =====
        GridPane employmentGrid = new GridPane();
        employmentGrid.setHgap(15);
        employmentGrid.setVgap(10);
        employmentGrid.setPadding(new Insets(10));

        ToggleGroup authGroup = new ToggleGroup();
        rbAuthYes.setToggleGroup(authGroup);
        rbAuthNo.setToggleGroup(authGroup);
        HBox authBox = new HBox(10, rbAuthYes, rbAuthNo);

        ToggleGroup relGroup = new ToggleGroup();
        rbRelYes.setToggleGroup(relGroup);
        rbRelNo.setToggleGroup(relGroup);
        HBox relBox = new HBox(10, rbRelYes, rbRelNo);

        txtExplanation.setPrefRowCount(2);

        employmentGrid.add(new Label("Date Available"), 0, 0);
        employmentGrid.add(dpDateAvailable, 1, 0);

        employmentGrid.add(new Label("Desired Position"), 2, 0);
        employmentGrid.add(txtPosition, 3, 0);

        employmentGrid.add(new Label("Desired Salary"), 0, 1);
        employmentGrid.add(txtSalary, 1, 1, 3, 1);

        employmentGrid.add(new Label("Are you legally authorized to work in the country?"), 0, 2);
        employmentGrid.add(authBox, 1, 2);

        employmentGrid.add(new Label("Do you have relatives working for our company?"), 0, 3);
        employmentGrid.add(relBox, 1, 3);

        employmentGrid.add(new Label("If yes, please explain further"), 0, 4);
        employmentGrid.add(txtExplanation, 1, 4, 3, 1);

        // ===== AGREEMENT + SUBMIT =====
        TextArea agreementText = new TextArea(
               "By submitting this application, you agree to adhere to company policies " +
               "and provide accurate information throughout the employment process."
        );
        agreementText.setWrapText(true);
        agreementText.setEditable(false);
        agreementText.setPrefRowCount(3);
        agreementText.setPrefWidth(500);

        btnSubmit.getStyleClass().add("button");
        btnSubmit.setOnAction(e -> submitForm());

        HBox agreementBox = new HBox(20, agreementText, btnSubmit);
        agreementBox.setAlignment(Pos.CENTER_RIGHT);
        agreementBox.setPadding(new Insets(10, 0, 0, 0));
        HBox.setHgrow(agreementText, Priority.ALWAYS);

        // ===== CENTER LAYOUT =====
        VBox centerBox = new VBox(15);
        centerBox.setPadding(new Insets(15));
        centerBox.getChildren().addAll(
                sectionTitle("Personal Information"),
                personalGrid,
                sectionTitle("Employment Eligibility"),
                employmentGrid,
                agreementBox
        );

        root.setCenter(centerBox);

        return root;
    }

    // ===== SECTION TITLE HELPER =====
    private Label sectionTitle(String text) {
        Label lbl = new Label(text);
        lbl.getStyleClass().add("section-title");
        lbl.setMaxWidth(Double.MAX_VALUE);
        return lbl;
    }

    private void submitForm() {

        clearAllErrors();

        // Full Name
        if (!txtName.getText().matches("[A-Za-z ]{1,50}")) {
            markError(txtName);
            showAlert("Full Name must contain only letters (max 50 characters).");
            return;
        }

        // Contact Number
        if (!txtContact.getText().matches("\\d{10}")) {
            markError(txtContact);
            showAlert("Contact Number must be exactly 10 digits.");
            return;
        }

        // Email
        if (!txtEmail.getText().matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) {
            markError(txtEmail);
            showAlert("Please enter a valid email address.");
            return;
        }

        // Education
        if (cboEducation.getValue() == null) {
            markError(cboEducation);
            showAlert("Please select your highest education.");
            return;
        }

        // Gender
        if (!rbMale.isSelected() && !rbFemale.isSelected() && !rbOther.isSelected()) {
            showAlert("Please select a gender.");
            return;
        }

        // Date Available
        if (dpDateAvailable.getValue() == null) {
            markError(dpDateAvailable);
            showAlert("Please select a date available.");
            return;
        }

        // Desired Position
        if (txtPosition.getText().trim().isEmpty()) {
            markError(txtPosition);
            showAlert("Please enter desired position.");
            return;
        }

        // Salary
        if (!txtSalary.getText().matches("\\d{1,8}\\.\\d{2}")) {
            markError(txtSalary);
            showAlert("Salary must follow format: 12345678.50");
            return;
        }

        // Authorized to Work
        if (!rbAuthYes.isSelected() && !rbAuthNo.isSelected()) {
            showAlert("Please indicate work authorization status.");
            return;
        }

        // Relatives in Company
        if (!rbRelYes.isSelected() && !rbRelNo.isSelected()) {
            showAlert("Please indicate whether you have relatives in the company.");
            return;
        }

        // Explanation Required if Yes
        if (rbRelYes.isSelected() && txtExplanation.getText().trim().isEmpty()) {
            markError(txtExplanation);
            showAlert("Please explain relatives working in the company.");
            return;
        }
        
        String gender =
                rbMale.isSelected() ? "Male" :
                rbFemale.isSelected() ? "Female" : "Other";

        String authorized = rbAuthYes.isSelected() ? "Yes" : "No";
        String relatives = rbRelYes.isSelected() ? "Yes" : "No";

        // ✅ PASSED ALL VALIDATION
        DatabaseService.insertApplication(
                txtName.getText(),
                txtAddress.getText(),
                txtContact.getText(),
                txtEmail.getText(),
                cboEducation.getValue(),
                gender,
                dpDateAvailable.getValue(),
                txtPosition.getText(),
                new BigDecimal(txtSalary.getText()),
                authorized,
                relatives,
                txtExplanation.getText()
        );

        showAlert("Application submitted successfully.");
    }


    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
    
    private void markError(Control control) {
        if (!control.getStyleClass().contains("error-field")) {
            control.getStyleClass().add("error-field");
        }
    }

    private void clearError(Control control) {
        control.getStyleClass().remove("error-field");
    }

    private void clearAllErrors() {
        clearError(txtName);
        clearError(txtAddress);
        clearError(txtContact);
        clearError(txtEmail);
        clearError(cboEducation);
        clearError(dpDateAvailable);
        clearError(txtSalary);
        clearError(txtPosition);
        clearError(txtExplanation);
    }

}


