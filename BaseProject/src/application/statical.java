package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class statical {

	private ComboBox<String> comboBox;
	private TextField textField;
	private TextArea textArea;
	private VBox vbox;
	private Button Back;

	statical() {
		textArea = new TextArea();
		textArea.setStyle("-fx-border-radius: 20;");
		textArea.setMinHeight(400);
		textArea.setEditable(false);
		
		textField = new TextField();
		textField.setStyle("-fx-border-radius: 20;");

		comboBox = new ComboBox<String>();
		comboBox.getItems().addAll("sorted by name", "sorted by salary", "sorted by year of employment", 
				"sorted by ID", "Isolate employees by job type", "Isolate employees who have overtime hours","sort By Import Date",
			    "Isolate products by source","sort Products By Production Date","sort Products By Expiry Date",
			    "search Products By Remaining Quantity","search Product Info","sort Products By Price","search Product By Type");
		
		
		Back = new Button("Back");
		String buttonStyle = "-fx-padding: 10px 20px; -fx-font-weight: bold; -fx-border-color: black; -fx-border-radius: 20px; -fx-background-radius: 20px;";
		Back.setStyle(buttonStyle);

		HBox hbox = new HBox(10);
		hbox.setAlignment(Pos.CENTER);
		hbox.getChildren().addAll(Back, comboBox, textField);
		
		vbox = new VBox(20);
		vbox.setAlignment(Pos.CENTER);
		vbox.getChildren().addAll(hbox, textArea);
	}

	public void sortbyName() {
		textArea.clear();
		try {
			Connection connection = DatabaseConnection.connectDB();
			String query = "SELECT * FROM  EMPLOYEE E JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID ORDER BY EN.FIRST_NAME, EN.MID_NAME, EN.LAST_NAME;";
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query);

			while (resultSet.next()) {
				int employeeId = resultSet.getInt("EMPLOYEE_ID");
				String firstName = resultSet.getString("FIRST_NAME");
				String midName = resultSet.getString("MID_NAME");
				String lastName = resultSet.getString("LAST_NAME");

				textArea.appendText("ID: " + employeeId + ", Name: " + firstName + (" ") + midName + " " + lastName + "\n");
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	public void sortBySalary() {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();
			String query = "SELECT E.EMPLOYEE_ID, EN.FIRST_NAME, EN.MID_NAME, EN.LAST_NAME, SUM(A.HOURLY_PRICE * A.TOTAL_HOURS) AS TOTAL_SALARY FROM EMPLOYEE E JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID JOIN ATTENDANCE A ON E.EMPLOYEE_ID = A.EMPLOYEE_ID GROUP BY E.EMPLOYEE_ID, EN.FIRST_NAME, EN.MID_NAME, EN.LAST_NAME ORDER BY TOTAL_SALARY DESC; ";
	        Statement statement = connection.createStatement();
	        ResultSet resultSet = statement.executeQuery(query);

	        while (resultSet.next()) {
	            int employeeId = resultSet.getInt("EMPLOYEE_ID");
	            String firstName = resultSet.getString("FIRST_NAME");
	            String midName = resultSet.getString("MID_NAME");
	            String lastName = resultSet.getString("LAST_NAME");
	            double totalSalary = resultSet.getDouble("TOTAL_SALARY");

	            textArea.appendText(
	                "ID: " + employeeId +
	                ", Name: " + firstName + " " + midName + " " + lastName +
	                ", Total Salary: " + totalSalary + "\n"
	            );
	        }
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	public void sortByEmploymentYear() {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();
	        String query = "SELECT * FROM EMPLOYEE E JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID ORDER BY E.YEAR_OF_EMPLOYMENT;";
	        Statement statement = connection.createStatement();
	        ResultSet resultSet = statement.executeQuery(query);

	        while (resultSet.next()) {
	            int employeeId = resultSet.getInt("EMPLOYEE_ID");
	            String firstName = resultSet.getString("FIRST_NAME");
	            String midName = resultSet.getString("MID_NAME");
	            String lastName = resultSet.getString("LAST_NAME");
	            int yearOfEmployment = resultSet.getInt("YEAR_OF_EMPLOYMENT");  // جلب السنة

	            textArea.appendText("ID: " + employeeId + ", Name: " + firstName + " " + midName + " " + lastName 
	                + ", Year of Employment: " + yearOfEmployment + "\n");
	        }
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	

	public void sortById() {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();
			String query = "SELECT * FROM  EMPLOYEE E JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID ORDER BY E.EMPLOYEE_ID;";
	        Statement statement = connection.createStatement();
	        ResultSet resultSet = statement.executeQuery(query);
	        
	        while (resultSet.next()) {
	            int employeeId = resultSet.getInt("EMPLOYEE_ID");
	            String firstName = resultSet.getString("FIRST_NAME");
	            String midName = resultSet.getString("MID_NAME");
	            String lastName = resultSet.getString("LAST_NAME");

	            textArea.appendText(
	                "ID: " + employeeId + ", Name: " + firstName + " " + midName + " " + lastName + "\n");
	        }
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	
	
	
	
	public void sortByImportDate() {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();

	        String query = "SELECT * FROM EMPLOYEE E " +
	                       "JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID " +
	                       "ORDER BY E.YEAR_OF_EMPLOYMENT;";

	        Statement statement = connection.createStatement();
	        ResultSet resultSet = statement.executeQuery(query);

	        while (resultSet.next()) {
	            int employeeId = resultSet.getInt("EMPLOYEE_ID");
	            String firstName = resultSet.getString("FIRST_NAME");
	            String midName = resultSet.getString("MID_NAME");
	            String lastName = resultSet.getString("LAST_NAME");
	            int yearOfEmployment = resultSet.getInt("YEAR_OF_EMPLOYMENT");

	            textArea.appendText(
	                "ID: " + employeeId +
	                ", Name: " + firstName + " " + midName + " " + lastName +
	                ", Year of Employment: " + yearOfEmployment + "\n");
	        }
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	
	public void sortProductsByProductionDate() {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();

	        String query = "SELECT PRODUCT_ID, SOURCE, IMPORT_DATE, PRODUCTION_DATE, PRODUCT_SECTIONS, EXPIRATION_DATE, REVENUE, COST, QUANTITY, PROFIT " +
	                       "FROM PRODUCTS " +
	                       "ORDER BY PRODUCTION_DATE;";

	        Statement statement = connection.createStatement();
	        ResultSet resultSet = statement.executeQuery(query);

	        while (resultSet.next()) {
	            int productId = resultSet.getInt("PRODUCT_ID");
	            String source = resultSet.getString("SOURCE");
	            Date importDate = resultSet.getDate("IMPORT_DATE");
	            Date productionDate = resultSet.getDate("PRODUCTION_DATE");
	            String productSections = resultSet.getString("PRODUCT_SECTIONS");
	            Date expirationDate = resultSet.getDate("EXPIRATION_DATE");
	            double revenue = resultSet.getDouble("REVENUE");
	            double cost = resultSet.getDouble("COST");
	            int quantity = resultSet.getInt("QUANTITY");
	            double profit = resultSet.getDouble("PROFIT");

	            textArea.appendText("ID: " + productId +
	                                ", Source: " + source +
	                                ", Import Date: " + importDate +
	                                ", Production Date: " + productionDate +
	                                ", Product Sections: " + productSections +
	                                ", Expiration Date: " + expirationDate +
	                                ", Revenue: " + revenue +
	                                ", Cost: " + cost +
	                                ", Quantity: " + quantity +
	                                ", Profit: " + profit + "\n");
	        }
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	
	public void sortProductsByExpiryDate() {
		  textArea.clear();
		    try {
		        Connection connection = DatabaseConnection.connectDB();

		        String query = "SELECT PRODUCT_ID, SOURCE, IMPORT_DATE, PRODUCTION_DATE, PRODUCT_SECTIONS, EXPIRATION_DATE, REVENUE, COST, QUANTITY, PROFIT " +
		                       "FROM PRODUCTS " +
		                       "ORDER BY EXPIRATION_DATE;";

		        Statement statement = connection.createStatement();
		        ResultSet resultSet = statement.executeQuery(query);

		        while (resultSet.next()) {
		            int productId = resultSet.getInt("PRODUCT_ID");
		            String source = resultSet.getString("SOURCE");
		            Date importDate = resultSet.getDate("IMPORT_DATE");
		            Date productionDate = resultSet.getDate("PRODUCTION_DATE");
		            String productSections = resultSet.getString("PRODUCT_SECTIONS");
		            Date expirationDate = resultSet.getDate("EXPIRATION_DATE");
		            double revenue = resultSet.getDouble("REVENUE");
		            double cost = resultSet.getDouble("COST");
		            int quantity = resultSet.getInt("QUANTITY");
		            double profit = resultSet.getDouble("PROFIT");

		            textArea.appendText("ID: " + productId +
		                                ", Source: " + source +
		                                ", Import Date: " + importDate +
		                                ", Production Date: " + productionDate +
		                                ", Product Sections: " + productSections +
		                                ", Expiration Date: " + expirationDate +
		                                ", Revenue: " + revenue +
		                                ", Cost: " + cost +
		                                ", Quantity: " + quantity +
		                                ", Profit: " + profit + "\n");
		        }
		    } catch (ClassNotFoundException e) {
		        e.printStackTrace();
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}


	public void searchProductsByRemainingQuantity(int quantity) {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();

	        String query = "SELECT PRODUCT_ID, BRANCHES_ID, SOURCE, PRODUCT_SECTIONS, QUANTITY, PROFIT " +
	                       "FROM PRODUCTS " +
	                       "WHERE QUANTITY = ? " +
	                       "ORDER BY QUANTITY";

	        PreparedStatement statement = connection.prepareStatement(query);
	        statement.setInt(1, quantity);

	        ResultSet resultSet = statement.executeQuery();

	        while (resultSet.next()) {
	            int productId = resultSet.getInt("PRODUCT_ID");
	            int branchId = resultSet.getInt("BRANCHES_ID");
	            String source = resultSet.getString("SOURCE");
	            String section = resultSet.getString("PRODUCT_SECTIONS");
	            int remaining = resultSet.getInt("QUANTITY");
	            double profit = resultSet.getDouble("PROFIT");

	            textArea.appendText("ID: " + productId +
	                                ", Branch ID: " + branchId +
	                                ", Source: " + source +
	                                ", Section: " + section +
	                                ", Quantity: " + remaining +
	                                ", Profit: " + profit + "\n");
	        }
	    } catch (ClassNotFoundException | SQLException e) {
	        e.printStackTrace();
	    }
	}


	public void searchProductsBySource(String source) {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();

	        String query = "SELECT * FROM PRODUCTS WHERE SOURCE LIKE ?";

	        PreparedStatement preparedStatement = connection.prepareStatement(query);
	        preparedStatement.setString(1, "%" + source + "%");

	        ResultSet resultSet = preparedStatement.executeQuery();

	        while (resultSet.next()) {
	            int productId = resultSet.getInt("PRODUCT_ID");
	            String productSource = resultSet.getString("SOURCE");
	            Date importDate = resultSet.getDate("IMPORT_DATE");
	            Date productionDate = resultSet.getDate("PRODUCTION_DATE");
	            String productSections = resultSet.getString("PRODUCT_SECTIONS");
	            Date expirationDate = resultSet.getDate("EXPIRATION_DATE");
	            double revenue = resultSet.getDouble("REVENUE");
	            double cost = resultSet.getDouble("COST");
	            int quantity = resultSet.getInt("QUANTITY");
	            double profit = resultSet.getDouble("PROFIT");

	            textArea.appendText("ID: " + productId +
	                                ", Source: " + productSource +
	                                ", Import Date: " + importDate +
	                                ", Production Date: " + productionDate +
	                                ", Product Sections: " + productSections +
	                                ", Expiration Date: " + expirationDate +
	                                ", Revenue: " + revenue +
	                                ", Cost: " + cost +
	                                ", Quantity: " + quantity +
	                                ", Profit: " + profit + "\n");
	        }
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	public void searchProductInfo(String input) {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();

	        String query;
	        PreparedStatement preparedStatement;

	        if (input.matches("\\d+")) {
	            query = "SELECT * FROM PRODUCTS WHERE PRODUCT_ID = ?";
	            preparedStatement = connection.prepareStatement(query);
	            preparedStatement.setInt(1, Integer.parseInt(input));
	        } else {
	            query = "SELECT * FROM PRODUCTS WHERE PRODUCT_SECTIONS LIKE ?";
	            preparedStatement = connection.prepareStatement(query);
	            preparedStatement.setString(1, "%" + input + "%");
	        }

	        ResultSet resultSet = preparedStatement.executeQuery();

	        while (resultSet.next()) {
	            int productId = resultSet.getInt("PRODUCT_ID");
	            String productSections = resultSet.getString("PRODUCT_SECTIONS");
	            String source = resultSet.getString("SOURCE");
	            int quantity = resultSet.getInt("QUANTITY");
	            Date productionDate = resultSet.getDate("PRODUCTION_DATE");
	            Date expirationDate = resultSet.getDate("EXPIRATION_DATE");
	            double revenue = resultSet.getDouble("REVENUE");
	            double cost = resultSet.getDouble("COST");
	            double profit = resultSet.getDouble("PROFIT");

	            textArea.appendText("ID: " + productId +
	                                ", Sections: " + productSections +
	                                ", Source: " + source +
	                                ", Quantity: " + quantity +
	                                ", Production Date: " + productionDate +
	                                ", Expiration Date: " + expirationDate +
	                                ", Revenue: " + revenue +
	                                ", Cost: " + cost +
	                                ", Profit: " + profit + "\n");
	        }
	    } catch (ClassNotFoundException | SQLException e) {
	        e.printStackTrace();
	    }
	}

	public void sortProductsByPrice() {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();

	        String query = "SELECT PRODUCT_ID, PRODUCT_SECTIONS, SOURCE, REVENUE " +
	                       "FROM PRODUCTS " +
	                       "ORDER BY REVENUE;";

	        Statement statement = connection.createStatement();
	        ResultSet resultSet = statement.executeQuery(query);

	        while (resultSet.next()) {
	            int productId = resultSet.getInt("PRODUCT_ID");
	            String productSections = resultSet.getString("PRODUCT_SECTIONS");
	            String source = resultSet.getString("SOURCE");
	            double revenue = resultSet.getDouble("REVENUE");

	            textArea.appendText("ID: " + productId +
	                                ", Sections: " + productSections +
	                                ", Source: " + source +
	                                ", Price (Revenue): " + revenue + "\n");
	        }
	    } catch (ClassNotFoundException | SQLException e) {
	        e.printStackTrace();
	    }
	}


	public void searchProductByType(String type) {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();

	        String query = "SELECT PRODUCT_ID, PRODUCT_SECTIONS, SOURCE, REVENUE " +
	                       "FROM PRODUCTS " +
	                       "WHERE PRODUCT_SECTIONS LIKE ?";

	        PreparedStatement statement = connection.prepareStatement(query);
	        statement.setString(1, "%" + type + "%");

	        ResultSet resultSet = statement.executeQuery();

	        while (resultSet.next()) {
	            int productId = resultSet.getInt("PRODUCT_ID");
	            String productSections = resultSet.getString("PRODUCT_SECTIONS");
	            String source = resultSet.getString("SOURCE");
	            double revenue = resultSet.getDouble("REVENUE");

	            textArea.appendText("ID: " + productId +
	                                ", Section: " + productSections +
	                                ", Source: " + source +
	                                ", Revenue: " + revenue + "\n");
	        }
	    } catch (ClassNotFoundException | SQLException e) {
	        e.printStackTrace();
	    }
	}


	

	
	public void searchByJobType(String jobType) {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();

	        String query = "SELECT E.EMPLOYEE_ID, EN.FIRST_NAME, EN.MID_NAME, EN.LAST_NAME, AD.CITY, AD.STREET, E.PHONE_NUMBER, E.YEAR_OF_EMPLOYMENT, E.CERTIFICATE, E.JOB_TYPE, E.EXPERIENCE FROM EMPLOYEE E JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID JOIN ADDRESS AD ON E.ADDRESS_ID = AD.ADDRESS_ID WHERE E.JOB_TYPE LIKE '%" + jobType + "%';";
	        
	        Statement statement = connection.createStatement();
	        ResultSet resultSet = statement.executeQuery(query);

	        while (resultSet.next()) {
	            int employeeId = resultSet.getInt("EMPLOYEE_ID");
	            String firstName = resultSet.getString("FIRST_NAME");
	            String midName = resultSet.getString("MID_NAME");
	            String lastName = resultSet.getString("LAST_NAME");
	            String city = resultSet.getString("CITY");
	            String street = resultSet.getString("STREET");
	            String phoneNumber = resultSet.getString("PHONE_NUMBER");
	            String yearOfEmployment = resultSet.getString("YEAR_OF_EMPLOYMENT");
	            String certificate = resultSet.getString("CERTIFICATE");
	            String jobTypeResult = resultSet.getString("JOB_TYPE");
	            String experience = resultSet.getString("EXPERIENCE");

	            String[] year = yearOfEmployment.split("-");

	            textArea.appendText("ID: " + employeeId + ", Name: " + firstName + " " + midName + " " + lastName +", Address: " + city + ", " + street + ", Phone: " + phoneNumber +", Year of Employment: " + year[0] +", Certificate: " + certificate + ", Job Type: " + jobTypeResult +", Experience: " + experience + "\n");
	        }
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	
	
	public void searchByOvertime() {
	    textArea.clear();
	    try {
	        Connection connection = DatabaseConnection.connectDB();

	        String query = "SELECT E.EMPLOYEE_ID, EN.FIRST_NAME, EN.MID_NAME, EN.LAST_NAME, AD.CITY, AD.STREET, E.PHONE_NUMBER, E.YEAR_OF_EMPLOYMENT, E.CERTIFICATE, E.JOB_TYPE, E.EXPERIENCE, A.TOTAL_HOURS FROM EMPLOYEE E JOIN EMPLOYEE_NAME EN ON E.NAME_ID = EN.NAME_ID JOIN ADDRESS AD ON E.ADDRESS_ID = AD.ADDRESS_ID JOIN ATTENDANCE A ON A.EMPLOYEE_ID = E.EMPLOYEE_ID WHERE A.TOTAL_HOURS > 7 ORDER BY A.TOTAL_HOURS DESC;";

	        Statement statement = connection.createStatement();
	        ResultSet resultSet = statement.executeQuery(query);

	        while (resultSet.next()) {
	            int employeeId = resultSet.getInt("EMPLOYEE_ID");
	            String firstName = resultSet.getString("FIRST_NAME");
	            String midName = resultSet.getString("MID_NAME");
	            String lastName = resultSet.getString("LAST_NAME");
	            String city = resultSet.getString("CITY");
	            String street = resultSet.getString("STREET");
	            String phoneNumber = resultSet.getString("PHONE_NUMBER");
	            String yearOfEmployment = resultSet.getString("YEAR_OF_EMPLOYMENT");
	            String certificate = resultSet.getString("CERTIFICATE");
	            String jobType = resultSet.getString("JOB_TYPE");
	            String experience = resultSet.getString("EXPERIENCE");
	            int overtimeHours = resultSet.getInt("TOTAL_HOURS");

	            String[] year = yearOfEmployment.split("-");

	            textArea.appendText("ID: " + employeeId + ", Name: " + firstName + " " + midName + " " + lastName + ", Address: " + city + ", " + street + ", Phone: " + phoneNumber + ", Year of Employment: " + year[0] + ", Certificate: " + certificate + ", Job Type: " + jobType + ", Experience: " + experience + ", Overtime Hours: " + overtimeHours + "\n");
	        }
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}


	public ComboBox<String> getComboBox() {
		return comboBox;
	}

	public Button getBack() {
		return Back;
	}

	public TextField getTextField() {
		return textField;
	}

	public VBox getVbox() {
		return vbox;
	}

}
