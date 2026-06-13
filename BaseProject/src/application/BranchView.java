package application;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BranchView {
	
	private Label titleLabel;
	private Button addButton, updateButton, deleteButton, staticalButton;
	private HBox buttonBox;
	private TableView<Branch>  tableView ;
	private VBox vbox;
	static ObservableList<Branch> branches;
	
	BranchView() {
		tableView = new TableView<>();
		
		titleLabel = new Label("BRANCHES");
		titleLabel.setStyle("-fx-font-size: 36px; -fx-font-style: italic; -fx-font-weight: bold;");
		
		addButton = new Button("Add branch");
	    deleteButton = new Button("Delete branch");
	    updateButton = new Button("Update branch");
	    staticalButton = new Button("Statical");
	    
	    String buttonStyle = "-fx-padding: 10px 20px; -fx-font-weight: bold; -fx-border-color: black; -fx-border-radius: 20px; -fx-background-radius: 20px;";
        addButton.setStyle(buttonStyle);
        deleteButton.setStyle(buttonStyle);
        updateButton.setStyle(buttonStyle);
        staticalButton.setStyle(buttonStyle); 
        
        buttonBox = new HBox(20, addButton, deleteButton, updateButton, staticalButton);
        buttonBox.setAlignment(Pos.CENTER);

		TableColumn<Branch, Integer> idColumn = new TableColumn<>("Branch ID");
		idColumn.setCellValueFactory(new PropertyValueFactory<>("branchId"));
		TableColumn<Branch, String> nameColumn = new TableColumn<>("Branch Name");
		nameColumn.setCellValueFactory(new PropertyValueFactory<>("branchName"));
		TableColumn<Branch, String> locationColumn = new TableColumn<>("Branch Location");
		locationColumn.setCellValueFactory(new PropertyValueFactory<>("location"));
		TableColumn<Branch, String> NUM_OF_EMPLOYEES = new TableColumn<>("NUM OF EMPLOYEES");
		NUM_OF_EMPLOYEES.setCellValueFactory(new PropertyValueFactory<>("NUM_OF_EMPLOYEES"));
		TableColumn<Branch, String> SUPERVISOR = new TableColumn<>("SUPERVISOR");
		SUPERVISOR.setCellValueFactory(new PropertyValueFactory<>("SUPERVISOR"));

		tableView.getColumns().addAll(idColumn, nameColumn, locationColumn, NUM_OF_EMPLOYEES, SUPERVISOR);

		Branch.locations = getLocationData();
		getBranchData(); 
		
		vbox = new VBox(30, titleLabel, buttonBox, tableView);
		
		vbox.setPadding(new Insets(40));
		vbox.setStyle("-fx-background-color: #f9f4f0;");
		vbox.setAlignment(Pos.CENTER);	
		vbox.setPrefSize(1300, 660);
		
	}
	
	public void FillTable() {
		tableView.setItems(branches);
	}

	public static void getBranchData() {
		branches = FXCollections.observableArrayList();
		try {
			Connection connection = DatabaseConnection.connectDB();
			String query = "SELECT BRANCHES_ID, NUM_OF_EMPLOYEES, LOCATION_ID, BRANCHES_NAME, SUPERVISOR FROM BRANCHES";
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query);

			while (resultSet.next()) {
				branches.add(new Branch(resultSet.getInt("BRANCHES_ID"), resultSet.getInt("NUM_OF_EMPLOYEES"),
						resultSet.getInt("LOCATION_ID"), resultSet.getString("BRANCHES_NAME"),
						resultSet.getString("SUPERVISOR")));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static ObservableList<LOCATION> getLocationData() {
		ObservableList<LOCATION> lOCATION = FXCollections.observableArrayList();
		try {
			Connection connection = DatabaseConnection.connectDB();
			String query = "SELECT ID, STREET, CITY, COUNTRY FROM LOCATION";
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query);

			while (resultSet.next()) {
				lOCATION.add(new LOCATION(resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3), resultSet.getString(4)));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lOCATION;
	}

	public VBox getVbox() {
		return vbox;
	}

	public Button getAddButton() {
		return addButton;
	}

	public Button getUpdateButton() {
		return updateButton;
	}

	public Button getDeleteButton() {
		return deleteButton;
	}

	public Button getStaticalButton() {
		return staticalButton;
	}

	public TableView<Branch> getTableView() {
		return tableView;
	}


}
