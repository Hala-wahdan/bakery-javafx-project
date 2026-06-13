package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Year;

public class EmployeeView {
	private static TableView<Employee> tableView;
	private static int breanch;
	private Label titleLabel, SearchLable;
	private TextField SearchText;
	private Button addButton, updateButton, deleteButton, Back;
	private ComboBox<String> searchComboBox;
	private HBox buttonBox;
	private VBox vbox;
	static ObservableList<Employee> data;

    EmployeeView(int breanch) {
    	this.breanch = breanch;
        tableView = new TableView<>();
        
        titleLabel = new Label("Employee");
		titleLabel.setStyle("-fx-font-size: 36px; -fx-font-style: italic; -fx-font-weight: bold;");
		
		SearchLable = new Label("Search");
		SearchLable.setStyle("-fx-font-size: 20px; -fx-font-style: italic; -fx-font-weight: bold;");
		
		SearchText = new TextField();
		
		searchComboBox = new ComboBox<String>();
		searchComboBox.getItems().addAll("Name", "ID", "Type", "Overtime", "Morning OR Evening");
		searchComboBox.setValue("ID");
		
		addButton = new Button("Add Employee");
	    deleteButton = new Button("Delete Employee");
	    updateButton = new Button("Update Employee");
	    Back = new Button("Back");
	    
	    String buttonStyle = "-fx-padding: 10px 20px; -fx-font-weight: bold; -fx-border-color: black; -fx-border-radius: 20px; -fx-background-radius: 20px;";
        addButton.setStyle(buttonStyle);
        deleteButton.setStyle(buttonStyle);
        updateButton.setStyle(buttonStyle);
        Back.setStyle(buttonStyle);
        
        buttonBox = new HBox(20, Back, addButton, deleteButton, updateButton);
        buttonBox.setAlignment(Pos.CENTER);

        // Create columns
        TableColumn<Employee, Integer> employeeIdCol = new TableColumn<>("Employee ID");
        employeeIdCol.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        TableColumn<Employee, Integer> branchesIdCol = new TableColumn<>("Branches ID");
        branchesIdCol.setCellValueFactory(new PropertyValueFactory<>("branchesId"));
        TableColumn<Employee, String> phoneNumberCol = new TableColumn<>("Phone Number");
        phoneNumberCol.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        TableColumn<Employee, String> certificateCol = new TableColumn<>("Certificate");
        certificateCol.setCellValueFactory(new PropertyValueFactory<>("certificate"));
        TableColumn<Employee, String> jobTypeCol = new TableColumn<>("Job Type");
        jobTypeCol.setCellValueFactory(new PropertyValueFactory<>("jobType"));
        TableColumn<Employee, String> experienceCol = new TableColumn<>("Experience");
        experienceCol.setCellValueFactory(new PropertyValueFactory<>("experience"));
        TableColumn<Employee, String> addressCol = new TableColumn<>("Address");
        addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));
        TableColumn<Employee, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        TableColumn<Employee, Year> yearOfEmploymentCol = new TableColumn<>("Year of Employment");
        yearOfEmploymentCol.setCellValueFactory(new PropertyValueFactory<>("yearOfEmployment"));

        tableView.getColumns().addAll(employeeIdCol, branchesIdCol, phoneNumberCol, certificateCol,
                jobTypeCol, experienceCol, addressCol, nameCol, yearOfEmploymentCol);

        Employee.addressList = getAddressData();
        Employee.NameList = getNameData();
        
        
        data = getEmployeeData();
        
        HBox hbox = new HBox(10);
        hbox.setAlignment(Pos.CENTER);
        hbox.getChildren().addAll(SearchLable, searchComboBox, SearchText, buttonBox);
        
        vbox = new VBox(30, titleLabel, hbox, tableView);
		
		vbox.setPadding(new Insets(40));
		vbox.setStyle("-fx-background-color: #f9f4f0;");
		vbox.setAlignment(Pos.CENTER);	
		vbox.setPrefSize(1300, 660);

    }
    
    public void searchByName(String searchName) {
		if (searchName.equals("")) {
			data = getEmployeeData();
			fillTable();
		}else {
			data.clear();
			try {
		        Connection connection = DatabaseConnection.connectDB();
		        
		        String [] name = searchName.split(" ");
		        
		        String query = "SELECT * FROM EMPLOYEE E JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID WHERE (EN.FIRST_NAME LIKE '%" + name[0] + "%' AND EN.LAST_NAME LIKE '%" + name[2]+ "%' AND EN.MID_NAME LIKE '%"+ name[1] +"%') AND E.BRANCHES_ID = " + breanch + " ORDER BY E.EMPLOYEE_ID;";
		        Statement statement = connection.createStatement();
		        ResultSet resultSet = statement.executeQuery(query);
		        
		        while (resultSet.next()) {
		        	int employeeId = resultSet.getInt("EMPLOYEE_ID");
		            int nameId = resultSet.getInt("NAME_ID");
		            int addressId = resultSet.getInt("ADDRESS_ID");
		            String phoneNumber = resultSet.getString("PHONE_NUMBER");
		            String yearOfEmployment = resultSet.getString("YEAR_OF_EMPLOYMENT");
		            String certificate = resultSet.getString("CERTIFICATE");
		            String jobType = resultSet.getString("JOB_TYPE");
		            String experience = resultSet.getString("EXPERIENCE");
		            
		            String[]year = yearOfEmployment.split("-");
		            
			        data.add(0, new Employee(employeeId, breanch, nameId, addressId, phoneNumber,Year.parse(year[0]), certificate, jobType, experience));
			        tableView.setItems(data);
		        }
		    } catch (ClassNotFoundException e) {
		        e.printStackTrace();
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}
	}
    
    public void searchById(int searchId) {
        if (searchId == -1) {
            data = getEmployeeData(); 
            fillTable(); 
        } else {
            data.clear();
            try {
                Connection connection = DatabaseConnection.connectDB();

                String query = "SELECT * FROM EMPLOYEE E JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID WHERE E.EMPLOYEE_ID = " + searchId + " AND E.BRANCHES_ID = " + breanch + " ORDER BY E.EMPLOYEE_ID;";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query);

                while (resultSet.next()) {
                    int employeeId = resultSet.getInt("EMPLOYEE_ID");
                    int nameId = resultSet.getInt("NAME_ID");
                    int addressId = resultSet.getInt("ADDRESS_ID");
                    String phoneNumber = resultSet.getString("PHONE_NUMBER");
                    String yearOfEmployment = resultSet.getString("YEAR_OF_EMPLOYMENT");
                    String certificate = resultSet.getString("CERTIFICATE");
                    String jobType = resultSet.getString("JOB_TYPE");
                    String experience = resultSet.getString("EXPERIENCE");

                    String[] year = yearOfEmployment.split("-");

                    data.add(0, new Employee(employeeId, breanch, nameId, addressId, phoneNumber,
                            Year.parse(year[0]), certificate, jobType, experience));
                    tableView.setItems(data);
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


    
    public void fillTable() {
    	tableView.setItems(data);
    }
    
    public static ObservableList<Employee> getEmployeeData() {
		ObservableList<Employee> employee = FXCollections.observableArrayList();
		try {
			Connection connection = DatabaseConnection.connectDB();			
			
			String query = "SELECT EMPLOYEE_ID, BRANCHES_ID, NAME_ID, ADDRESS_ID, PHONE_NUMBER, YEAR_OF_EMPLOYMENT, CERTIFICATE, JOB_TYPE, EXPERIENCE FROM EMPLOYEE";
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query);

			while (resultSet.next()) {
				int b = resultSet.getInt(2);
				if(b == breanch)
					employee.add(new Employee( resultSet.getInt(1), b , resultSet.getInt(3), resultSet.getInt(4), resultSet.getString(5), Year.of(resultSet.getInt(6)), resultSet.getString(7), resultSet.getString(8), resultSet.getString(9)));
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employee;
	}
    
    public ObservableList<ADDRESS> getAddressData() {
		ObservableList<ADDRESS> ADDRESS = FXCollections.observableArrayList();
		try {
			Connection connection = DatabaseConnection.connectDB();
			String query = "SELECT ADDRESS_ID, STREET, CITY FROM ADDRESS";
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query);

			while (resultSet.next()) {
				ADDRESS.add(new ADDRESS(resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3)));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ADDRESS;
	}
	
	public ObservableList<EmployeeName> getNameData() {
		ObservableList<EmployeeName> Name = FXCollections.observableArrayList();
		try {
			Connection connection = DatabaseConnection.connectDB();
			String query = "SELECT NAME_ID, FIRST_NAME, MID_NAME, LAST_NAME FROM EMPLOYEE_NAME";
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query);

			while (resultSet.next()) {
				Name.add(new EmployeeName(resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3), resultSet.getString(4)));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Name;
	}
	
	public void searchByJobType(String jobType) {
	    if (jobType.equals("")) { 
	        data = getEmployeeData(); 
	        fillTable(); 
	    } else {
	        data.clear();
	        try {
	            Connection connection = DatabaseConnection.connectDB();

	            String query = "SELECT * FROM EMPLOYEE E JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID WHERE E.JOB_TYPE LIKE '%" + jobType + "%' AND E.BRANCHES_ID = " + breanch + " ORDER BY E.EMPLOYEE_ID;";
	            Statement statement = connection.createStatement();
	            ResultSet resultSet = statement.executeQuery(query);

	            while (resultSet.next()) {
	                int employeeId = resultSet.getInt("EMPLOYEE_ID");
	                int nameId = resultSet.getInt("NAME_ID");
	                int addressId = resultSet.getInt("ADDRESS_ID");
	                String phoneNumber = resultSet.getString("PHONE_NUMBER");
	                String yearOfEmployment = resultSet.getString("YEAR_OF_EMPLOYMENT");
	                String certificate = resultSet.getString("CERTIFICATE");
	                String jobTypeResult = resultSet.getString("JOB_TYPE");
	                String experience = resultSet.getString("EXPERIENCE");

	                String[] year = yearOfEmployment.split("-");

	                data.add(0, new Employee(employeeId, breanch, nameId, addressId, phoneNumber,
	                        Year.parse(year[0]), certificate, jobTypeResult, experience));
	            }
	            tableView.setItems(data);
	        } catch (ClassNotFoundException e) {
	            e.printStackTrace();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}
	
	public void searchByOvertime() {
	    try {
	    	data.clear();
	        Connection connection = DatabaseConnection.connectDB();

	        String query = "SELECT E.EMPLOYEE_ID, E.NAME_ID, E.ADDRESS_ID, AD.CITY, AD.STREET, E.PHONE_NUMBER, E.YEAR_OF_EMPLOYMENT, E.CERTIFICATE, E.JOB_TYPE, E.EXPERIENCE, A.TOTAL_HOURS FROM EMPLOYEE E JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID JOIN ADDRESS AD ON E.ADDRESS_ID = AD.ADDRESS_ID JOIN ATTENDANCE A ON A.EMPLOYEE_ID = E.EMPLOYEE_ID WHERE A.TOTAL_HOURS > 7  AND E.BRANCHES_ID = " + breanch + " ORDER BY A.TOTAL_HOURS DESC;";

	        Statement statement = connection.createStatement();
	        ResultSet resultSet = statement.executeQuery(query);

	        while (resultSet.next()) {
	            int employeeId = resultSet.getInt("EMPLOYEE_ID");
	            int nameId = resultSet.getInt("NAME_ID");
	            int addressId = resultSet.getInt("ADDRESS_ID");
	            String phoneNumber = resultSet.getString("PHONE_NUMBER");
	            String yearOfEmployment = resultSet.getString("YEAR_OF_EMPLOYMENT");
	            String certificate = resultSet.getString("CERTIFICATE");
	            String jobType = resultSet.getString("JOB_TYPE");
	            String experience = resultSet.getString("EXPERIENCE");

	            String[] year = yearOfEmployment.split("-");

	            data.add(0, new Employee(employeeId, breanch, nameId, addressId, phoneNumber,
                        Year.parse(year[0]), certificate, jobType, experience));
	        }

	        tableView.setItems(data);
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	public void searchByShift(String shiftType) {
		if (shiftType.equals("")) { 
	        data = getEmployeeData(); 
	        fillTable(); 
	    }else {
	    	data.clear();
		    try {
		        Connection connection = DatabaseConnection.connectDB();

		        if (!shiftType.equalsIgnoreCase("Morning") && !shiftType.equalsIgnoreCase("Evening")) {
		            throw new IllegalArgumentException("Invalid shift type. Must be 'Morning' or 'Evening'.");
		        }

		        String shiftCondition;
		        if (shiftType.equalsIgnoreCase("Morning")) {
		            shiftCondition = "TIME(A.CHECK_IN_TIME) BETWEEN '08:00:00' AND '16:00:00'";
		        } else {
		            shiftCondition = "TIME(A.CHECK_IN_TIME) > '16:00:00'";
		        }

		        String query = "SELECT E.EMPLOYEE_ID, E.NAME_ID, E.ADDRESS_ID, AD.CITY, AD.STREET, E.PHONE_NUMBER, E.YEAR_OF_EMPLOYMENT, E.CERTIFICATE, E.JOB_TYPE, E.EXPERIENCE, A.CHECK_IN_TIME, A.CHECK_IN_TIME FROM EMPLOYEE E JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID JOIN ADDRESS AD ON E.ADDRESS_ID = AD.ADDRESS_ID JOIN ATTENDANCE A ON A.EMPLOYEE_ID = E.EMPLOYEE_ID WHERE " + shiftCondition + "AND E.BRANCHES_ID = " + breanch + " ORDER BY A.CHECK_IN_TIME;";

		        Statement statement = connection.createStatement();
		        ResultSet resultSet = statement.executeQuery(query);

		        while (resultSet.next()) {
		            int employeeId = resultSet.getInt("EMPLOYEE_ID");
		            int nameId = resultSet.getInt("NAME_ID");
		            int addressId = resultSet.getInt("ADDRESS_ID");
		            String phoneNumber = resultSet.getString("PHONE_NUMBER");
		            String yearOfEmployment = resultSet.getString("YEAR_OF_EMPLOYMENT");
		            String certificate = resultSet.getString("CERTIFICATE");
		            String jobType = resultSet.getString("JOB_TYPE");
		            String experience = resultSet.getString("EXPERIENCE");

		            String[] year = yearOfEmployment.split("-");

		            data.add(new Employee(employeeId, breanch, nameId, addressId, phoneNumber,
		                    Year.parse(year[0]), certificate, jobType, experience));
		        }

		        tableView.setItems(data); 
		    } catch (IllegalArgumentException e) {
		        System.out.println(e.getMessage());
		    } catch (ClassNotFoundException | SQLException e) {
		        e.printStackTrace();
		    }
	    }
	}



	public TableView<Employee> getTableView() {
		return tableView;
	}

	public static int getBreanch() {
		return breanch;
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

	public TextField getSearchText() {
		return SearchText;
	}

	public Button getBack() {
		return Back;
	}
	
	public ComboBox<String> getSearchComboBox() {
		return searchComboBox;
	}

	public VBox getVbox() {
		return vbox;
	}
}

