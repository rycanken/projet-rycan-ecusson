package vue;
import java.util.Hashtable;

import com.sun.media.jfxmedia.logging.Logger;

import architecture.Vue;
import controleur.ControleurTableauHonneur;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;

public class VueTableauHonneur extends Vue {

	protected ControleurTableauHonneur controleur;
	protected static VueTableauHonneur instance = null; 
	public static VueTableauHonneur getInstance() {if(null==instance)instance = new VueTableauHonneur();return VueTableauHonneur.instance;}; 
	
	private VueTableauHonneur() 
	{
		super("honneur.fxml", VueTableauHonneur.class, 1294,743);
		super.controleur = this.controleur = new ControleurTableauHonneur();
		Logger.logMsg(Logger.INFO, "new VueTableauHonneur()");
	}
		
	public void activerControles()
	{
		super.activerControles();
		
		
		AnchorPane badgeDragonBall = new AnchorPane();
		badgeDragonBall.setPrefHeight(200);
		badgeDragonBall.setPrefWidth(166);
		badgeDragonBall.setStyle("-fx-background-color:orange");
		
		ImageView armoirie = new ImageView();
		armoirie.setImage(new Image("vue/badge/armoirie.png"));
		badgeDragonBall.getChildren().add(armoirie);
		
		ImageView poll = new ImageView();
		poll.setImage(new Image("vue/badge/powerPoll.png"));
		poll.setFitHeight(450);
		poll.setFitWidth(450);
		poll.setLayoutX(-70);
		//poll.setLayoutY(20);
		badgeDragonBall.getChildren().add(poll);
		
		ImageView poll2 = new ImageView();
		poll2.setImage(new Image("vue/badge/powerPollFlip.png"));
		poll2.setFitHeight(450);
		poll2.setFitWidth(450);
		poll2.setLayoutX(-70);
		//poll2.setLayoutY(20);
		badgeDragonBall.getChildren().add(poll2);
		
		ImageView ecusson = new ImageView();
		ecusson.setImage(new Image("vue/badge/armoirieDragonBall.png"));
		ecusson.setFitHeight(150);
		ecusson.setFitWidth(150);
		ecusson.setLayoutY(100);
		ecusson.setLayoutX(80);
		badgeDragonBall.getChildren().add(ecusson);
		
		ImageView nimbus = new ImageView();
		nimbus.setImage(new Image("vue/badge/flyingNimbus.png"));
		nimbus.setFitHeight(130);
		nimbus.setFitWidth(130);
		nimbus.setLayoutY(220);
		nimbus.setLayoutX(100);
		badgeDragonBall.getChildren().add(nimbus);		
		
		ImageView dragonBall = new ImageView();
		dragonBall.setImage(new Image("vue/badge/4-stars.png"));
		dragonBall.setFitHeight(70);
		dragonBall.setFitWidth(85);
		dragonBall.setLayoutX(115);
		dragonBall.setLayoutY(35);
		badgeDragonBall.getChildren().add(dragonBall);
		
		Label motto = new Label();
		motto.setText("Work hard, study well, and eat and sleep plenty");
		motto.setStyle("-fx-font:10px Tahoma; -fx-font-weight:bold");
		motto.setLayoutX(35);
		motto.setLayoutY(60);
		badgeDragonBall.getChildren().add(motto);
		
		AnchorPane espaceTravail = (AnchorPane)lookup("#espace-travail");
		espaceTravail.getChildren().add(badgeDragonBall);
	}	
}






