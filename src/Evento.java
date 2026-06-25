import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class Evento{
    private String nome;
    private LocalDate data;
    private TipoEvento tipo;
    private String codice; //forse è meglio farlo final



    //COSTRUTTORE
    public Evento(String nome, LocalDate data) throws RuntimeException{
        //CONTROLLO EXCEPTION SU NOME
        if(nome == null || nome.isEmpty()){
            throw new IllegalArgumentException("Inserire un nome valido");
        }else {
            this.nome = nome;
        }

        //CONTROLLO EXEPTION SU DATA
        if (data.isBefore(LocalDate.now())){
            throw new DateTimeException("Inserire data valida");
        }else{
            this.data = data;
        }

        this.codice = generaCodice();
    }
    //METODO PER GENERARE IL CODI
    private String generaCodice(){
        //FORMATTIAMO E CONVERTIAMO IN STRINGA LA DATA
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        String data_stringa = data.format(formatter);

        return "EVT" + data_stringa + (int)(Math.random() * (999-100)+100);
    }



}
