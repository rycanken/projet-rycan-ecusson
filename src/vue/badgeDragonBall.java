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
		
		dagonBallWeapon = new ImageView();
		this.setdragonBallWeapon(DRAGONBALL_WEAPON.TRUNK_SWORD);
		this.getChildren().add(dagonBallWeapon);
		
		ecusson = new ImageView();
		this.setEcusson(SYMBOLE_ECUSSON.KAME);
		this.getChildren().add(ecusson);
		
		decorationDessous = new ImageView();
		this.setDecorationDessous(DECORATION_DESSOUS.NIMBUS);
		this.getChildren().add(decorationDessous);
		
		dragonBall = new ImageView();
		this.setDragonBall(COULEUR_DRAGONBALL.ORANGE);
		this.getChildren().add(dragonBall);
		
		motto = new Label();
		this.setMotto("Work hard, study well, and eat and sleep plenty");	
		motto.setStyle("-fx-font:10px Tahoma; -fx-font-weight:bold");
		motto.setLayoutX(35);
		motto.setLayoutY(60);
		this.getChildren().add(motto);
		
	}
	protected Label motto;
	public void setMotto(String message) {
		motto.setText(message);
		
	}
	protected ImageView dagonBallWeapon;
	public enum DRAGONBALL_WEAPON{POWER_POLL, TRUNK_SWORD}
	public void setdragonBallWeapon(DRAGONBALL_WEAPON weapon) {
		if(DRAGONBALL_WEAPON.POWER_POLL == weapon) {
			dagonBallWeapon.setImage(new Image("vue/badge/powerPoll.png"));
			dagonBallWeapon.setFitHeight(450);
			dagonBallWeapon.setFitWidth(450);
			dagonBallWeapon.setLayoutX(-70);
			
			ImageView poll2 = new ImageView();
			poll2.setImage(new Image("vue/badge/powerPollFlip.png"));
			poll2.setFitHeight(450);
			poll2.setFitWidth(450);
			poll2.setLayoutX(-70);
			this.getChildren().add(poll2);
		}else {
			dagonBallWeapon.setImage(new Image("vue/badge/trunkSword.png"));
			dagonBallWeapon.setFitHeight(300);
			dagonBallWeapon.setFitWidth(300);
			dagonBallWeapon.setLayoutX(30);
			dagonBallWeapon.setLayoutY(20);
		}
	}
	
	protected ImageView ecusson;
	public enum SYMBOLE_ECUSSON{GO, KAME}
	public void setEcusson(SYMBOLE_ECUSSON symbole) {
		if(SYMBOLE_ECUSSON.GO == symbole) {
			ecusson.setImage(new Image("vue/badge/armoirieDragonBall.png"));
			ecusson.setFitHeight(150);
			ecusson.setFitWidth(150);
			ecusson.setLayoutY(100);
			ecusson.setLayoutX(80);
		}else {
			ecusson.setImage(new Image("vue/badge/armoirieKame.png"));
			ecusson.setFitHeight(180);
			ecusson.setFitWidth(150);
			ecusson.setLayoutY(100);
			ecusson.setLayoutX(80);
		}
	}

	protected ImageView decorationDessous;
	public enum DECORATION_DESSOUS{NIMBUS, GOKU}
	public void setDecorationDessous(DECORATION_DESSOUS decoration) {
		if(DECORATION_DESSOUS.NIMBUS == decoration) {
			decorationDessous.setImage(new Image("vue/badge/flyingNimbus.png"));
		}else
			decorationDessous.setImage(new Image("vue/badge/goku.png"));
		decorationDessous.setFitHeight(130);
		decorationDessous.setFitWidth(130);
		decorationDessous.setLayoutY(220);
		decorationDessous.setLayoutX(100);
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
	protected ImageView dragonBall;
	public enum COULEUR_DRAGONBALL{ORANGE, BLEU}
	public void setDragonBall(COULEUR_DRAGONBALL couleur) {
		if(COULEUR_DRAGONBALL.ORANGE == couleur) {
			dragonBall.setImage(new Image("vue/badge/4-stars.png"));
		}else {
			dragonBall.setImage(new Image("vue/badge/4-stars-blue.png"));
		}
		dragonBall.setFitHeight(70);
		dragonBall.setFitWidth(85);
		dragonBall.setLayoutX(115);
		dragonBall.setLayoutY(35);
	}
	
	public badgeDragonBall ronde() {
		this.setArmoirie(FORME_ARMOIRIE.RONDE);
		return this;
	}
	public badgeDragonBall medieval() {
		this.setArmoirie(FORME_ARMOIRIE.ECUSSON);
		return this;
	}
	public badgeDragonBall deCouleur(COULEUR couleur) {
		this.setCouleur(couleur);
		return this;
	}
	public badgeDragonBall dragonBallOrange() {
		this.setDragonBall(COULEUR_DRAGONBALL.ORANGE);
		return this;
	}
	public badgeDragonBall dragonBallBleu() {
		this.setDragonBall(COULEUR_DRAGONBALL.BLEU);
		return this;
	}
	public badgeDragonBall decorationNimbus() {
		this.setDecorationDessous(DECORATION_DESSOUS.NIMBUS);
		return this;
	}
	public badgeDragonBall decorationGoku() {
		this.setDecorationDessous(DECORATION_DESSOUS.GOKU);
		return this;
	}
	public badgeDragonBall ecussonGo() {
		this.setEcusson(SYMBOLE_ECUSSON.GO);
		return this;
	}
	public badgeDragonBall ecussonKame() {
		this.setEcusson(SYMBOLE_ECUSSON.KAME);
		return this;
	}
	public badgeDragonBall weaponPoll() {
		this.setdragonBallWeapon(DRAGONBALL_WEAPON.POWER_POLL);
		return this;
	}
	public badgeDragonBall weaponSword() {
		this.setdragonBallWeapon(DRAGONBALL_WEAPON.TRUNK_SWORD);
		return this;
	}
	public badgeDragonBall proclamant(String message) {
		this.setMotto(message);
		return this;
	}
}
