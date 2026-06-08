package Times;

import java.util.Scanner;

public class time {

	public void exibir() {
	Scanner input = new Scanner(System.in);
	while(true) {
	Times t1 = new Times("Clube de Regatas do Flamengo", "Rio de Janeiro", 1895, 17,"O Mais Querido, Malvadão, Mengão", "Rubro-Negro");
	Times t2 = new Times("Sport Club Corinthians Paulista", "São Paulo", 1910, 13, "Timão, Alvinegro do Parque São Jorge, Coringão", "Alvinegro");
	Times t3 = new Times("Sociedade Esportiva Palmeiras", "São Paulo", 1914, 19, "Verdão, Porco, Palestra", "Alviverde");
	Times t4 = new Times("Club de Regatas Vasco da Gama", "Rio de Janeiro", 1898, 6, "Vascão, Gigante da Colina, Expresso da Vitória", "Cruzmaltino");
	Times t5 = new Times("São Paulo Futebol Clube", "São Paulo", 1930, 13, "Tricolor Paulista, Soberano", "Tricolor");
	Times t6 = new Times("Botafogo de Futebol e Regatas", "Rio de Janeiro", 1904, 4, "Glorioso, Estrela Solitária, Fogão", "Alvinegro");
	Times t7 = new Times("Fluminense Football Club", "Rio de Janeiro", 1902, 6, "Tricolor Carioca, Time de Guerreiros", "Tricolor");
	Times t8 = new Times("Santos Futebol Clube", "São Paulo", 1912, 14, "Peixe, Alvinegro Praiano", "Alvinegro");
	
	System.out.println("========== TIMES DO EIXO RIO-SP ==========");
	System.out.println("");
	System.out.println("Escolha qual clube você quer saber:");
	System.out.println("1 - Flamengo\n2 - Corinthians\n3 - Palmeiras\n4 - Vasco\n5 - São Paulo\n6 - Botafogo\n7 - Fluminense\n8 - Santos");
	int opçao = input.nextInt();
	switch(opçao) {
	case 1:
		System.out.println("========== FLAMENGO ==========");
		System.out.println("");
		System.out.println(t1.toString());
		System.out.println("");
		System.out.println("========== FLAMENGO ==========");
		break;
	case 2:
		System.out.println("========== CORINTHIANS ==========");		
		System.out.println("");
		System.out.println(t2.toString());
		System.out.println("");
		System.out.println("========== CORINTHIANS ==========");
		break;
	case 3:
		System.out.println("========== PALMEIRAS ==========");
		System.out.println("");
		System.out.println(t3.toString());
		System.out.println("");
		System.out.println("========== PALMEIRAS ==========");
		break;
	case 4:
		System.out.println("========== VASCO ==========");
		System.out.println("");
		System.out.println(t4.toString());
		System.out.println("");
		System.out.println("========== VASCO ==========");
		break;
	case 5:
		System.out.println("========== SÃO PAULO ==========");
		System.out.println("");
		System.out.println(t5.toString());
		System.out.println("");
		System.out.println("========== SÃO PAULO ==========");
		break;
	case 6:
		System.out.println("========== BOTAFOGO ==========");
		System.out.println("");
		System.out.println(t6.toString());
		System.out.println("");
		System.out.println("========== BOTAFOGO ==========");
		break;
	case 7:
		System.out.println("========== FLUMINENSE ==========");
		System.out.println("");
		System.out.println(t7.toString());
		System.out.println("");
		System.out.println("========== FLUMINENSE ==========");
		break;
	case 8:
		System.out.println("========== SANTOS ==========");
		System.out.println("");
		System.out.println(t8.toString());
		System.out.println("");
		System.out.println("========== SANTOS ==========");
		break;
	}
	System.out.println("\nQuer ver mais algum?\n1 - Sim\n2 - Não");
	int resposta = input.nextInt();
	if(resposta == 2) {
		break;
	} else {

	}
	}
}
}
