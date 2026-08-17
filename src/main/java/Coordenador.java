public class Coordenador extends FuncionarioComPonto implements Registravel {
    public Coordenador(int id, String nome) {
        super(id, nome);
    }

    @Override
    public String getTipo() {
        return "Coordenador";
    }



    @Override
    public int getLimiteHoraExtra() {
        return 5;
    }
}
