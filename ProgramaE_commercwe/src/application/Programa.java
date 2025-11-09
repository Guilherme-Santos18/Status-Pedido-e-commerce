package application;

import entities.Pedido;
import entities.enums.StatusPedido;

public class Programa {

	public static void main(String[] args) {
		
		
		Pedido pedido1 = new Pedido("Notebook", "ACER I7", 1759, 9850.00, StatusPedido.PENDENTE);
		
		
		StatusPedido statusDesejado = StatusPedido.APROVADO;

		System.out.println("Status atual: " + pedido1.getStatus());
		System.out.println("Tentando mudar para: " + statusDesejado);

		boolean mudar = pedido1.getStatus().podeMudarPara(statusDesejado);

		if(mudar) {
		    
		    pedido1.setStatus(statusDesejado); 
		    
		    System.out.println("SUCESSO! Status alterado para: " + pedido1.getStatus());
		}
		else {
		    System.out.println("Operacao Invalida!");
		}
	


}
}
