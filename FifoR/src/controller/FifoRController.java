package controller;

import model.Fila;

public class FifoRController{
	public void teste(){
		Fila Fifo = new Fila();
		Fifo.enQuenue(1);
		Fifo.enQuenue(2);
		Fifo.enQuenue(3);
		Fifo.enQuenue(4);
		Fifo.deQuenue();
		System.out.println(Fifo.toString());
	}
}