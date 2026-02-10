import Metodos.Produto;
import Metodos.ProdutoPerecivel;

import java.util.ArrayList;

public class Main {
    static void main(String[] args) {

        var listaDeProduto = new ArrayList<Produto>();
        listaDeProduto.add(new Produto("Caneta", 1.99 , 5));
        listaDeProduto.add(new Produto("Caderno", 39.99 , 2));
        listaDeProduto.add(new Produto("Corretivo", 5.99 , 1));
        System.out.println(listaDeProduto);

        var listaDeProdutoPerecivel = new ArrayList<ProdutoPerecivel>();
        listaDeProdutoPerecivel.add(new ProdutoPerecivel("Leite" , 5.99 , 2 , 12 ));
        System.out.println(listaDeProdutoPerecivel );

    }
}