import java.time.DateTimeException;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args){
        Evento evento_1 = new Evento(" Sagra della carne ", LocalDate.of(2056, 01, 29), TipoEvento.CONCERTO);
        try {
            Evento evento_2 = new Evento("", LocalDate.of(2056, 01, 29), TipoEvento.CONCERTO);
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
        }
        try {
            Evento evento_3 = new Evento("cipolla in festa   ", LocalDate.of(2006, 01, 29), TipoEvento.CONFERENZA);
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
        }
        Evento evento_4 = new Evento(" sAGRA dELLA cIPOLLA", LocalDate.of(2056, 01, 02), TipoEvento.WORKSHOP);
        Evento evento_5 = new Evento(" Sagra della carne ", LocalDate.of(2056, 01, 03), TipoEvento.CONCERTO);

        GestoreEventi gestore_1 = new GestoreEventi();

        gestore_1.aggiungiEvento(evento_1);
        gestore_1.aggiungiEvento(evento_4);
        gestore_1.aggiungiEvento(evento_5);

        gestore_1.getAllInfo(gestore_1.getArrayEventi());

        Evento[] array_ricerca = new Evento[100];
        //RICERCA PER DATA
        array_ricerca = gestore_1.cercaPerData(LocalDate.of(2056,01, 29));
        gestore_1.getAllInfo(array_ricerca);

        //RICERCA PER TIPO
        array_ricerca = gestore_1.cercaPerTipo(TipoEvento.CONCERTO);
        gestore_1.getAllInfo(array_ricerca);

    }
}
