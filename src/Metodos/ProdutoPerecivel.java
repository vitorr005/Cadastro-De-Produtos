package Metodos;

import java.time.LocalDate;

public class ProdutoPerecivel extends Produto{
    private int mesesDeValidade;

    public int getMesesDeValidade() {
        return mesesDeValidade;
    }

    public ProdutoPerecivel(String nome, Double preco, int quantidade , int mesesDeValidade ) {
        super(nome, preco, quantidade);
        this.mesesDeValidade = mesesDeValidade;


    }

    public String toString(){
        return super.toString() + ", Meses de validade: " + mesesDeValidade;

    }




}
