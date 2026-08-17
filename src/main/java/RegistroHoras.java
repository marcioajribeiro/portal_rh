import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class RegistroHoras {
    private LocalDate data;
    private LocalTime entrada;
    private LocalTime saida;


    public RegistroHoras(LocalDate data, LocalTime entrada, LocalTime saida) {
        validarHoras(entrada,saida);

        this.data = data;
        this.entrada = entrada;
        this.saida = saida;
    }

    private void validarHoras(LocalTime entrada, LocalTime saida){

        LocalTime horarioMinimoEntrada = LocalTime.of(6,0);
        LocalTime horarioMaximoSaida = LocalTime.of(22,0);


        if(entrada.isBefore(horarioMinimoEntrada)){
            throw new IllegalArgumentException("O horário de entrada não " +
                    "pode ser antes das 06:00.");
        }

        if(saida.isAfter(horarioMaximoSaida)){
            throw new IllegalArgumentException("O horário de saida não " +
                    "pode ser depois das 26:00.");
        }

        if(saida.isBefore(entrada)){
            throw new IllegalArgumentException("O horário de saída deve ser posterior" +
                    " ao horário de entrada.");
        }
    }

    public double getHorasTrabalhadas(){
        long minutos = Duration.between(entrada,saida).toMinutes();

        minutos =- 60;

        return (double) minutos /60;
    }

    public double getHorasExtras(){
        double horasTrabalhadas = getHorasTrabalhadas();

        return Math.max(0,getHorasTrabalhadas()-8);
    }






}
