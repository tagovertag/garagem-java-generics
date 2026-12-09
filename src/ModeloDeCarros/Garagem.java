package ModeloDeCarros;

import java.util.ArrayList;
import java.util.List;

public class Garagem {
	private final List<Carro> carros = new ArrayList<>();
	
	public <T extends Carro> void adicionarCarros(List<T>novosCarros) {
		carros.addAll(novosCarros);
	}
		

	public void exibirCarros() {
		for(Carro carro : carros) {
			System.out.println(carro.getMarca() + " - " + carro.getModelo());
		}
	}
	
}
