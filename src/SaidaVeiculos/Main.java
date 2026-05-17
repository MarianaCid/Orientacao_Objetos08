package SaidaVeiculos;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Veiculo> lista = new ArrayList<>();
        lista.add(new Carro("AAA12", "CIVIC", 4));
        lista.add(new Carro("BBB78", "UNO", 2));
        lista.add(new Motos("CCC56", "Honda", 900));

        for(Veiculo v : lista){
            System.out.println(v);
            System.out.println("");
        }

    }
}
