import java.util.ArrayList;
import java.util.List;

public abstract class FuncionarioComPonto  extends Funcionario implements Registravel {

    private List<RegistroHoras> registros;

    public FuncionarioComPonto(int id, String nome) {
        super(id, nome);
        this.registros = new ArrayList<>();
    }

    @Override
    public void adicionarRegistro(RegistroHoras registro) {
        registros.add(registro);
    }

    @Override
    public List<RegistroHoras> getRegistros() {
        return registros;
    }
}

