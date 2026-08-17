public abstract class Funcionario {
    private int id;
    private String nome;


    public Funcionario(int id, String name) {
        this.id = id;
        this.nome = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String name) {
        this.nome = name;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "Funcionario{" +
                "id=" + id +
                ", name='" + nome + '\'' +
                '}';
    }
}
