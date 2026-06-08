package Times;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Times{

private String clube;
private String região;
private String apelido;
private String cores;
private int titulos;
private int anoDeNascimento;

public Times(String clube, String região, int anoDeNascimento, int titulos, String apelido, String cores) {
	this.clube = clube;
	this.região = região;
	this.apelido = apelido;
	this.cores = cores;
	this.titulos = titulos;
	this.anoDeNascimento = anoDeNascimento;
}

public String getClube() {
	return clube;
}

public String getRegião(){
	return região;
}

public int getTitulos() {
	return titulos;
}

public int getAnoDeNascimento() {
	return anoDeNascimento;
}

@Override
public String toString() {
	return "Time: " + clube +
			"\nRegião: " + região +
			"\nApelido: " + apelido +
			"\nCores: " + cores+
			"\nTitulos: " + titulos +
			"\nAno de Fundação: " + anoDeNascimento;
}

public void RJ() {
	if(região.equals("RJ")) {
		System.out.println("Time Carioca");
	} else {
		System.out.println("Outro estado.");
	}
}

public void SP() {
	if(região.equals("SP")) {
		System.out.println("Time Paulista");
	} else {
		System.out.println("Outro estado.");
	}
}

}
