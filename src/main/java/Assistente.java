public class Assistente extends FuncionarioComPonto{


    public Assistente(int id, String nome) {
        super(id, nome);
    }

    @Override
    public String getTipo() {
        return "Assistente";
    }

    @Override
    public int getLimiteHoraExtra() {
        return 3;
    }
}
