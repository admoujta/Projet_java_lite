package jdbcfirstclass.projet.view;

import jdbcfirstclass.projet.controller.ProduitController;
import jdbcfirstclass.projet.controller.CategorieController;
import jdbcfirstclass.projet.model.Produit;
import jdbcfirstclass.projet.model.Categorie;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StockView {

    private ProduitController controller = new ProduitController();
    private CategorieController categorieController = new CategorieController();

    public void afficher(Stage stage) {

        Label titre = new Label("Gestion de stock - Produits");
        Label message = new Label();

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

        // Liste deroulante des categories

        ComboBox<Categorie> categorie = new ComboBox<>();
        categorie.setPromptText("Choisir une categorie");
        categorie.setMaxWidth(300);
        categorie.setPrefWidth(300);

        // Charger les categories depuis MySQL

        try {
            categorie.getItems().setAll(
                    categorieController.afficher()
            );
        } catch (Exception ex) {
            message.setText("Erreur : " + ex.getMessage());
        }

        // Boutons

        Button ajouter = new Button("Ajouter");
        Button afficher = new Button("Afficher");
        Button modifier = new Button("Modifier");
        Button supprimer = new Button("Supprimer");

        Button categories = new Button("Gerer les categories");
        Button deconnexion = new Button("Deconnexion");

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

                if (categorie.getValue() == null) {
                    message.setText("Choisissez une categorie !");
                    return;
                }

                Produit p = new Produit(
                        0,
                        nom.getText(),
                        Double.parseDouble(prix.getText()),
                        Integer.parseInt(quantite.getText()),
                        categorie.getValue().getId()
                );

                controller.ajouter(p);

                table.getItems().setAll(controller.afficher());

                message.setText("Produit ajoute avec succes");

                nom.clear();
                prix.clear();
                quantite.clear();
                categorie.getSelectionModel().clearSelection();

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

                // Selectionner automatiquement sa categorie

                categorie.getSelectionModel().clearSelection();

                for (Categorie c : categorie.getItems()) {

                    if (c.getId() == p.getCategorieId()) {
                        categorie.setValue(c);
                        break;
                    }
                }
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

                if (categorie.getValue() == null) {
                    message.setText("Choisissez une categorie !");
                    return;
                }

                Produit p = new Produit(
                        selection.getId(),
                        nom.getText(),
                        Double.parseDouble(prix.getText()),
                        Integer.parseInt(quantite.getText()),
                        categorie.getValue().getId()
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
                categorie.getSelectionModel().clearSelection();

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