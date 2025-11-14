package gui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class ViewControllers {
	@FXML
	private Circle sebo1;
	@FXML
	
	
	
	private Circle sebo2;
	@FXML
	
	
	
	private Circle sebo3;
	@FXML
	
	
	
	private Circle sebo4;
	@FXML
	
	
	
	private double x4;
	@FXML
	
	
	
	private double y4;
	@FXML
	
	
	private double x2;
	@FXML
	
	
	
	private double y2;
	@FXML
	
	
	
	private double x1;
	@FXML
	
	
	
	private double y1;
	@FXML
	
	
	
	private double x3;
	@FXML
	
	
	
	private double y3;
	
	

	public void IRDIREITA(ActionEvent e) {
		sebo1.setCenterX(x1 += 10);
		}
	
	
	public void IRESQUERDA(ActionEvent e) {
		sebo1.setCenterX(x1 -= 10);
		}
	
	
	public void IRCIMA(ActionEvent e) {
		sebo1.setCenterY(y1 -= 10);
		}
	
	
	public void IRBAIXO(ActionEvent e) {
		sebo1.setCenterY(y1 += 10);
		}
	
	
	
	public void IRDIREITARED(ActionEvent e) {
		sebo2.setCenterX(x2 += 10);
		}
	
	
	public void IRESQUERDARED(ActionEvent e) {
		sebo2.setCenterX(x2 -= 10);
		}
	
	
	public void IRCIMARED(ActionEvent e) {
		sebo2.setCenterY(y2 -= 10);
		}
	
	
	public void IRBAIXORED(ActionEvent e) {
		sebo2.setCenterY(y2 += 10);
		}
	
	
	
	public void IRDIREITABLACK(ActionEvent e) {
		sebo3.setCenterX(x3 += 10);
		}
	
	
	public void IRESQUERDABLACK(ActionEvent e) {
		sebo3.setCenterX(x3 -= 10);
		}
	
	
	public void IRCIMABLACK(ActionEvent e) {
		sebo3.setCenterY(y3 -= 10);
		}
	
	
	public void IRBAIXOBLACK(ActionEvent e) {
		sebo3.setCenterY(y3 += 10);
		}
	
	
	
	public void IRDIREITAROXO(ActionEvent e) {
		sebo4.setCenterX(x4 += 10);
		}
	
	
	public void IRESQUERDAROXO(ActionEvent e) {
		sebo4.setCenterX(x4 -= 10);
		}
	
	
	public void IRCIMAROXO(ActionEvent e) {
		sebo4.setCenterY(y4 -= 10);
		}
	
	
	public void IRBAIXOROXO(ActionEvent e) {
		sebo4.setCenterY(y4 += 10);
		}
	
	
	
	
	@FXML
	public void switchScene1(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View1.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}

	@FXML
	public void switchScene2(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View2.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}
	@FXML
	public void switchScene3(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View3.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}
	@FXML
	public void switchScene4(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View4.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}
}  
