package exercicosEnum;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class ScriptFunction {

	LocalDate dataRecebida;
	
	// O construtor agora recebe o LocalDate direto da Main
	ScriptFunction(LocalDate data){
		this.dataRecebida = data;
	}
	
	public void verificarDiaSemana() {
		// O Java já nos dá o dia da semana em inglês (ex: MONDAY)
		DayOfWeek diaIngles = dataRecebida.getDayOfWeek();
		
		EnumDiaSemana diaPortugues = null;

		// Vamos converter do Inglês (Java) para o seu Enum (Português)
		switch (diaIngles) {
			case SUNDAY:
				diaPortugues = EnumDiaSemana.DOMINGO;
				break;
			case MONDAY:
				diaPortugues = EnumDiaSemana.SEGUNDA_FEIRA;
				break;
			case TUESDAY:
				diaPortugues = EnumDiaSemana.TERÇA_FEIRA;
				break;
			case WEDNESDAY:
				diaPortugues = EnumDiaSemana.QUARTA_FEIRA;
				break;
			case THURSDAY:
				diaPortugues = EnumDiaSemana.QUINTA_FEIRA;
				break;
			case FRIDAY:
				diaPortugues = EnumDiaSemana.SEXTA_FEIRA;
				break;
			case SATURDAY:
				diaPortugues = EnumDiaSemana.SABADO;
				break;
		}
		
		System.out.println("A data " + dataRecebida + " cai em: " + diaPortugues);
	}
}