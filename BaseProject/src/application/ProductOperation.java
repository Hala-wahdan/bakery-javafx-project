package application;

import javafx.scene.control.*;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

public class ProductOperation {

    private HBox titleBox;
    private GridPane leftColumn, rightColumn;
    private TextField productSectionsField, expirationDateField, revenueField, costField, quantityField, productIdField, sourceField, importDateField, productionDateField;
    private Label productIdLabel, sourceLabel, importDateLabel, productionDateLabel, productSectionsLabel, expirationDateLabel, revenueLabel, costLabel, quantityLabel, title;
    private Button addButton, clearButton, deleteButton, updateButton, BackButton;
    private VBox root;

    ProductOperation() {
        title = new Label("Update Product");
        title.setFont(Font.font("Arial", 48));
        title.setStyle("-fx-background-color: #f4d6b5; -fx-background-radius: 20;");
        title.setPadding(new Insets(30, 60, 30, 60));

        titleBox = new HBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(30, 0, 50, 0));

        leftColumn = new GridPane();
        leftColumn.setVgap(40);
        leftColumn.setHgap(20);

        productIdLabel = new Label("Product ID (existing):");
        productIdLabel.setFont(Font.font("Arial", 24));
        productIdField = new TextField();
        productIdField.setStyle("-fx-background-radius: 20;");

        sourceLabel = new Label("Source:");
        sourceLabel.setFont(Font.font("Arial", 24));
        sourceField = new TextField();
        sourceField.setStyle("-fx-background-radius: 20;");

        importDateLabel = new Label("Import Date:");
        importDateLabel.setFont(Font.font("Arial", 24));
        importDateField = new TextField();
        importDateField.setStyle("-fx-background-radius: 20;");
        
        productionDateLabel = new Label("Production Date:");
        productionDateLabel.setFont(Font.font("Arial", 24));
        productionDateField = new TextField();
        productionDateField.setStyle("-fx-background-radius: 20;");

        productSectionsLabel = new Label("Product Sections:");
        productSectionsLabel.setFont(Font.font("Arial", 24));
        productSectionsField = new TextField();
        productSectionsField.setStyle("-fx-background-radius: 20;");
        
        rightColumn = new GridPane();
        rightColumn.setVgap(40);
        rightColumn.setHgap(20);

        expirationDateLabel = new Label("Expiration Date:");
        expirationDateLabel.setFont(Font.font("Arial", 24));
        expirationDateField = new TextField();
        expirationDateField.setStyle("-fx-background-radius: 20;");

        revenueLabel = new Label("Revenue:");
        revenueLabel.setFont(Font.font("Arial", 24));
        revenueField = new TextField();
        revenueField.setStyle("-fx-background-radius: 20;");

        costLabel = new Label("Cost:");
        costLabel.setFont(Font.font("Arial", 24));
        costField = new TextField();
        costField.setStyle("-fx-background-radius: 20;");

        quantityLabel = new Label("Quantity:");
        quantityLabel.setFont(Font.font("Arial", 24));
        quantityField = new TextField();
        quantityField.setStyle("-fx-background-radius: 20;");

        addButton = new Button("Add Product");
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

        deleteButton = new Button("Delete Product");
        deleteButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
        deleteButton.setPrefWidth(240);
        deleteButton.setPrefHeight(40);
        deleteButton.setStyle(deleteButton.getStyle() + " -fx-background-radius: 20;");
        
        BackButton = new Button("Back");
        BackButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
        BackButton.setPrefWidth(240);
        BackButton.setPrefHeight(40);
        BackButton.setStyle(BackButton.getStyle() + " -fx-background-radius: 20;");

        updateButton = new Button("Update Product");
        updateButton.setStyle("-fx-background-color: #5c2e17; -fx-text-fill: white; -fx-font-weight: bold;");
        updateButton.setPrefWidth(240);
        updateButton.setPrefHeight(40);
        updateButton.setStyle(updateButton.getStyle() + " -fx-background-radius: 20;");
        
        leftColumn.add(productIdLabel, 0, 0);
        leftColumn.add(productIdField, 1, 0);
        leftColumn.add(sourceLabel, 0, 1);
        leftColumn.add(sourceField, 1, 1);
        leftColumn.add(importDateLabel, 0, 2);
        leftColumn.add(importDateField, 1, 2);
        leftColumn.add(productionDateLabel, 0, 3);
        leftColumn.add(productionDateField, 1, 3);
        leftColumn.add(productSectionsLabel, 0, 4);
        leftColumn.add(productSectionsField, 1, 4);
        leftColumn.add(BackButton, 0, 5);


        rightColumn.add(expirationDateLabel, 0, 0);
        rightColumn.add(expirationDateField, 1, 0);
        rightColumn.add(revenueLabel, 0, 1);
        rightColumn.add(revenueField, 1, 1);
        rightColumn.add(costLabel, 0, 2);
        rightColumn.add(costField, 1, 2);
        rightColumn.add(quantityLabel, 0, 3);
        rightColumn.add(quantityField, 1, 3);
        rightColumn.add(clearButton, 0, 5);

        HBox formRow = new HBox(100, leftColumn, rightColumn);
        formRow.setAlignment(Pos.CENTER);

        root = new VBox(titleBox, formRow);
        root.setPadding(new Insets(60));
        root.setStyle("-fx-background-color: #f2ebe4;");
        root.setSpacing(40);
    }

    public void addInterFace() {
        title.setText("Add Product");
        productIdField.setEditable(false);
        productIdField.setText(String.valueOf(Product.getAutoIncrement()));
        
        if (leftColumn.getChildren().contains(deleteButton)) {
            leftColumn.getChildren().remove(deleteButton);
        }
        if (leftColumn.getChildren().contains(updateButton)) {
            leftColumn.getChildren().remove(updateButton);
        }
        if (!leftColumn.getChildren().contains(addButton)) {
            leftColumn.add(addButton, 1, 5);
        }
    }

    public void deleteInterFace() {
        clearButtonWork();
        productIdField.setText("");
        productIdField.setEditable(true);
        productIdField.setOnAction(e -> productIdFieldWork());
        title.setText("Delete Product");

        if (leftColumn.getChildren().contains(addButton)) {
            leftColumn.getChildren().remove(addButton);
        }
        if (leftColumn.getChildren().contains(updateButton)) {
            leftColumn.getChildren().remove(updateButton);
        }

        if (!leftColumn.getChildren().contains(deleteButton)) {
            leftColumn.add(deleteButton, 1, 5);
        }
    }

    public void updateInterFace() {
        title.setText("Update Product");
        productIdField.setEditable(true);
        productIdField.setText("");
        productIdField.setOnAction(e -> productIdFieldWork());

        if (leftColumn.getChildren().contains(addButton)) {
            leftColumn.getChildren().remove(addButton);
        }
        if (leftColumn.getChildren().contains(deleteButton)) {
            leftColumn.getChildren().remove(deleteButton);
        }
        if (!leftColumn.getChildren().contains(updateButton)) {
            leftColumn.add(updateButton, 1, 5);
        }   
    }
    
	public void productIdFieldWork() {

		Product p = null;
		for (int i = 0; i < ProductView.product.size(); i++) {
			if (ProductView.product.get(i).getProductId() == Integer.parseInt(productIdField.getText()))
				p = ProductView.product.get(i);
		}
		if (p != null) {
			productIdField.setText(String.valueOf(p.getProductId()));
	        sourceField.setText(p.getSource());
	        importDateField.setText(String.valueOf(p.getImportDate()));
	        productionDateField.setText(String.valueOf(p.getProductionDate()));
	        productSectionsField.setText(String.valueOf(p.getProductSections()));
	        expirationDateField.setText(String.valueOf(p.getExpirationDate()));
	        revenueField.setText(String.valueOf(p.getRevenue()));
	        costField.setText(String.valueOf(p.getCost()));
	        quantityField.setText(String.valueOf(p.getQuantity()));
		}
	}

    public void clearButtonWork() {
        productIdField.setText("");
        sourceField.setText("");
        importDateField.setText("");
        productionDateField.setText("");
        productSectionsField.setText("");
        expirationDateField.setText("");
        revenueField.setText("");
        costField.setText("");
        quantityField.setText("");
    }
    
	public void AddProductButtonWork() {
		int branchesId = ProductView.breanch;
		int productId = Integer.parseInt(productIdField.getText());

		ProductView.product.add(new Product(branchesId, productId, sourceField.getText(), Date.valueOf(importDateField.getText()),
						Date.valueOf(productionDateField.getText()), productSectionsField.getText(),
						Date.valueOf(expirationDateField.getText()), Double.parseDouble(revenueField.getText()),
						Double.parseDouble(costField.getText()), Integer.parseInt(quantityField.getText())));

		DatabaseConnection.insertProduct(productId, branchesId, sourceField.getText(),
				LocalDate.parse(importDateField.getText()), LocalDate.parse(productionDateField.getText()),
				productSectionsField.getText(), LocalDate.parse(expirationDateField.getText()),
				new BigDecimal(revenueField.getText()), new BigDecimal(costField.getText()),
				Integer.parseInt(quantityField.getText()));

        clearButtonWork();
    }
	
	public void DeleteProductButtonWork() {
		Product productToDelete = null;

		for (int i = 0; i < ProductView.product.size(); i++) {
			if (ProductView.product.get(i).getProductId() == Integer.parseInt(productIdField.getText())) {
				productToDelete = ProductView.product.get(i);
			}
		}

		if (productToDelete != null) {
			int productId = productToDelete.getProductId();

			DatabaseConnection.deleteProductRow(productId);
			ProductView.product.remove(productToDelete);

			clearButtonWork();
		}
	}
	
	public void UpdateProductButtonWork() {
		Product productToUpdate = null;

		for (int i = 0; i < ProductView.product.size(); i++) {
			if (ProductView.product.get(i).getProductId() == Integer.parseInt(productIdField.getText())) {
				productToUpdate = ProductView.product.get(i);
			}
		}

		if (productToUpdate != null) {
			int branchesId = ProductView.breanch;
			int productId = productToUpdate.getProductId();

			Product updatedProduct = new Product(branchesId, productId, sourceField.getText(),
					Date.valueOf(importDateField.getText()), Date.valueOf(productionDateField.getText()),
					productSectionsField.getText(), Date.valueOf(expirationDateField.getText()),
					Double.parseDouble(revenueField.getText()), Double.parseDouble(costField.getText()),
					Integer.parseInt(quantityField.getText()));

			ProductView.product.replaceAll(product -> product.getProductId() == productId ? updatedProduct : product);

			DatabaseConnection.updateProductRow(productId, branchesId, sourceField.getText(),
					LocalDate.parse(importDateField.getText()), LocalDate.parse(productionDateField.getText()),
					productSectionsField.getText(), LocalDate.parse(expirationDateField.getText()),
					new BigDecimal(revenueField.getText()), new BigDecimal(costField.getText()),
					Integer.parseInt(quantityField.getText()));

			clearButtonWork();
		}
	}


    public Button getAddButton() {
        return addButton;
    }

    public Button getDeleteButton() {
		return deleteButton;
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
