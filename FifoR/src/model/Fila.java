package model;

public class Fila<T>{
	private No<T> inicio;
	public void enQuenue(T valor){
	No<T> buffer = new No(valor);
		if(inicio == null){
			this.inicio = buffer;
		}else{
		No<T> buffer_proximo = this.inicio;
			while(buffer_proximo.getProximo() != null){
				buffer_proximo = buffer_proximo.getProximo();
			}
			buffer_proximo.setProximo(buffer);
			
		}
	}
	public T deQuenue(){
		No<T> buffer = this.inicio;
		this.inicio = this.inicio.getProximo();
		if(buffer.isBit_r()){
			buffer.referenciar();
			this.enQuenue(buffer.getValor());
		}
		return buffer.getValor();
	}
	@Override
	public String toString(){
		No<T> buffer = this.inicio;
		StringBuilder builder = new StringBuilder("[" + buffer.toString());
		while(buffer.getProximo() != null){
			buffer = buffer.getProximo();
			builder.append(", " + buffer.getValor());
		}
		builder.append("]");
		return builder.toString();
	}
}