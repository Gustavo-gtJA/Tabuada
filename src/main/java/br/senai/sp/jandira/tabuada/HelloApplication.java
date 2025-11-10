package br.senai.sp.jandira.tabuada;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    TextField textFieldMultiplicando;
    TextField textFieldMenorMultiplicador;
    TextField textFieldMaiorMultiplicador;
    ListView listaTabuada = new ListView();

    @Override
    public void start(Stage stage) throws IOException {

        //Definir o tamanho da tela (Stage)
        stage.setWidth(500);
        stage.setHeight(500);

        //Componente principal
        VBox root = new VBox();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Tabuada");

        //cabeçalho da tela
        VBox header = new VBox();
        header.setStyle("-fx-padding: 10;-fx-background-color: #6868ff");

        //Adicionar um label ao header
        Label labelTitulo = new Label("Tabuada");
        labelTitulo.setStyle("-fx-text-fill: white;-fx-font-size: 30;-fx-font-weight: Bold");
        Label labelSubtitulo = new Label("Construa tabuadas sem limites!");
        labelSubtitulo.setStyle("-fx-text-fill: white; -fx-font-size: 14" );

        header.getChildren().add(labelTitulo);
        header.getChildren().add(labelSubtitulo);



        //criar o multiplicando
        GridPane gridFormulario = new GridPane();
        Label labelMultiplicando = new Label("Multiplicando");
        textFieldMultiplicando = new TextField();

        Label labelMenorMultiplicador = new Label("Menor Multiplicador");
        textFieldMenorMultiplicador = new TextField();


        Label labelMaiorMultiplicador = new Label("Maior Multiplicador");
         textFieldMaiorMultiplicador = new TextField();

        gridFormulario.add(labelMultiplicando, 0, 0);
        gridFormulario.add(textFieldMultiplicando, 1, 0);
        gridFormulario.add(labelMenorMultiplicador, 0, 1);
        gridFormulario.add(textFieldMenorMultiplicador, 1, 1);
        gridFormulario.add(labelMaiorMultiplicador, 0, 2);
        gridFormulario.add(textFieldMaiorMultiplicador, 1, 2);

        //Criando os botões
        HBox painelDeButoes = new HBox();
        Button buttonCalcular = new Button("Calcular");
        buttonCalcular.setOnAction(event -> {
            calcularTabuada();

        });

        Button buttonLimpar = new Button("Limpar");
        Button buttonSair = new Button("Sair");

        //Adiconando os botões ao Hbox
        painelDeButoes.getChildren().addAll(buttonCalcular, buttonLimpar, buttonSair);

        //Adicionar um componente listView
        VBox boxresultado = new VBox();
        Label labelResultado = new Label("Resultado");
        labelResultado.setStyle("-fx-text-fill: blue; -fx-font-size: 18; -fx-font-weight: bold");



        //Adicionar o label resultado ao root
        boxresultado.getChildren().add(labelResultado);

        //Adicionar o listView
        listaTabuada = new ListView();




        //Setando interação dos botões
        buttonLimpar.setOnAction(click -> {
            textFieldMultiplicando.setText("");
            textFieldMenorMultiplicador.setText("");
            textFieldMaiorMultiplicador.setText("");
            textFieldMultiplicando.requestFocus();
        });

        buttonSair.setOnAction(click -> {
           System.exit(0);
        });





        //Adicionando os componentes no root
        root.getChildren().add(header);
        root.getChildren().add(gridFormulario);
        root.getChildren().add(painelDeButoes);
        root.getChildren().add(boxresultado);
        root.getChildren().add(listaTabuada);



        stage.show();


    }
    public void calcularTabuada() {

        int multiplicando = Integer.parseInt(textFieldMultiplicando.getText());
        int menorMultiplicador = Integer.parseInt(textFieldMenorMultiplicador.getText());
        int maiorMultiplicador = Integer.parseInt(textFieldMaiorMultiplicador.getText());

        int tamanho = maiorMultiplicador - menorMultiplicador+1 ;
        String[] tabuada = new String[tamanho];

        int contador = 0;


        while (contador < tamanho) {
            int produto = menorMultiplicador * multiplicando;
            tabuada[contador] = multiplicando + "x" + menorMultiplicador + "=" + produto;
            contador++;
            menorMultiplicador++;
        }
        listaTabuada.getItems().addAll(tabuada);








    }
}
