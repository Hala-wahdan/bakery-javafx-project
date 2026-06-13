package application;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

public class whichTable {

	private Button productsButton, empButton;
	private AnchorPane root;

	public whichTable() {

		Image backgroundImage = new Image("choose.jpeg");
		ImageView backgroundView = new ImageView(backgroundImage);
		backgroundView.setPreserveRatio(true);
		backgroundView.setFitWidth(1530);
		backgroundView.setFitHeight(900);

		// كبسة البرودكت
		productsButton = new Button("products");
		productsButton.setStyle("-fx-background-color: #ece1d5;" + "-fx-font-weight: bold;"
				+ "-fx-background-radius: 30;" + "-fx-font-size: 42px;"

		);
		
		productsButton.setPrefSize(368, 225);

		// كبسة الموظف
		empButton = new Button("employee");
		empButton.setStyle("-fx-background-color: #ece1d5;" + "-fx-font-weight: bold;" + "-fx-background-radius: 30;"
				+ "-fx-font-size: 42px;"

		);

		empButton.setPrefSize(368, 225);

		root = new AnchorPane();

		root.getChildren().addAll(backgroundView, productsButton, empButton);
		backgroundView.toBack();
		// زر المنتجات
		AnchorPane.setTopAnchor(productsButton, 320.0); // نزلناه شوي
		AnchorPane.setLeftAnchor(productsButton, 400.0); // ثابت

		// زر الموظف
		AnchorPane.setTopAnchor(empButton, 320.0); // نفس المستوى
		AnchorPane.setLeftAnchor(empButton, 860.0);

	}

	public Button getProductsButton() {
		return productsButton;
	}

	public Button getEmpButton() {
		return empButton;
	}

	public AnchorPane getRoot() {
		return root;
	}
}

