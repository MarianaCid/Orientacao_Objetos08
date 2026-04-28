public class Main {
    public static void main(String[] args) {
        Empregado[] empregado = new Empregado[4];

        empregado [0] = new EmpregadosComissionado(123654,"Mariana",2,10);
        empregado [1] = new EmpregadosComissionado(963258,"Sophia",5,23);
        empregado [2] = new EmpregadosHorista(123456,"Giovana",10,200);
        empregado [3] = new EmpregadosHorista(987456,"Isabella",5,100);

        // for tradicional
        for (int i = 0; i < empregado.length; i++) {
            System.out.println("Nome: " + empregado[i].nome + " \t Matrícula: " + empregado[i].matricula + "Salário: " + empregado[i].calcularSalario());
        }

        // for generico (nao controla a possição, controla oq tem que escrever)
        for (Empregado e : empregado){
            System.out.println("");
            System.out.println(e);
            System.out.println(e.calcularSalario());

        }
    }
}
