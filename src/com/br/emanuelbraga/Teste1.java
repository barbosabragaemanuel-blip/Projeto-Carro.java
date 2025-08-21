/**
 * 
 */
package com.br.emanuelbraga;

/**
 * 
 */
public class Teste1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		// Criando um objeto real (Carro) Usando os métodos setters para definir valores
		
		Carro carro = new Carro();
		carro.setMarca("Honda");
		carro.setModelo("Civic");
		carro.setAno(2011);
		carro.setCor("Azul");
		
		// Usando os métodos getters para acessar os valores
		
		System.out.println("Marca:" + carro.getMarca());
		System.out.println( "Modelo:" + carro.getModelo());
		System.out.println("Ano:" + carro.getAno());
		System.out.println("Cor:" + carro.getCor());
	}

}
