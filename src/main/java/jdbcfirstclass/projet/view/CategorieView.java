package jdbcfirstclass.projet.view;

import jdbcfirstclass.projet.controller.CategorieController;
import jdbcfirstclass.projet.model.Categorie;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CategorieView {

    private CategorieController controller = new CategorieController();

    public void afficher(Stage stage) {

        Label titre = new Label("Gestion des categories");

        // Champ de saisie

        TextField nom = new TextField();
        nom.setPromptText("Nom de la categorie");
        nom.setMaxWidth(300);

        // Boutons

        Button ajouter = new Button("Ajouter");
        Button afficher = new Button("Afficher");
        Button modifier = new Button("Modifier");
        Button supprimer = new Button("Supprimer");
        Button retour = new Button("Retour aux produits");

        Label message = new Label();

        // Tableau

        TableView<Categorie> table = new TableView<>();

        TableColumn<Categorie, Integer> colId =
                new TableColumn<>("ID");

        colId.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        TableColumn<Categorie, String> colNom =
                new TableColumn<>("Nom");

        colNom.setCellValueFactory(
                new PropertyValueFactory<>("nom")
        );

        table.getColumns().addAll(colId, colNom);

        table.setPrefHeight(250);

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        // CREATE : Ajouter

        ajouter.setOnAction(e -> {

            try {

                Categorie c = new Categorie(
                        0,
                        nom.getText()
                );

                controller.ajouter(c);

                table.getItems().setAll(controller.afficher());

                message.setText("Categorie ajoutee avec succes");

                nom.clear();

            } catch (Exception ex) {

                message.setText("Erreur : " + ex.getMessage());
            }
        });

        // READ : Afficher

        afficher.setOnAction(e -> {

            try {

                table.getItems().setAll(controller.afficher());

                message.setText("Categories affichees");

            } catch (Exception ex) {

                message.setText("Erreur : " + ex.getMessage());
            }
        });

        // Selectionner une categorie

        table.setOnMouseClicked(e -> {

            Categorie c = table.getSelectionModel()
                    .getSelectedItem();

            if (c != null) {

                nom.setText(c.getNom());
            }
        });

        // UPDATE : Modifier

        modifier.setOnAction(e -> {

            try {

                Categorie selection = table.getSelectionModel()
                        .getSelectedItem();

                if (selection == null) {

                    message.setText("Selectionnez une categorie");
                    return;
                }

                Categorie c = new Categorie(
                        selection.getId(),
                        nom.getText()
                );

                controller.modifier(c);

                table.getItems().setAll(controller.afficher());

                message.setText("Categorie modifiee avec succes");

                nom.clear();

            } catch (Exception ex) {

                message.setText("Erreur : " + ex.getMessage());
            }
        });

        // DELETE : Supprimer

        supprimer.setOnAction(e -> {

            try {

                Categorie selection = table.getSelectionModel()
                        .getSelectedItem();

                if (selection == null) {

                    message.setText("Selectionnez une categorie");
                    return;
                }

                controller.supprimer(selection.getId());

                table.getItems().setAll(controller.afficher());

                message.setText("Categorie supprimee avec succes");

                nom.clear();

            } catch (Exception ex) {

                message.setText("Erreur : " + ex.getMessage());
            }
        });

        // Retour aux produits

        retour.setOnAction(e -> {

            new StockView().afficher(stage);
        });

        // Organisation des boutons

        HBox boutons = new HBox(10);

        boutons.setAlignment(Pos.CENTER);

        boutons.getChildren().addAll(
                ajouter,
                afficher,
                modifier,
                supprimer
        );

        // Organisation de l'interface

        VBox root = new VBox(10);

        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(
                titre,
                nom,
                boutons,
                table,
                message,
                retour
        );

        Scene scene = new Scene(root, 900, 600);

        stage.setTitle("Gestion des categories");
        stage.setScene(scene);
        stage.show();
    }
}