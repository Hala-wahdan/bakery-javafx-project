package application;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

public class Main extends Application {
	
	BranchView branch = new BranchView();
	EmployeeView employee ;
	ProductView product ;
	whichTable choose = new whichTable();
	EmplyeeOpration emplyeeOpration = new EmplyeeOpration();
	BranchOpration branchOpration = new BranchOpration();
	ProductOperation productOperation = new ProductOperation();
	statical statical = new statical();
	
	@Override
	public void start(Stage primaryStage) {
		try {
			
			Image backgroundImage = new Image("BacePro.jpeg");
			ImageView backgroundView = new ImageView(backgroundImage);
			backgroundView.setPreserveRatio(true);
			backgroundView.setFitWidth(1530);
			backgroundView.setFitHeight(900);

			Button branchesButton = new Button("Branches");
			branchesButton.setStyle("-fx-background-color: #D9B18E;" + 
					"-fx-text-fill: #4C2A0C;" +
					"-fx-font-weight: bold;" + "-fx-background-radius: 30;" + "-fx-font-size: 20px;" // +
			);

			branchesButton.setPrefWidth(380); 
			branchesButton.setPrefHeight(80);

			branchesButton.setTranslateX(270); 
			branchesButton.setTranslateY(37.5); 

			
			StackPane root = new StackPane();
			root.getChildren().addAll(backgroundView, branchesButton);
			
			branchesButton.setOnAction(e -> {
				branch.FillTable();
				root.getChildren().clear();
				root.getChildren().addAll(branch.getVbox());
			});
			
			statical.getBack().setOnAction(e ->{
				root.getChildren().clear();
				root.getChildren().addAll(branch.getVbox());
			});
			
			branch.getAddButton().setOnAction(e-> {
				branchOpration.addInterFace();
				root.getChildren().clear();
				root.getChildren().addAll(branchOpration.getRoot());
			});
			
			branchOpration.getAddButton().setOnAction(e ->{
				branch.FillTable();
				branchOpration.AddBranchButtonWork();
				root.getChildren().clear();
				root.getChildren().addAll(branch.getVbox());
			});
			
			branch.getDeleteButton().setOnAction(e-> {
				branch.FillTable();
				branchOpration.deleteInterFace();
				root.getChildren().clear();
				root.getChildren().addAll(branchOpration.getRoot());
			});
			
			branchOpration.getDeleteButton().setOnAction(e ->{
				branch.FillTable();
				branchOpration.DeleteBranchButtonWork();
				root.getChildren().clear();
				root.getChildren().addAll(branch.getVbox());
			});
			
			branch.getUpdateButton().setOnAction(e-> {
				branchOpration.updateInterFace();
				root.getChildren().clear();
				root.getChildren().addAll(branchOpration.getRoot());
			});
			
			branch.getStaticalButton().setOnAction(e -> {
				root.getChildren().clear();
				root.getChildren().addAll(statical.getVbox());
			});
			
			branchOpration.getUpdateButton().setOnAction(e ->{
				branch.FillTable();
				branchOpration.UpdateBranchButtonWork();
				root.getChildren().clear();
				root.getChildren().addAll(branch.getVbox());
			});
			
			branchOpration.getBackButton().setOnAction(e ->{
				root.getChildren().clear();
				root.getChildren().addAll(branch.getVbox());
			});
			
			branch.getTableView().setOnMouseClicked(e -> {
				
				root.getChildren().clear();
				root.getChildren().addAll(choose.getRoot());
				
				choose.getEmpButton().setOnAction( ee->{
					employee = new EmployeeView(branch.getTableView().getSelectionModel().getSelectedItem().getBranchId());
					if (employee != null) {
						employee.fillTable();
						root.getChildren().clear();
						root.getChildren().addAll(employee.getVbox());
					}
					
					employee.getBack().setOnAction(eee ->{
						branch.FillTable();
						root.getChildren().clear();
						root.getChildren().addAll(branch.getVbox());
					});
					
					employee.getAddButton().setOnAction(eee ->{
						emplyeeOpration.addInterFace();
						root.getChildren().clear();
						root.getChildren().add(emplyeeOpration.getRoot());
						emplyeeOpration.getAddButton().setOnAction(eeee->{
							emplyeeOpration.AddButtonWork();
							employee.fillTable();
							root.getChildren().clear();
							root.getChildren().addAll(employee.getVbox());
						});
					});
					
					employee.getDeleteButton().setOnAction(eee ->{
						emplyeeOpration.deleteInterFace();
						root.getChildren().clear();
						root.getChildren().add(emplyeeOpration.getRoot());
						
						emplyeeOpration.getDeleteButton().setOnAction(eeee->{
							emplyeeOpration.deleatButtonWork();
							employee.fillTable();
							root.getChildren().clear();
							root.getChildren().addAll(employee.getVbox());
						});
					});
					
					employee.getUpdateButton().setOnAction(eee ->{
						emplyeeOpration.updateInterFace();
						root.getChildren().clear();
						root.getChildren().add(emplyeeOpration.getRoot());
						
						emplyeeOpration.getUpdateButton().setOnAction(eeee->{
							emplyeeOpration.UpdateButtonWork();
							employee.fillTable();
							root.getChildren().clear();
							root.getChildren().addAll(employee.getVbox());
						});
					});	
					employee.getSearchText().setOnAction(eee ->{
						if(employee.getSearchComboBox().getValue().equals("Name"))
							employee.searchByName(employee.getSearchText().getText());
						else if(employee.getSearchComboBox().getValue().equals("ID"))
							employee.searchById(Integer.parseInt(employee.getSearchText().getText()));
						else if(employee.getSearchComboBox().getValue().equals("Type"))
							employee.searchByJobType(employee.getSearchText().getText());
						else if(employee.getSearchComboBox().getValue().equals("Overtime")) {
							employee.searchByOvertime();
						}else if(employee.getSearchComboBox().getValue().equals("Morning OR Evening")) {
							employee.searchByShift(employee.getSearchText().getText());
						}
					});
					
					emplyeeOpration.getBackButton().setOnAction(eee ->{
						employee.fillTable();
						root.getChildren().addAll(employee.getVbox());
					});
				});
				
				choose.getProductsButton().setOnAction( ee->{
					product = new ProductView(branch.getTableView().getSelectionModel().getSelectedItem().getBranchId());
					if (product != null) {
						product.fillTable();
						root.getChildren().clear();
						root.getChildren().addAll(product.getVbox());
					}
					product.getBack().setOnAction(eee ->{
						branch.FillTable();
						root.getChildren().clear();
						root.getChildren().addAll(branch.getVbox());
					});
					product.getAddButton().setOnAction(eee ->{
						productOperation.addInterFace();
						root.getChildren().clear();
						root.getChildren().add(productOperation.getRoot());
						productOperation.getAddButton().setOnAction(eeee->{
							productOperation.AddProductButtonWork();
							product.fillTable();
							root.getChildren().clear();
							root.getChildren().addAll(product.getVbox());
						});
					});
					
					product.getDeleteButton().setOnAction(eee ->{
						productOperation.deleteInterFace();
						root.getChildren().clear();
						root.getChildren().add(productOperation.getRoot());
						
						productOperation.getDeleteButton().setOnAction(eeee->{
							productOperation.DeleteProductButtonWork();
							product.fillTable();
							root.getChildren().clear();
							root.getChildren().addAll(product.getVbox());
						});
					});
					
					product.getUpdateButton().setOnAction(eee ->{
						productOperation.updateInterFace();
						root.getChildren().clear();
						root.getChildren().add(productOperation.getRoot());
						
						productOperation.getUpdateButton().setOnAction(eeee->{
							productOperation.UpdateProductButtonWork();
							product.fillTable();
							root.getChildren().clear();
							root.getChildren().addAll(product.getVbox());
						});
					});
					
					productOperation.getBackButton().setOnAction(eee ->{
						product.fillTable();
						root.getChildren().addAll(product.getVbox());
					});
				});
			});
			
			statical.getComboBox().setOnAction(eee -> {
				if(statical.getComboBox().getValue().equals("sorted by name")) {
					statical.sortbyName();
				}else if(statical.getComboBox().getValue().equals("sorted by salary")) {
					statical.sortBySalary();
				}else if(statical.getComboBox().getValue().equals("sorted by year of employment")) {
					String array [] = statical.getTextField().getText().split(",");
					statical.sortByEmploymentYear();
				}else if(statical.getComboBox().getValue().equals("sorted by ID")) {
					statical.sortById();
				}else if(statical.getComboBox().getValue().equals("Isolate employees by job type")) {
					statical.searchByJobType(statical.getTextField().getText());
				}else if(statical.getComboBox().getValue().equals("Isolate employees who have overtime hours")) {
					statical.searchByOvertime();
				} else if(statical.getComboBox().getValue().equals("Isolate products by source")) {
				    statical.searchProductsBySource(statical.getTextField().getText().trim());

				} else if(statical.getComboBox().getValue().equals("sort By Import Date")) {
				    statical.sortByImportDate();
				    
				} else if(statical.getComboBox().getValue().equals("sort Products By Production Date")) {
				    statical.sortProductsByProductionDate();
				    
				}else if(statical.getComboBox().getValue().equals("sort Products By Expiry Date")) {
				    statical.sortProductsByExpiryDate();
				    
				}else if(statical.getComboBox().getValue().equals("search Products By Remaining Quantity")) {
					int n = Integer.parseInt(statical.getTextField().getText());
				    statical.searchProductsByRemainingQuantity(n);
				    
				}else if(statical.getComboBox().getValue().equals("search Product Info")) {
				    statical.searchProductInfo(statical.getTextField().getText());
				}
				else if(statical.getComboBox().getValue().equals("sort Products By Price")) {
				    statical.sortProductsByPrice();
				    
				}else if(statical.getComboBox().getValue().equals("search Product By Type")) {
				    statical.searchProductByType(statical.getTextField().getText());
				}
				
				
			});

			Scene scene = new Scene(root, 800, 600);
		    primaryStage.setScene(scene);
			primaryStage.setMaximized(true);
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}
