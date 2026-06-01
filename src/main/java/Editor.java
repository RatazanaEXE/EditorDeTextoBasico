import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


public class Editor extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage palco)  {
        TextArea campoEscrita = new TextArea();
        Button salvar = new Button("Salvar");
        FileChooser seletorDeArquivo = new FileChooser();


        salvar.setOnAction(e ->{

            seletorDeArquivo.setTitle("Salvar arquivo");
            File arquivo =  seletorDeArquivo.showSaveDialog(palco);

            if (arquivo != null) {
                try {
                    FileWriter writer = new FileWriter(arquivo);

                    writer.write(campoEscrita.getText());

                    writer.close();
                    palco.close();

                } catch (IOException ex) {
                    System.out.println("Não foi possível salvar o arquivo.");
                }
            }

        });


        VBox layout = new VBox(10, campoEscrita, salvar);

        Scene cena = new Scene(layout, 800, 300);
        cena.getStylesheets().add("estilo.css");
        palco.setTitle("Editor");
        palco.setScene(cena);
        palco.show();
    }
}
