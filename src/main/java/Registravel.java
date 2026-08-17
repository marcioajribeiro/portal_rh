import java.util.List;

public interface Registravel {

    void adicionarRegistro(RegistroHoras registro);

    List<RegistroHoras> getRegistros();

    int getLimiteHoraExtra();
}