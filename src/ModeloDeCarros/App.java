package ModeloDeCarros;

import java.util.Arrays;
import java.util.List;

public class App {

	public static void main(String[] args) {
		List<Civic> civics = Arrays.asList(new Civic());
		List<Corolla> corollas = Arrays.asList(new Corolla());
		List<Dolphin> dolphins = Arrays.asList(new Dolphin());
		List<Haval> havals = Arrays.asList(new Haval());
	
		Garagem garagem = new Garagem();
		
		garagem.adicionarCarros(civics);
		garagem.adicionarCarros(corollas);
		garagem.adicionarCarros(dolphins);
		garagem.adicionarCarros(havals);
		
		
		garagem.exibirCarros();
	}
	

}
