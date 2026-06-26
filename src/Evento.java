import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class Evento{
    private String nome;
    private LocalDate data;
    private TipoEvento tipo;
    private String codice; //forse è meglio farlo final



    //COSTRUTTORE
    public Evento(String nome, LocalDate data, TipoEvento tipo) throws RuntimeException{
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
        this.tipo = tipo;
        this.codice = generaCodice();
    }
    //METODO PER GENERARE IL CODI
    private String generaCodice(){
        //FORMATTIAMO E CONVERTIAMO IN STRINGA LA DATA
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        String data_stringa = data.format(formatter);

        return "EVT" + "-" + data_stringa + "-" + (int)(Math.random() * (999-100)+100);
    }

    public String formattaEvento(){
        nome = nome.trim();
        nome = nome.toLowerCase();
        boolean check = false;
        StringBuilder s = new StringBuilder(nome);
        for (int i=0; i<s.length(); i++){
            if((s.charAt(i) == ' ')){
                check = true;
            } else if (check  || i == 0){
                s.setCharAt(i, Character.toUpperCase(s.charAt(i)));
                check = false;
            }
        }
        //TRONCHIAMO IL NOME A 50, AGGIUNGIAMO ... E CONVERTIAMO IN STRINGA PER IL RETURN
        if (s.length() > 50){
            s.setLength(50);
            s.append("...");
        }
        nome = s.toString();

        return nome;
    }

    //Creiamo un getter per la data (da usare nella ricerca per data)
    public LocalDate getData(){
        return data;
    }
    //Creiamo un getter per il tipo (da usare nella ricerca)
    public TipoEvento getTipo(){
        return tipo;
    }

    //test
    public String getCodice(){
        return codice;
    }
    public String getNome(){
        return nome;
    }
}
