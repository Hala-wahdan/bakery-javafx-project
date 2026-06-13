package application;

import javafx.scene.control.*;
import java.time.Year;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

public class EmplyeeOpration {

	private Label title, fNameLabel, mNameLabel, lNameLabel, EmployeeIdLabel, phoneLabel, certificateLabel, jobTypeLabel, streetLabel, cityLable, experienceLabel, employmentYearLabel;
	private HBox titleBox;
	private GridPane leftColumn, rightColumn;
	private TextField fNameField, mNameField, lNameField, EmployeeIdField, phoneField, certificateField, jobTypeField, streetField, CityField, experienceField, employmentYearField;
	private Button addButton, clearButton, DeleteButton, updateButton, BackButton;
	private VBox root;
	private HBox EmployeeOprationHBox;

	EmplyeeOpration() {
		
		title = new Label("");
		title.setFont(Font.font("Arial", 48));
		title.setStyle("-fx-background-color: #f4d6b5; -fx-background-radius: 20;");
		title.setPadding(new Insets(30, 60, 30, 60));

		titleBox = new HBox(title);
		titleBox.setAlignment(Pos.CENTER);
		titleBox.setPadding(new Insets(30, 0, 50, 0));

		leftColumn = new GridPane();
		leftColumn.setVgap(40);
		leftColumn.setHgap(20);

		fNameLabel = new Label("First Name:");
		fNameLabel.setFont(Font.font("Arial", 24));

		mNameLabel = new Label("Mid Name:");
		mNameLabel.setFont(Font.font("Arial", 24));

		lNameLabel = new Label("Last Name:");
		lNameLabel.setFont(Font.font("Arial", 24));

		EmployeeIdLabel = new Label("Employee ID:");
		EmployeeIdLabel.setFont(Font.font("Arial", 24));

		phoneLabel = new Label("Phone Number:");
		phoneLabel.setFont(Font.font("Arial", 24));

		certificateLabel = new Label("Certificate:");
		certificateLabel.setFont(Font.font("Arial", 24));

		fNameField = new TextField();
		fNameField.setStyle("-fx-background-radius: 20;");
		fNameField.setPromptText("FIRST_NAME");

		mNameField = new TextField();
		mNameField.setStyle("-fx-background-radius: 20;");
		mNameField.setPromptText("MID_NAME");

		lNameField = new TextField();
		lNameField.setStyle("-fx-background-radius: 20;");
		lNameField.setPromptText("LAST_NAME");

		EmployeeIdField = new TextField();
		EmployeeIdField.setStyle("-fx-background-radius: 20;");
		EmployeeIdField.setPromptText("EMPLOYEE_ID");

		phoneField = new TextField();
		phoneField.setStyle("-fx-background-radius: 20;");
		phoneField.setPromptText("PHONE_NUMBER");

		certificateField = new TextField();
		certificateField.setStyle("-fx-background-radius: 20;");
		certificateField.setPromptText("CERTIFICATE");

		leftColumn.add(EmployeeIdLabel, 0, 0);
		leftColumn.add(EmployeeIdField, 1, 0);

		leftColumn.add(fNameLabel, 0, 1);
		leftColumn.add(mNameLabel, 0, 2);
		leftColumn.add(lNameLabel, 0, 3);
		leftColumn.add(fNameField, 1, 1);
		leftColumn.add(mNameField, 1, 2);
		leftColumn.add(lNameField, 1, 3);

		leftColumn.add(phoneLabel, 0, 4);
		leftColumn.add(phoneField, 1, 4);

		leftColumn.add(certificateLabel, 0, 5);
		leftColumn.add(certificateField, 1, 5);

		rightColumn = new GridPane();
		rightColumn.setVgap(40);
		rightColumn.setHgap(20);

		jobTypeLabel = new Label("Job Type:");
		jobTypeLabel.setFont(Font.font("Arial", 24));

		streetLabel = new Label("Street:");
		streetLabel.setFont(Font.font("Arial", 24));

		cityLable = new Label("City:");
		cityLable.setFont(Font.font("Arial", 24));

		experienceLabel = new Label("Experience Year:");
		experienceLabel.setFont(Font.font("Arial", 24));

		employmentYearLabel = new Label("Year of Employment:");
		employmentYearLabel.setFont(Font.font("Arial", 24));

		jobTypeField = new TextField();
		jobTypeField.setStyle("-fx-background-radius: 20;");
		jobTypeField.setPromptText("JOB_TYPE");

		streetField = new TextField();
		streetField.setStyle("-fx-background-radius: 20;");
		streetField.setPromptText("STREET");

		CityField = new TextField();
		CityField.setStyle("-fx-background-radius: 20;");
		CityField.setPromptText("CITY");

		experienceField = new TextField();
		experienceField.setStyle("-fx-background-radius: 20;");
		experienceField.setPromptText("EXPERIENCE");

		employmentYearField = new TextField();
		employmentYearField.setStyle("-fx-background-radius: 20;");
		employmentYearField.setPromptText("YEAR_OF_EMPLOYMENT");

		rightColumn.add(jobTypeLabel, 0, 0);
		rightColumn.add(jobTypeField, 1, 0);

		rightColumn.add(streetLabel, 0, 1);
		rightColumn.add(streetField, 1, 1);

		rightColumn.add(cityLable, 0, 2);
		rightColumn.add(CityField, 1, 2);

		rightColumn.add(experienceLabel, 0, 3);
		rightColumn.add(experienceField, 1, 3);

		rightColumn.add(employmentYearLabel, 0, 4);
		rightColumn.add(employmentYearField, 1, 4);

		addButton = new Button("Add this Employee");
		addButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
		addButton.setPrefWidth(240);
		addButton.setPrefHeight(40);
		addButton.setStyle(addButton.getStyle() + " -fx-background-radius: 20;");

		clearButton = new Button("Clear");
		clearButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
		clearButton.setPrefWidth(240);
		clearButton.setPrefHeight(40);
		clearButton.setStyle(clearButton.getStyle() + " -fx-background-radius: 20;");

		clearButton.setOnAction(e -> clearButtonWork());

		DeleteButton = new Button("Delete this Employee");
		DeleteButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
		DeleteButton.setPrefWidth(240);
		DeleteButton.setPrefHeight(40);
		DeleteButton.setStyle(DeleteButton.getStyle() + " -fx-background-radius: 20;");
		
		BackButton = new Button("Back");
		BackButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
		BackButton.setPrefWidth(240);
		BackButton.setPrefHeight(40);
		BackButton.setStyle(DeleteButton.getStyle() + " -fx-background-radius: 20;");

		updateButton = new Button("Update this Employee");
		updateButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
		updateButton.setPrefWidth(240);
		updateButton.setPrefHeight(40);
		updateButton.setStyle(updateButton.getStyle() + " -fx-background-radius: 20;");

		EmployeeOprationHBox = new HBox(20);
		EmployeeOprationHBox.setAlignment(Pos.CENTER);

		rightColumn.add(EmployeeOprationHBox, 0, 5, 2, 1);

		HBox formRow = new HBox(100, leftColumn, rightColumn);
		formRow.setAlignment(Pos.CENTER);

		root = new VBox(titleBox, formRow);
		root.setPadding(new Insets(60));
		root.setStyle("-fx-background-color: #f2ebe4;");
		root.setSpacing(40);
	}

	public Button getAddButton() {
		return addButton;
	}

	public VBox getRoot() {
		return root;
	}

	public void addInterFace() {
		title.setText("Add Employee");
		EmployeeIdField.setEditable(false);
		EmployeeOprationHBox.getChildren().clear();
		EmployeeOprationHBox.getChildren().addAll(BackButton, addButton, clearButton);
		EmployeeIdField.setText(String.valueOf(Employee.getAutoIncrement()));
	}

	public void deleteInterFace() {
		clearButtonWork();
		EmployeeIdField.setText("");
		EmployeeIdField.setEditable(true);
		title.setText("Delete Employee");
		EmployeeOprationHBox.getChildren().clear();
		EmployeeOprationHBox.getChildren().addAll(BackButton, DeleteButton);

		EmployeeIdField.setOnAction(e -> {
			EmployeeIdFieldWork();
		});
	}

	public void EmployeeIdFieldWork() {
		Employee e = null;
		for (int i = 0; i < EmployeeView.data.size(); i++) {
			if (EmployeeView.data.get(i).getEmployeeId() == Integer.parseInt(EmployeeIdField.getText()))
				e = EmployeeView.data.get(i);
		}
		if (e != null) {
			String[] Name = e.getName().split(" ");
			fNameField.setText(Name[0]);
			mNameField.setText(Name[1]);
			lNameField.setText(Name[2]);
			phoneField.setText(e.getPhoneNumber());
			certificateField.setText(e.getCertificate());
			jobTypeField.setText(e.getJobType());
			String[] Address = e.getAddress().split(", ");
			streetField.setText(Address[0]);
			CityField.setText(Address[1]);
			experienceField.setText(e.getExperience());
			employmentYearField.setText(String.valueOf(e.getYearOfEmployment()));
		}
	}

	public void updateInterFace() {
		title.setText("Update Employee");
		EmployeeIdField.setEditable(true);
		EmployeeIdField.setText("");
		EmployeeOprationHBox.getChildren().clear();
		EmployeeOprationHBox.getChildren().addAll(BackButton, updateButton, clearButton);
		
		EmployeeIdField.setOnAction(e -> {
			EmployeeIdFieldWork();
		});
	}

	public void clearButtonWork() {
		fNameField.setText("");
		mNameField.setText("");
		lNameField.setText("");
		EmployeeIdField.setText("");
		phoneField.setText("");
		certificateField.setText("");
		jobTypeField.setText("");
		streetField.setText("");
		CityField.setText("");
		experienceField.setText("");
		employmentYearField.setText("");
	}

	public void AddButtonWork() {
		int idName = EmployeeName.getAutoIncrementNameId();
		Employee.NameList
				.add(new EmployeeName(idName, fNameField.getText(), mNameField.getText(), lNameField.getText()));
		DatabaseConnection.insertName(idName, fNameField.getText(), mNameField.getText(), lNameField.getText());

		int idAddress = ADDRESS.getAutoIncrement();
		Employee.addressList.add(new ADDRESS(idAddress, streetField.getText(), CityField.getText()));
		DatabaseConnection.insertAddress(idAddress, streetField.getText(), CityField.getText());

		EmployeeView.data.add(new Employee(Integer.parseInt(EmployeeIdField.getText()), EmployeeView.getBreanch(),
				idName, idAddress, phoneField.getText(), Year.of(Integer.parseInt(employmentYearField.getText())),
				certificateField.getText(), jobTypeField.getText(), experienceField.getText()));
		DatabaseConnection.insertEmployee(Integer.parseInt(EmployeeIdField.getText()), EmployeeView.getBreanch(),
				idName, idAddress, phoneField.getText(), Integer.parseInt(employmentYearField.getText()),
				certificateField.getText(), jobTypeField.getText(), experienceField.getText());

		clearButtonWork();
	}

	public void deleatButtonWork() {
		Employee e = null;
		for (int i = 0; i < EmployeeView.data.size(); i++) {
			if (EmployeeView.data.get(i).getEmployeeId() == Integer.parseInt(EmployeeIdField.getText())) {
				e = EmployeeView.data.get(i);
			}
		}

		if (e != null) {
			int idName = e.getNameId();
			int idAddress = e.getAddressId();

			DatabaseConnection.deleteEmployeeRow(e.getEmployeeId());
			EmployeeView.data.remove(e);

			Employee.NameList.remove(new EmployeeName(idName, fNameField.getText(), mNameField.getText(), lNameField.getText()));
			DatabaseConnection.deleteEmployeeName(idName);

			Employee.addressList.remove(new ADDRESS(idAddress, streetField.getText(), CityField.getText()));
			DatabaseConnection.deleteEmployeeAddress(idAddress);

			clearButtonWork();
		}
	}
	
	public void UpdateButtonWork() {
		
		Employee e = null;
		for (int i = 0; i < EmployeeView.data.size(); i++) {
			if (EmployeeView.data.get(i).getEmployeeId() == Integer.parseInt(EmployeeIdField.getText())) {
				e = EmployeeView.data.get(i);
			}
		}
		
		if (e != null) {
			int idName = e.getNameId();
		    EmployeeName updatedName = new EmployeeName(idName, fNameField.getText(), mNameField.getText(), lNameField.getText());
		    Employee.NameList.replaceAll(name -> name.getNameId() == idName ? updatedName : name);
		    DatabaseConnection.updateEmployeeName(idName, fNameField.getText(), mNameField.getText(), lNameField.getText());
		    
		    int idAddress = e.getAddressId();
		    ADDRESS updatedAddress = new ADDRESS(idAddress, streetField.getText(), CityField.getText());
		    Employee.addressList.replaceAll(address -> address.getId() == idAddress ? updatedAddress : address);
		    DatabaseConnection.updateEmployeeAddress(idAddress, streetField.getText(), CityField.getText());

		    
		    int employeeId = Integer.parseInt(EmployeeIdField.getText());
		    Employee updatedEmployee = new Employee(employeeId, EmployeeView.getBreanch(), idName, idAddress,
					phoneField.getText(), Year.of(Integer.parseInt(employmentYearField.getText())),
					certificateField.getText(), jobTypeField.getText(), experienceField.getText());
		    
		    EmployeeView.data.replaceAll(emp -> emp.getEmployeeId() == employeeId ? updatedEmployee : emp);
		    
			DatabaseConnection.updateEmployeeRow(employeeId, EmployeeView.getBreanch(), idName, idAddress,
					phoneField.getText(), Integer.parseInt(employmentYearField.getText()), certificateField.getText(),
					jobTypeField.getText(), Integer.parseInt(experienceField.getText()));
		}

	    clearButtonWork();
	}


	public TextField getEmployeeIdField() {
		return EmployeeIdField;
	}

	public Button getDeleteButton() {
		return DeleteButton;
	}

	public Button getUpdateButton() {
		return updateButton;
	}

	public Button getBackButton() {
		return BackButton;
	}

}
