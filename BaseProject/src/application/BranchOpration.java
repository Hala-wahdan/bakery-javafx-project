package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

//import javafx.geometry.Insets;
//import javafx.geometry.Pos;
//import javafx.scene.control.*;
//import javafx.scene.layout.*;
//import javafx.scene.text.Font;

public class BranchOpration {
	
	
	private HBox titleBox;
    private GridPane leftColumn, rightColumn;
    private TextField branchIdField, branchNameField, numOfEmployeesField, supervisorField, countryField, cityField, streetField;
    private Label branchIdLabel, branchNameLabel, numOfEmployeesLabel, supervisorLabel, countryLabel, cityLabel, streetLabel, title;
    private Button addButton, clearButton, DeleteButton, updateButton, BackButton;
    private VBox root;

    BranchOpration() {
        title = new Label("update Branch");
        title.setFont(Font.font("Arial", 48));
        title.setStyle("-fx-background-color: #f4d6b5; -fx-background-radius: 20;");
        title.setPadding(new Insets(30, 60, 30, 60));

        titleBox = new HBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(30, 0, 50, 0));

        leftColumn = new GridPane();
        leftColumn.setVgap(40);
        leftColumn.setHgap(20);

        branchIdLabel = new Label("Branch ID (existing):");
        branchIdLabel.setFont(Font.font("Arial", 24));
        branchIdField = new TextField();
        branchIdField.setStyle("-fx-background-radius: 20;");

        branchNameLabel = new Label("Branch Name:");
        branchNameLabel.setFont(Font.font("Arial", 24));
        branchNameField = new TextField();
        branchNameField.setStyle("-fx-background-radius: 20;");

        numOfEmployeesLabel = new Label("Number of Employees:");
        numOfEmployeesLabel.setFont(Font.font("Arial", 24));
        numOfEmployeesField = new TextField();
        numOfEmployeesField.setStyle("-fx-background-radius: 20;");

        supervisorLabel = new Label("Supervisor:");
        supervisorLabel.setFont(Font.font("Arial", 24));
        supervisorField = new TextField();
        supervisorField.setStyle("-fx-background-radius: 20;");

        rightColumn = new GridPane();
        rightColumn.setVgap(40);
        rightColumn.setHgap(20);

        countryLabel = new Label("Country:");
        countryLabel.setFont(Font.font("Arial", 24));
        countryField = new TextField();
        countryField.setStyle("-fx-background-radius: 20;");

        cityLabel = new Label("City:");
        cityLabel.setFont(Font.font("Arial", 24));
        cityField = new TextField();
        cityField.setStyle("-fx-background-radius: 20;");

        streetLabel = new Label("Street:");
        streetLabel.setFont(Font.font("Arial", 24));
        streetField = new TextField();
        streetField.setStyle("-fx-background-radius: 20;");

        addButton = new Button("Add Branch");
        addButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
        addButton.setPrefWidth(240);
        addButton.setPrefHeight(40);
        addButton.setStyle(addButton.getStyle() + " -fx-background-radius: 20;");
        
        clearButton = new Button("clear");
        clearButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
        clearButton.setPrefWidth(240);
        clearButton.setPrefHeight(40);
        clearButton.setStyle(clearButton.getStyle() + " -fx-background-radius: 20;");
        clearButton.setOnAction(e -> clearButtonWork());
        
        DeleteButton = new Button("Delete Branch");
        DeleteButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
        DeleteButton.setPrefWidth(240);
        DeleteButton.setPrefHeight(40);
        DeleteButton.setStyle(DeleteButton.getStyle() + " -fx-background-radius: 20;");
        
        updateButton = new Button("Update Branch");
        updateButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
        updateButton.setPrefWidth(240);
        updateButton.setPrefHeight(40);
        updateButton.setStyle(updateButton.getStyle() + " -fx-background-radius: 20;");
        
        BackButton = new Button("Back");
        BackButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
        BackButton.setPrefWidth(240);
        BackButton.setPrefHeight(40);
        BackButton.setStyle(updateButton.getStyle() + " -fx-background-radius: 20;");
        
        leftColumn.add(branchIdLabel, 0, 0);
        leftColumn.add(branchIdField, 1, 0);
        leftColumn.add(branchNameLabel, 0, 1);
        leftColumn.add(branchNameField, 1, 1);
        leftColumn.add(numOfEmployeesLabel, 0, 2);
        leftColumn.add(numOfEmployeesField, 1, 2);
        leftColumn.add(supervisorLabel, 0, 3);
        leftColumn.add(supervisorField, 1, 3);
        leftColumn.add(BackButton, 0, 4);
        
        rightColumn.add(countryLabel, 0, 0);
        rightColumn.add(countryField, 1, 0);
        rightColumn.add(cityLabel, 0, 1);
        rightColumn.add(cityField, 1, 1);
        rightColumn.add(streetLabel, 0, 2);
        rightColumn.add(streetField, 1, 2);
        rightColumn.add(clearButton, 0, 4);
        
        HBox formRow = new HBox(100, leftColumn, rightColumn);
        formRow.setAlignment(Pos.CENTER);

        root = new VBox(titleBox, formRow);
        root.setPadding(new Insets(60));
        root.setStyle("-fx-background-color: #f2ebe4;");
        root.setSpacing(40);
    }
    
    public void addInterFace() {
		title.setText("Add Branch");
		branchIdField.setEditable(false);
        branchIdField.setText(String.valueOf(Branch.getAutoIncrement()));
        if(leftColumn.getChildren().contains(DeleteButton)) {
        	leftColumn.getChildren().remove(DeleteButton);
        }
        if(leftColumn.getChildren().contains(updateButton)) {
        	leftColumn.getChildren().remove(updateButton);
        }
        if(!leftColumn.getChildren().contains(addButton))
        	leftColumn.add(addButton, 1, 4);        
	}

	public void deleteInterFace() {
		clearButtonWork();
		branchIdField.setText("");
		branchIdField.setEditable(true);
		title.setText("Delete Branch");
		
		if(leftColumn.getChildren().contains(addButton)) {
        	leftColumn.getChildren().remove(addButton);
        }
        if(leftColumn.getChildren().contains(updateButton)) {
        	leftColumn.getChildren().remove(updateButton);
        }
        if(!leftColumn.getChildren().contains(DeleteButton))
        	leftColumn.add(DeleteButton, 1, 4);

		branchIdField.setOnAction(e -> {
			BranchIdFieldWork();
		});
	}

	public void BranchIdFieldWork() {	
		
		Branch b = null;
		for (int i = 0; i < BranchView.branches.size(); i++) {
			if (BranchView.branches.get(i).getBranchId() == Integer.parseInt(branchIdField.getText()))
				b = BranchView.branches.get(i);
		}
		if (b != null) {
			branchNameField.setText(b.getBranchName());
			numOfEmployeesField.setText(String.valueOf(b.getNUM_OF_EMPLOYEES()));
			supervisorField.setText(b.getSUPERVISOR());
			String [] Address = b.getLocation().split(", ");
			countryField.setText(Address[0]);
			cityField.setText(Address[1]);
			streetField.setText(Address[2]);
		}
	}

	public void updateInterFace() {
		title.setText("Update Branch");
		branchIdField.setEditable(true);
		branchIdField.setText("");
		
		if(leftColumn.getChildren().contains(addButton)) {
        	leftColumn.getChildren().remove(addButton);
        }
        if(leftColumn.getChildren().contains(DeleteButton)) {
        	leftColumn.getChildren().remove(DeleteButton);
        }
        if(!leftColumn.getChildren().contains(updateButton)) {
        	leftColumn.add(updateButton, 1, 4);
        }
    	
		branchIdField.setOnAction(e -> {
			BranchIdFieldWork();
		});
	}
	
	public void clearButtonWork() {
		branchNameField.setText("");
		numOfEmployeesField.setText("");
		supervisorField.setText("");
		countryField.setText("");
		cityField.setText("");
		streetField.setText("");
	}
	
	public void AddBranchButtonWork() {
	    int locationId = LOCATION.getAutoIncrement();
	    Branch.locations.add(new LOCATION(locationId, streetField.getText(), cityField.getText(), countryField.getText())); 
	    DatabaseConnection.insertLocation(locationId, streetField.getText(), cityField.getText(), countryField.getText()); 

	    int branchId = Integer.parseInt(branchIdField.getText()) ;
	    
	    BranchView.branches.add(new Branch(branchId, Integer.parseInt(numOfEmployeesField.getText()), locationId, branchNameField.getText(), supervisorField.getText()));
	    DatabaseConnection.insertBranch(branchId, branchNameField.getText(), Integer.parseInt(numOfEmployeesField.getText()), supervisorField.getText(), locationId); // Insert branch into DB

	    clearButtonWork(); 
	}

	public void DeleteBranchButtonWork() {
	    Branch branchToDelete = null;
	    for (int i = 0; i < BranchView.branches.size(); i++) {
	        if (BranchView.branches.get(i).getBranchId() == Integer.parseInt(branchIdField.getText())) {
	            branchToDelete = BranchView.branches.get(i);
	        }
	    }

	    if (branchToDelete != null) {
	        int branchId = branchToDelete.getBranchId();
	        int locationId = branchToDelete.getLOCATION_ID();

	        DatabaseConnection.deleteBranchRow(branchId);
	        BranchView.branches.remove(branchToDelete);

	        Branch.locations.remove(new LOCATION(locationId, streetField.getText(), cityField.getText(), countryField.getText())); 
	        DatabaseConnection.deleteLocation(locationId);

	        clearButtonWork(); 
	    }
	}

	public void UpdateBranchButtonWork() {
	    Branch branchToUpdate = null;
	    for (int i = 0; i < BranchView.branches.size(); i++) {
	        if (BranchView.branches.get(i).getBranchId() == Integer.parseInt(branchIdField.getText())) {
	            branchToUpdate = BranchView.branches.get(i);
	        }
	    }

	    if (branchToUpdate != null) {
	        int branchId = branchToUpdate.getBranchId();
	        int locationId = branchToUpdate.getLOCATION_ID();

	        LOCATION updatedLocation = new LOCATION(locationId, streetField.getText(), cityField.getText(), countryField.getText());
	        Branch.locations.replaceAll(location -> location.getId() == locationId ? updatedLocation : location);
	        DatabaseConnection.updateLocation(locationId, streetField.getText(), cityField.getText(), countryField.getText());

	        Branch updatedBranch = new Branch(branchId, Integer.parseInt(numOfEmployeesField.getText()), locationId, branchNameField.getText(), supervisorField.getText());
	        BranchView.branches.replaceAll(branch -> branch.getBranchId() == branchId ? updatedBranch : branch);

	        DatabaseConnection.updateBranchRow(branchId, branchNameField.getText(), Integer.parseInt(numOfEmployeesField.getText()), supervisorField.getText(), locationId);
	    }

	    clearButtonWork();
	}

    
	public Button getAddButton() {
		return addButton;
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

	public VBox getRoot() {
		return root;
	}

}
