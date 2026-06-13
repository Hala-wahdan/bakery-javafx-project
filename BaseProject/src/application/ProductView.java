package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Date;

public class ProductView {

	private TableView<Product> tableView;
	static int breanch;
	private Label titleLabel;
	private Button addButton, updateButton, deleteButton, Back;
	private HBox buttonBox;
	private VBox vbox;
	static ObservableList<Product> product;

	ProductView(int breanch) {
		tableView = new TableView<>();
		this.breanch = breanch;

		titleLabel = new Label("Product");
		titleLabel.setStyle("-fx-font-size: 36px; -fx-font-style: italic; -fx-font-weight: bold;");

		addButton = new Button("Add Product");
		deleteButton = new Button("Delete Product");
		updateButton = new Button("Update Product");
		Back = new Button("Back");

		String buttonStyle = "-fx-padding: 10px 20px; -fx-font-weight: bold; -fx-border-color: black; -fx-border-radius: 20px; -fx-background-radius: 20px;";
		addButton.setStyle(buttonStyle);
		deleteButton.setStyle(buttonStyle);
		updateButton.setStyle(buttonStyle);
		Back.setStyle(buttonStyle);
		

		buttonBox = new HBox(20, Back, addButton, deleteButton, updateButton);
		buttonBox.setAlignment(Pos.CENTER);

		TableColumn<Product, Integer> productIdColumn = new TableColumn<>("Product ID");
		productIdColumn.setCellValueFactory(new PropertyValueFactory<>("productId"));
		
		TableColumn<Product, Integer> branchesIdColumn = new TableColumn<>("Branch ID");
		branchesIdColumn.setCellValueFactory(new PropertyValueFactory<>("branchesId"));
		
		TableColumn<Product, String> sourceColumn = new TableColumn<>("Source");
		sourceColumn.setCellValueFactory(new PropertyValueFactory<>("source"));
		
		TableColumn<Product, Date> importDateColumn = new TableColumn<>("Import Date");
		importDateColumn.setCellValueFactory(new PropertyValueFactory<>("importDate"));
		
		TableColumn<Product, Date> productionDateColumn = new TableColumn<>("Production Date");
		productionDateColumn.setCellValueFactory(new PropertyValueFactory<>("productionDate"));
		
		TableColumn<Product, String> productSectionsColumn = new TableColumn<>("Product Sections");
		productSectionsColumn.setCellValueFactory(new PropertyValueFactory<>("productSections"));
		
		TableColumn<Product, Date> expirationDateColumn = new TableColumn<>("Expiration Date");
		expirationDateColumn.setCellValueFactory(new PropertyValueFactory<>("expirationDate"));
		
		TableColumn<Product, Double> revenueColumn = new TableColumn<>("Revenue");
		revenueColumn.setCellValueFactory(new PropertyValueFactory<>("revenue"));
		
		TableColumn<Product, Double> costColumn = new TableColumn<>("Cost");
		costColumn.setCellValueFactory(new PropertyValueFactory<>("cost"));
		
		TableColumn<Product, Integer> quantityColumn = new TableColumn<>("Quantity");
		quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
		
		TableColumn<Product, Double> profitColumn = new TableColumn<>("Profit");
		profitColumn.setCellValueFactory(new PropertyValueFactory<>("profit"));

		tableView.getColumns().addAll(productIdColumn, branchesIdColumn, sourceColumn, importDateColumn,
				productionDateColumn, productSectionsColumn, expirationDateColumn, revenueColumn, costColumn,
				quantityColumn, profitColumn);

		getProductData();
		

		vbox = new VBox(30, titleLabel, buttonBox, tableView);

		vbox.setPadding(new Insets(40));
		vbox.setStyle("-fx-background-color: #f9f4f0;");
		vbox.setAlignment(Pos.CENTER);
		vbox.setPrefSize(1300, 660);

	}
	
	public void fillTable() {
		tableView.setItems(product);
	}

	public static void getProductData() {
		product = FXCollections.observableArrayList();
		try {
			Connection connection = DatabaseConnection.connectDB();
			String query = "SELECT BRANCHES_ID, PRODUCT_ID, SOURCE, IMPORT_DATE, PRODUCTION_DATE, PRODUCT_SECTIONS, EXPIRATION_DATE, REVENUE, COST, QUANTITY FROM PRODUCTS";
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query);

			while (resultSet.next()) {
				int b = resultSet.getInt(1);
				if (b == breanch)
					product.add(new Product(b, resultSet.getInt(2), resultSet.getString(3), resultSet.getDate(4),
							resultSet.getDate(5), resultSet.getString(6), resultSet.getDate(7), resultSet.getDouble(8),
							resultSet.getDouble(9), resultSet.getInt(10)));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public TableView<Product> getTableView() {
		return tableView;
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

	public VBox getVbox() {
		return vbox;
	}

	public Button getBack() {
		return Back;
	}
}
