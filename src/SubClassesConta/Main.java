package SubClassesConta;

import ContaBancaria.Conta;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Conta> lista = new ArrayList<>();
        lista.add(new ContaCorrente(123, 0,1000));
        lista.add(new ContaPoupanca(987, 0, 0.10));


        
    }
}
