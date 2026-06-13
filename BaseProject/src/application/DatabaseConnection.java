package application;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Properties;

public class DatabaseConnection {
	
	private static String dbUsername = "root";
	private static String dbPassword = "hala.wwa812";
	private static String URL = "127.0.0.1";
	private static String port = "3306";
	private static String dbName = "project";
	private static Connection con;

	public static Connection connectDB() throws ClassNotFoundException, SQLException {
		
		String dbURL = "jdbc:mysql://" + URL + ":" + port + "/" + dbName
			    + "?useUnicode=true&characterEncoding=UTF-8&zeroDateTimeBehavior=ConvertToNull"
			    + "&serverTimezone=GMT&allowPublicKeyRetrieval=true";

		Properties p = new Properties();
		p.setProperty("user", dbUsername);
		p.setProperty("password", dbPassword);
		p.setProperty("useSSL", "false");
		p.setProperty("autoReconnect", "true");

		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection(dbURL, p);
		return con;
	}

	public static void insertName(int idName, String fName, String mName, String lName) {
		String query = "INSERT INTO EMPLOYEE_NAME (NAME_ID, FIRST_NAME, MID_NAME, LAST_NAME) VALUES (?, ?, ?, ?)";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, idName);
			statement.setString(2, fName);
			statement.setString(3, mName);
			statement.setString(4, lName);
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException ee) {
			ee.printStackTrace();
		}
	}

	public static void insertAddress(int idAddress, String street, String city) {
		String query = "INSERT INTO ADDRESS (ADDRESS_ID, STREET, CITY) VALUES (?, ?, ?)";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, idAddress);
			statement.setString(2, street);
			statement.setString(3, city);
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e1) {
			e1.printStackTrace();
		}
	}

	public static void insertEmployee(int empId, int branchId, int idName, int idAddress, String phone, int year,
			String certificate, String jobType, String experience) {
		String query = "INSERT INTO EMPLOYEE (EMPLOYEE_ID, BRANCHES_ID, NAME_ID, ADDRESS_ID, PHONE_NUMBER, YEAR_OF_EMPLOYMENT, CERTIFICATE, JOB_TYPE, EXPERIENCE) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, empId);
			statement.setInt(2, branchId);
			statement.setInt(3, idName);
			statement.setInt(4, idAddress);
			statement.setString(5, phone);
			statement.setInt(6, year);
			statement.setString(7, certificate);
			statement.setString(8, jobType);
			statement.setString(9, experience);
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}

	public static void deleteEmployeeRow(int employeeId) {
		String query = "DELETE FROM EMPLOYEE WHERE EMPLOYEE_ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, employeeId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void deleteEmployeeName(int NameId) {
		String query = "DELETE FROM EMPLOYEE_NAME WHERE NAME_ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, NameId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void deleteEmployeeAddress(int addressId) {
		String query = "DELETE FROM ADDRESS WHERE ADDRESS_ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, addressId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void updateEmployeeAddress(int addressId, String street, String city) {
		String query = "UPDATE ADDRESS SET STREET = ?, CITY = ? WHERE ADDRESS_ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setString(1, street);
			statement.setString(2, city);
			statement.setInt(3, addressId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void updateEmployeeName(int nameId, String firstName, String middleName, String lastName) {
		String query = "UPDATE EMPLOYEE_NAME SET FIRST_NAME = ?, MID_NAME = ?, LAST_NAME = ? WHERE NAME_ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setString(1, firstName);
			statement.setString(2, middleName);
			statement.setString(3, lastName);
			statement.setInt(4, nameId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void updateEmployeeRow(int employeeId, int branchesId, int nameId, int addressId, String phoneNumber,
			int yearOfEmployment, String certificate, String jobType, int experience) {
		String query = "UPDATE EMPLOYEE SET BRANCHES_ID = ?, NAME_ID = ?, ADDRESS_ID = ?, PHONE_NUMBER = ?, "
				+ "YEAR_OF_EMPLOYMENT = ?, CERTIFICATE = ?, JOB_TYPE = ?, EXPERIENCE = ? WHERE EMPLOYEE_ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {

			statement.setInt(1, branchesId);
			statement.setInt(2, nameId);
			statement.setInt(3, addressId);
			statement.setString(4, phoneNumber);
			statement.setInt(5, yearOfEmployment);
			statement.setString(6, certificate);
			statement.setString(7, jobType);
			statement.setInt(8, experience);
			statement.setInt(9, employeeId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void insertBranch(int branchId, String branchName, int numOfEmployees, String supervisor,
			int locationId) {
		String query = "INSERT INTO BRANCHES (BRANCHES_ID, BRANCHES_NAME, NUM_OF_EMPLOYEES, SUPERVISOR, LOCATION_ID) VALUES (?, ?, ?, ?, ?)";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, branchId);
			statement.setString(2, branchName);
			statement.setInt(3, numOfEmployees);
			statement.setString(4, supervisor);
			statement.setInt(5, locationId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void deleteBranchRow(int branchId) {
		String query = "DELETE FROM BRANCHES WHERE BRANCHES_ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, branchId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void updateBranchRow(int branchId, String branchName, int numOfEmployees, String supervisor,
			int locationId) {
		String query = "UPDATE BRANCHES SET BRANCHES_NAME = ?, NUM_OF_EMPLOYEES = ?, SUPERVISOR = ?, LOCATION_ID = ? WHERE BRANCHES_ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setString(1, branchName);
			statement.setInt(2, numOfEmployees);
			statement.setString(3, supervisor);
			statement.setInt(4, locationId);
			statement.setInt(5, branchId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void deleteLocation(int locationId) {
		String query = "DELETE FROM LOCATION WHERE ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, locationId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void updateLocation(int locationId, String street, String city, String country) {
		String query = "UPDATE LOCATION SET STREET = ? , CITY = ? , COUNTRY = ?  WHERE ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setString(1, street);
			statement.setString(2, city);
			statement.setString(3, country);
			statement.setInt(4, locationId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void insertLocation(int locationId, String street, String city, String country) {
		String query = "INSERT INTO LOCATION (ID, STREET, CITY, COUNTRY) VALUES (?, ?, ? , ?)";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, locationId);
			statement.setString(2, street);
			statement.setString(3, city);
			statement.setString(4, country);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void insertProduct(int productId, int branchId, String source, LocalDate importDate,
			LocalDate productionDate, String productSections, LocalDate expirationDate, BigDecimal revenue,
			BigDecimal cost, int quantity) {
		String query = "INSERT INTO PRODUCTS (PRODUCT_ID, BRANCHES_ID, SOURCE, IMPORT_DATE, PRODUCTION_DATE, PRODUCT_SECTIONS, EXPIRATION_DATE, REVENUE, COST, QUANTITY) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, productId);
			statement.setInt(2, branchId);
			statement.setString(3, source);
			statement.setDate(4, java.sql.Date.valueOf(importDate));
			statement.setDate(5, java.sql.Date.valueOf(productionDate));
			statement.setString(6, productSections);
			statement.setDate(7, java.sql.Date.valueOf(expirationDate));
			statement.setBigDecimal(8, revenue);
			statement.setBigDecimal(9, cost);
			statement.setInt(10, quantity);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void deleteProductRow(int productId) {
		String query = "DELETE FROM PRODUCTS WHERE PRODUCT_ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, productId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void updateProductRow(int productId, int branchId, String source, LocalDate importDate,
			LocalDate productionDate, String productSections, LocalDate expirationDate, BigDecimal revenue,
			BigDecimal cost, int quantity) {
		String query = "UPDATE PRODUCTS SET BRANCHES_ID = ?, SOURCE = ?, IMPORT_DATE = ?, PRODUCTION_DATE = ?, PRODUCT_SECTIONS = ?, EXPIRATION_DATE = ?, REVENUE = ?, COST = ?, QUANTITY = ? WHERE PRODUCT_ID = ?";
		try (Connection connection = DatabaseConnection.connectDB();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, branchId);
			statement.setString(2, source);
			statement.setDate(3, java.sql.Date.valueOf(importDate));
			statement.setDate(4, java.sql.Date.valueOf(productionDate));
			statement.setString(5, productSections);
			statement.setDate(6, java.sql.Date.valueOf(expirationDate));
			statement.setBigDecimal(7, revenue);
			statement.setBigDecimal(8, cost);
			statement.setInt(9, quantity);
			statement.setInt(10, productId);
			statement.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}


}
