public class Gerente extends Funcionario{

    public Gerente(int id, String name) {
        super(id, name);
    }

    @Override
    public String getTipo() {
        return "Gerente";
    }
}
