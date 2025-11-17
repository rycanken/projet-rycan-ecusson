package vue;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

public class badgeDragonBall extends AnchorPane {
	public badgeDragonBall() {
		this.setPrefHeight(200);
		this.setPrefWidth(166);
		this.setCouleur(COULEUR.ORANGE);
		
		armoirie = new ImageView();
		this.setArmoirie(FORME_ARMOIRIE.ECUSSON);
		this.getChildren().add(armoirie);
		
		this.setPoll();
		this.setEcusson();
		this.setNimbus();
		this.setDragonBall();
		this.setMotto("Work hard, study well, and eat and sleep plenty");			
		
	}
	
	public void setPoll() {
		ImageView poll = new ImageView();
		poll.setImage(new Image("vue/badge/powerPoll.png"));
		poll.setFitHeight(450);
		poll.setFitWidth(450);
		poll.setLayoutX(-70);
		//poll.setLayoutY(20);
		this.getChildren().add(poll);
		
		ImageView poll2 = new ImageView();
		poll2.setImage(new Image("vue/badge/powerPollFlip.png"));
		poll2.setFitHeight(450);
		poll2.setFitWidth(450);
		poll2.setLayoutX(-70);
		//poll2.setLayoutY(20);
		this.getChildren().add(poll2);
	}
	public void setEcusson() {
		ImageView ecusson = new ImageView();
		ecusson.setImage(new Image("vue/badge/armoirieDragonBall.png"));
		ecusson.setFitHeight(150);
		ecusson.setFitWidth(150);
		ecusson.setLayoutY(100);
		ecusson.setLayoutX(80);
		this.getChildren().add(ecusson);
	}
	public void setNimbus() {
		ImageView nimbus = new ImageView();
		nimbus.setImage(new Image("vue/badge/flyingNimbus.png"));
		nimbus.setFitHeight(130);
		nimbus.setFitWidth(130);
		nimbus.setLayoutY(220);
		nimbus.setLayoutX(100);
		this.getChildren().add(nimbus);	
	}
	public void setDragonBall() {
		ImageView dragonBall = new ImageView();
		dragonBall.setImage(new Image("vue/badge/4-stars.png"));
		dragonBall.setFitHeight(70);
		dragonBall.setFitWidth(85);
		dragonBall.setLayoutX(115);
		dragonBall.setLayoutY(35);
		this.getChildren().add(dragonBall);
	}
	public void setMotto(String message) {
		Label motto = new Label();
		motto.setText("Work hard, study well, and eat and sleep plenty");
		motto.setStyle("-fx-font:10px Tahoma; -fx-font-weight:bold");
		motto.setLayoutX(35);
		motto.setLayoutY(60);
		this.getChildren().add(motto);
	}
	public enum COULEUR{ORANGE, BLEU, VERT, JAUNE}
		public void setCouleur(COULEUR couleur) {
			if(COULEUR.ORANGE == couleur) {
				this.setStyle("-fx-background-color:orange");
			}else if(COULEUR.BLEU == couleur) {
				this.setStyle("-fx-background-color:blue");
			}else if(COULEUR.VERT == couleur) {
				this.setStyle("-fx-background-color:green");
			}else if(COULEUR.JAUNE == couleur) {
				this.setStyle("-fx-background-color:yellow");
			}
		}
	protected ImageView armoirie;
	public enum FORME_ARMOIRIE{RONDE, ECUSSON}
	public void setArmoirie(FORME_ARMOIRIE forme) {
		if(FORME_ARMOIRIE.RONDE == forme) {
			armoirie.setImage(new Image("vue/badge/armoirie-ronde.png"));
		}else {
			armoirie.setImage(new Image("vue/badge/armoirie.png"));	
		}
	}
	public badgeDragonBall proclamant(String message) {
		this.setMotto(message);
		return this;
	}
}
