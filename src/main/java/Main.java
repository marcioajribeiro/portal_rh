import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static List<Funcionario> funcionarios =
            new ArrayList<>();

    static DateTimeFormatter formatoData =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    static DateTimeFormatter formatoHora =
            DateTimeFormatter.ofPattern("HH:mm");

    public static void main(String[] args) {

        int opcao;

        System.out.println("======================================");
        System.out.println("          PORTAL DE RH");
        System.out.println("======================================");
        System.out.println("Bem-vindo ao sistema!");

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1 - Criar funcionário");
            System.out.println("2 - Listar funcionários");
            System.out.println("3 - Registrar entrada e saída");
            System.out.println("4 - Listar registros de um funcionário");
            System.out.println("5 - Remover funcionário");
            System.out.println("0 - Sair");
            System.out.println("===========================");

            opcao = lerInteiro("Escolha uma opção: ");

            try {

                switch (opcao) {

                    case 1:
                        criarFuncionario();
                        break;

                    case 2:
                        listarFuncionarios();
                        break;

                    case 3:
                        registrarHoras();
                        break;

                    case 4:
                        listarRegistros();
                        break;

                    case 5:
                        removerFuncionario();
                        break;

                    case 0:
                        System.out.println(
                                "Sistema encerrado."
                        );
                        break;

                    default:
                        System.out.println(
                                "Opção inválida."
                        );
                }

            } catch (IllegalArgumentException e) {

                System.out.println(
                        "\nERRO: " + e.getMessage()
                );
            }

        } while (opcao != 0);

        scanner.close();
    }

    // ==========================================
    // CRIAR FUNCIONÁRIO
    // ==========================================

    public static void criarFuncionario() {

        System.out.println(
                "\n===== CRIAR FUNCIONÁRIO ====="
        );

        int id = lerInteiro("ID: ");

        if (buscarFuncionario(id) != null) {
            throw new IllegalArgumentException(
                    "Já existe um funcionário com esse ID."
            );
        }

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.println("\nTipos:");

        System.out.println("1 - Gerente");
        System.out.println("2 - Coordenador");
        System.out.println("3 - Analista");
        System.out.println("4 - Assistente");
        System.out.println("5 - Estagiário");

        int tipo = lerInteiro(
                "Escolha o tipo: "
        );

        Funcionario funcionario;

        switch (tipo) {

            case 1:
                funcionario =
                        new Gerente(id, nome);
                break;

            case 2:
                funcionario =
                        new Coordenador(id, nome);
                break;

            case 3:
                funcionario =
                        new Analista(id, nome);
                break;

            case 4:
                funcionario =
                        new Assistente(id, nome);
                break;

            case 5:
                funcionario =
                        new Estagiario(id, nome);
                break;

            default:
                throw new IllegalArgumentException(
                        "Tipo de funcionário inválido."
                );
        }

        funcionarios.add(funcionario);

        System.out.println(
                "Funcionário criado com sucesso!"
        );
    }

    // ==========================================
    // BUSCAR FUNCIONÁRIO
    // ==========================================

    public static Funcionario buscarFuncionario(int id) {

        for (Funcionario funcionario : funcionarios) {

            if (funcionario.getId() == id) {
                return funcionario;
            }
        }

        return null;
    }



    public static void listarFuncionarios() {

        System.out.println(
                "\n===== FUNCIONÁRIOS ====="
        );

        if (funcionarios.isEmpty()) {

            System.out.println(
                    "Nenhum funcionário cadastrado."
            );

            return;
        }

        for (Funcionario funcionario : funcionarios) {

            System.out.println(funcionario);
        }
    }



    public static void registrarHoras() {

        System.out.println(
                "\n===== REGISTRAR HORAS ====="
        );

        int id = lerInteiro(
                "ID do funcionário: "
        );

        Funcionario funcionario =
                buscarFuncionario(id);

        if (funcionario == null) {

            throw new IllegalArgumentException(
                    "Funcionário não encontrado."
            );
        }

        if (!(funcionario instanceof Registravel)) {

            throw new IllegalArgumentException(
                    "O funcionário "
                            + funcionario.getNome()
                            + " é "
                            + funcionario.getTipo()
                            + " e não bate ponto."
            );
        }

        Registravel funcionarioComPonto =
                (Registravel) funcionario;

        System.out.println(
                "Funcionário: "
                        + funcionario.getNome()
        );

        System.out.println(
                "Tipo: "
                        + funcionario.getTipo()
        );

        LocalDate data = lerData(
                "Data (dd/MM/yyyy): "
        );

        LocalTime entrada = lerHora(
                "Entrada (HH:mm): "
        );

        LocalTime saida = lerHora(
                "Saída (HH:mm): "
        );

        RegistroHoras registro =
                new RegistroHoras(
                        data,
                        entrada,
                        saida
                );

        double horasExtras =
                registro.getHorasExtras();

        int limite =
                funcionarioComPonto
                        .getLimiteHoraExtra();

        if (horasExtras > limite) {

            throw new IllegalArgumentException(
                    "Limite de horas extras excedido. "
                            + funcionario.getTipo()
                            + " pode fazer no máximo "
                            + limite
                            + " horas extras."
            );
        }

        funcionarioComPonto
                .adicionarRegistro(registro);

        System.out.println(
                "\nRegistro realizado com sucesso!"
        );

        System.out.println(
                "Horas trabalhadas: "
                        + String.format(
                        "%.2f",
                        registro.getHorasTrabalhadas()
                )
        );

        System.out.println(
                "Horas extras: "
                        + String.format(
                        "%.2f",
                        registro.getHorasExtras()
                )
        );
    }

    public static void listarRegistros() {

        System.out.println(
                "\n===== REGISTROS DE HORAS ====="
        );

        int id = lerInteiro(
                "ID do funcionário: "
        );

        Funcionario funcionario =
                buscarFuncionario(id);

        if (funcionario == null) {

            throw new IllegalArgumentException(
                    "Funcionário não encontrado."
            );
        }

        System.out.println(
                "Funcionário: "
                        + funcionario.getNome()
        );

        System.out.println(
                "Tipo: "
                        + funcionario.getTipo()
        );

        if (!(funcionario instanceof Registravel)) {

            System.out.println(
                    "Esse funcionário não bate ponto."
            );

            return;
        }

        Registravel funcionarioComPonto =
                (Registravel) funcionario;

        List<RegistroHoras> registros =
                funcionarioComPonto.getRegistros();

        if (registros.isEmpty()) {

            System.out.println(
                    "Nenhum registro encontrado."
            );

            return;
        }

        System.out.println();

        for (RegistroHoras registro : registros) {

            System.out.println(registro);
        }
    }


    public static void removerFuncionario() {

        System.out.println(
                "\n===== REMOVER FUNCIONÁRIO ====="
        );

        int id = lerInteiro(
                "ID do funcionário: "
        );

        Funcionario funcionario =
                buscarFuncionario(id);

        if (funcionario == null) {

            throw new IllegalArgumentException(
                    "Funcionário não encontrado."
            );
        }

        funcionarios.remove(funcionario);

        System.out.println(
                "Funcionário "
                        + funcionario.getNome()
                        + " removido com sucesso!"
        );
    }


    public static int lerInteiro(
            String mensagem) {

        System.out.print(mensagem);

        int valor = scanner.nextInt();

        scanner.nextLine();

        return valor;
    }

    public static LocalDate lerData(
            String mensagem) {

        System.out.print(mensagem);

        String valor =
                scanner.nextLine();

        return LocalDate.parse(
                valor,
                formatoData
        );
    }

    public static LocalTime lerHora(
            String mensagem) {

        System.out.print(mensagem);

        String valor =
                scanner.nextLine();

        return LocalTime.parse(
                valor,
                formatoHora
        );
    }
}