import javafx.application.*;
import javafx.stage.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Pos;
import javafx.geometry.HPos;
import javafx.geometry.Insets;

import java.security.SecureRandom;

public class GeradorSenha extends Application {

	private static final String CARACTERES = "abcdefghijklmnopqrstuvxwyzABCDEFGHIJKLMNOPQRSTUVXWYZ0123456789!@#$%&*()-_=+[]~^;:?,.<>";

	public static String gerarSenha(int comprimento){
		SecureRandom geradorNumeroAleatorio = new SecureRandom();
		StringBuilder senha = new StringBuilder(comprimento);

		for (int i = 0; i < comprimento; i++){
			int indice = geradorNumeroAleatorio.nextInt(CARACTERES.length());
			senha.append(CARACTERES.charAt(indice));
		}

		return senha.toString();
	}

	@Override
	public void start(Stage palco){

		Label labelSizePasswd = new Label("Comprimento da senha:");
		TextField textTamanho = new TextField("12");
		textTamanho.setStyle("-fx-alignment: center; -fx-font-weight: bold; fx-font-style: italic;");

		TextField senhaGerada = new TextField();
		senhaGerada.setEditable(false);
		

		Separator separator = new Separator();
		separator.setMaxWidth(40);           // Limitar largura
		separator.setHalignment(HPos.LEFT);  // Alinhar à esquerda

		Button btnGerar = new Button("Gerar Senha");
		btnGerar.setDefaultButton(true);
		btnGerar.setStyle("fx-font-weight: bold");
		btnGerar.setOnAction(e -> {
			try {
				senhaGerada.setStyle("-fx-font-size: 20px; -fx-text-fill: blue; -fx-alignment: center;");
				senhaGerada.setText(gerarSenha(Integer.parseInt(textTamanho.getText())));
			} catch (NumberFormatException ex){
				senhaGerada.setStyle("-fx-font-size: 12px; -fx-text-fill: red;");
				senhaGerada.setText("ERRO: Comprimento inválido! " + ex.getMessage());
			}
		});

		// Configuração de layout
		VBox layout = new VBox(10, labelSizePasswd, textTamanho, senhaGerada, separator, btnGerar);
		layout.setAlignment(Pos.CENTER);
		layout.setPadding(new Insets(20));

		// Configuração de cena e palco
		Scene cena = new Scene(layout, 300, 250);
		palco.setScene(cena);
		palco.setTitle("Gerador de Senhas");
		palco.show();
	}

	public static void main(String[] args){

		launch(args);
	}

}
