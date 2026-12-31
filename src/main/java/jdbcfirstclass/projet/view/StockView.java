package jdbcfirstclass.projet.view;

import jdbcfirstclass.projet.controller.ProduitController;
import jdbcfirstclass.projet.model.Produit;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StockView {

    private ProduitController controller = new ProduitController();

    public void afficher(Stage stage) {

        Label titre = new Label("Gestion de stock - Produits");

        // Champs de saisie

        TextField nom = new TextField();
        nom.setPromptText("Nom du produit");
        nom.setMaxWidth(300);

        TextField prix = new TextField();
        prix.setPromptText("Prix");
        prix.setMaxWidth(300);

        TextField quantite = new TextField();
        quantite.setPromptText("Quantite");
        quantite.setMaxWidth(300);

        TextField categorie = new TextField();
        categorie.setPromptText("ID Categorie");
        categorie.setMaxWidth(300);

        // Boutons

        Button ajouter = new Button("Ajouter");
        Button afficher = new Button("Afficher");
        Button modifier = new Button("Modifier");
        Button supprimer = new Button("Supprimer");

        Button categories = new Button("Gerer les categories");
        Button deconnexion = new Button("Deconnexion");

        Label message = new Label();

        // Tableau

        TableView<Produit> table = new TableView<>();

        TableColumn<Produit, Integer> colId =
                new TableColumn<>("ID");

        colId.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        TableColumn<Produit, String> colNom =
                new TableColumn<>("Nom");

        colNom.setCellValueFactory(
                new PropertyValueFactory<>("nom")
        );

        TableColumn<Produit, Double> colPrix =
                new TableColumn<>("Prix");

        colPrix.setCellValueFactory(
                new PropertyValueFactory<>("prix")
        );

        TableColumn<Produit, Integer> colQuantite =
                new TableColumn<>("Quantite");

        colQuantite.setCellValueFactory(
                new PropertyValueFactory<>("quantite")
        );

        TableColumn<Produit, String> colCategorie =
                new TableColumn<>("Categorie");

        colCategorie.setCellValueFactory(
                new PropertyValueFactory<>("categorieNom")
        );

        table.getColumns().addAll(
                colId,
                colNom,
                colPrix,
                colQuantite,
                colCategorie
        );

        table.setPrefHeight(250);

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        // CREATE : Ajouter

        ajouter.setOnAction(e -> {

            try {

                Produit p = new Produit(
                        0,
                        nom.getText(),
                        Double.parseDouble(prix.getText()),
                        Integer.parseInt(quantite.getText()),
                        Integer.parseInt(categorie.getText())
                );

                controller.ajouter(p);

                table.getItems().setAll(controller.afficher());

                message.setText("Produit ajoute avec succes");

                nom.clear();
                prix.clear();
                quantite.clear();
                categorie.clear();

            } catch (Exception ex) {

                message.setText("Erreur : " + ex.getMessage());
            }
        });

        // READ : Afficher

        afficher.setOnAction(e -> {

            try {

                table.getItems().setAll(controller.afficher());

                message.setText("Produits affiches");

            } catch (Exception ex) {

                message.setText("Erreur : " + ex.getMessage());
            }
        });

        // Selectionner un produit

        table.setOnMouseClicked(e -> {

            Produit p = table.getSelectionModel()
                    .getSelectedItem();

            if (p != null) {

                nom.setText(p.getNom());
                prix.setText(String.valueOf(p.getPrix()));
                quantite.setText(String.valueOf(p.getQuantite()));
                categorie.setText(String.valueOf(p.getCategorieId()));
            }
        });

        // UPDATE : Modifier

        modifier.setOnAction(e -> {

            try {

                Produit selection = table.getSelectionModel()
                        .getSelectedItem();

                if (selection == null) {

                    message.setText("Selectionnez un produit");
                    return;
                }

                Produit p = new Produit(
                        selection.getId(),
                        nom.getText(),
                        Double.parseDouble(prix.getText()),
                        Integer.parseInt(quantite.getText()),
                        Integer.parseInt(categorie.getText())
                );

                controller.modifier(p);

                table.getItems().setAll(controller.afficher());

                message.setText("Produit modifie avec succes");

            } catch (Exception ex) {

                message.setText("Erreur : " + ex.getMessage());
            }
        });

        // DELETE : Supprimer

        supprimer.setOnAction(e -> {

            try {

                Produit selection = table.getSelectionModel()
                        .getSelectedItem();

                if (selection == null) {

                    message.setText("Selectionnez un produit");
                    return;
                }

                controller.supprimer(selection.getId());

                table.getItems().setAll(controller.afficher());

                message.setText("Produit supprime avec succes");

                nom.clear();
                prix.clear();
                quantite.clear();
                categorie.clear();

            } catch (Exception ex) {

                message.setText("Erreur : " + ex.getMessage());
            }
        });

        // Navigation vers les categories

        categories.setOnAction(e -> {

            new CategorieView().afficher(stage);
        });

        // Deconnexion

        deconnexion.setOnAction(e -> {

            new LoginView().afficher(stage);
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
                prix,
                quantite,
                categorie,
                boutons,
                table,
                message,
                categories,
                deconnexion
        );

        Scene scene = new Scene(root, 900, 600);

        stage.setTitle("Gestion de stock");
        stage.setScene(scene);
        stage.show();
    }
}