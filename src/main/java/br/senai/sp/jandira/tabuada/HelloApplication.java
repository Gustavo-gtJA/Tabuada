package br.senai.sp.jandira.tabuada;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class HelloApplication extends Application {

    TextField textFieldMultiplicando;
    TextField textFieldMenorMultiplicador;
    TextField textFieldMaiorMultiplicador;
    ListView listaTabuada = new ListView();

    @Override
    public void start(Stage stage) throws IOException {
        //Definir o tamanho da tela (Stage)
        //stage.setWidth(500);
        stage.setHeight(550);
        stage.setOnCloseRequest(e -> {
            fechar();
            e.consume();
        });

        //bloquear o redimenssionamento da janela
        stage.setResizable(false);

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
        gridFormulario.setPadding(new Insets(20));
        gridFormulario.setVgap(10);
        gridFormulario.setHgap(10);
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
        painelDeButoes.setPadding(new Insets(0, 20, 20, 20));
        painelDeButoes.setSpacing(10);
        Button buttonCalcular = new Button("Calcular");
        buttonCalcular.setPrefWidth(80);
        buttonCalcular.setOnAction(event -> {
            calcularTabuada();

        });

        Button buttonLimpar = new Button("Limpar");
        buttonLimpar.setPrefWidth(70);
        buttonLimpar.setOnAction(click -> {
           limparFormulario();
        });

        Button buttonSair = new Button("Sair");
        buttonSair.setPrefWidth(70);
        buttonSair.setOnAction(click -> {
            fechar();

        });

        //Adiconando os botões ao Hbox
        painelDeButoes.getChildren().addAll(buttonCalcular, buttonLimpar, buttonSair);

        //Adicionar um componente listView
        VBox boxresultado = new VBox();
        boxresultado.setPadding(new Insets(10, 10, 10, 10));
        Label labelResultado = new Label("Resultado");
        labelResultado.setStyle("-fx-text-fill: blue; -fx-font-size: 18; -fx-font-weight: bold");



        //Adicionar o label resultado ao root
        boxresultado.getChildren().add(labelResultado);

        //Adicionar o listView
        listaTabuada = new ListView();








        //Adicionando os componentes no root
        root.getChildren().add(header);
        root.getChildren().add(gridFormulario);
        root.getChildren().add(painelDeButoes);
        root.getChildren().add(boxresultado);
        root.getChildren().add(listaTabuada);



        stage.show();


    }
    public void limparFormulario(){
        textFieldMultiplicando.setText("");
        textFieldMenorMultiplicador.setText("");
        textFieldMaiorMultiplicador.setText("");
        listaTabuada.getItems().clear();
        textFieldMultiplicando.requestFocus();
    }

    public void fechar(){
        Alert alertaFechar = new Alert(
                Alert.AlertType.CONFIRMATION,
                "Confirna a saida do sistema?",
                ButtonType.YES,
                ButtonType.NO
                );
       Optional<ButtonType> resposta = alertaFechar.showAndWait();
       if(resposta.isPresent() && resposta.get() == ButtonType.YES){
           Platform.exit();
       }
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
