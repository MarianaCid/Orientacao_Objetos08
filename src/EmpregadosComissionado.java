public class EmpregadosComissionado extends Empregado {

    double totalVendas;
    double comissao;

    public EmpregadosComissionado(long matricula, String nome, double comissao, double totalVendas) {
        // super tem que ser a primeira mae dela
        super(matricula, nome);
        this.comissao = comissao;
        this.totalVendas = totalVendas;
    }

    public double calcularSalario(){
        return  totalVendas * comissao/100;
    }


    @Override
    public String toString() {
        return "EmpregadosComissionado{" +
                "totalVendas=" + totalVendas +
                ", comissao=" + comissao +
                ", matricula=" + matricula +
                ", nome='" + nome + '\'' +
                '}';
    }
}
