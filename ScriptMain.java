package exercicosEnum;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class ScriptMain {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner leitor = new Scanner(System.in);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		LocalDate dta;
		
		System.out.println("Enter with date (dd/MM/yyyy):");
		String dtaVerificacao = leitor.next();
		
		// Converte a String para LocalDate
		dta = LocalDate.parse(dtaVerificacao, formatter);
				
		// CORREÇÃO: Passamos o objeto dta para a classe de função
		ScriptFunction function = new ScriptFunction(dta);
		
		// Chamamos um método para exibir o resultado
		function.verificarDiaSemana();
			
		leitor.close();
	}
}