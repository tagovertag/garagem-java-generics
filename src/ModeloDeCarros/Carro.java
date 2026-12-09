package ModeloDeCarros;

public abstract class Carro {
	private final String marca;
	
	protected Carro(String marca){
		this.marca = marca;
	}

	public String getMarca() {
		return marca;
	}
	
	public abstract String getModelo();
}
