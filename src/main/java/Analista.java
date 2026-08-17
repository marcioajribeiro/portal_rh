public class Analista extends FuncionarioComPonto {

    public Analista(int id, String nome) {
        super(id, nome);
    }

    @Override
    public int getLimiteHoraExtra() {
        return 3;
    }

    @Override
    public String getTipo() {
        return "Analista";
    }
}