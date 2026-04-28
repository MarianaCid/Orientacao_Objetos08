public class EmpregadosHorista extends Empregado {

    // lembrar que para o extends funcionar precisamos colocar o SUPER no construtor

    int totalHorasTrabalhadas;
    double valorHora;

    public EmpregadosHorista(long matricula, String nome, int totalHorasTrabalhadas, double valorHora) {
        super(matricula, nome);
        this.totalHorasTrabalhadas = totalHorasTrabalhadas;
        this.valorHora = valorHora;
    }

    public double calcularSalario(){
        return totalHorasTrabalhadas * valorHora;
    }

    @Override
    public String toString() {
        return "EmpregadosHorista{" +
                "totalHorasTrabalhadas=" + totalHorasTrabalhadas +
                ", valorHora=" + valorHora +
                ", matricula=" + matricula +
                ", nome= " + nome + '\'' +
                '}';
    }
}
