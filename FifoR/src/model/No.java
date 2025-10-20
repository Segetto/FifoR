package model;

public class No<T>{
	T valor;
	boolean bit_r;
	No<T> proximo;
	public No(T valor){
		this.valor = valor;
		bit_r = true;
	}
    public T getValor() {
        return valor;
    }

    public void setValor(T valor) {
        this.valor = valor;
    }

    public boolean isBit_r() {
        return bit_r;
    }

    public void referenciar() {
        this.bit_r = false;
    }

    public No<T> getProximo() {
        return proximo;
    }

    public void setProximo(No<T> proximo) {
        this.proximo = proximo;
    }
	@Override
	public String toString(){
		return valor.toString();
	}
}