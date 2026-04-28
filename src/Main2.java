import java.util.ArrayList;

public class Main2 {
    public static void main(String[] args) {
        ArrayList<Empregado> lista = new ArrayList<>();
        lista.add(new EmpregadosComissionado(1,"Mariana", 10, 10));
        lista.add(new EmpregadosHorista(1,"Sophia", 10, 10));

        //for 1
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(lista.get(i).nome);
            System.out.println(lista.get(i).matricula);
            System.out.println("");
        }

        //for 2 -> objetivo de vida
        for (Empregado e : lista) {
            System.out.println(e);
            System.out.println(e.calcularSalario());
            System.out.println("");
        }
    }
}
