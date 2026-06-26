import java.time.LocalDate;

public class GestoreEventi {
    //ARRAY DI EVENTI
    private Evento[] array_eventi = new Evento[100];
    static  int arr_counter = 0;

    public void aggiungiEvento(Evento e){
        array_eventi[arr_counter] = e;
        arr_counter++;
    }

    //getter per array
    public Evento[] getArrayEventi(){
        return array_eventi;
    }

    //Metodo per la ricerca sulla data, ritorna un array di eventi
    public Evento[] cercaPerData(LocalDate data_r){
        //Creiamo un array che conterrà i risultati della ricerca
        Evento[] array_ricerca = new Evento[100];
        int c_ric_d = 0;
        for(int i=0; i< arr_counter; i++){
            if (array_eventi[i].getData().equals(data_r)){
                array_ricerca[c_ric_d] = array_eventi[i];
                c_ric_d++;
            }
        }
        return array_ricerca;
    }
    //Metodo per la ricerca sul tipo, ritorna un array di eventi
    public Evento[] cercaPerTipo(TipoEvento tipo_r){
        Evento[] arr_ric_tipo = new Evento[100];
        int c_ric_t = 0;
        for(int i=0; i< arr_counter; i++){
            if (array_eventi[i].getTipo() == tipo_r){
                arr_ric_tipo[c_ric_t] = array_eventi[i];
                c_ric_t++;
            }
        }
        return arr_ric_tipo;
    }
    //metoto per stampare tutto
    public void getAllInfo(Evento[] array){
        for(int i=0; i<arr_counter; i++){
            System.out.println(array_eventi[i].getCodice());
            System.out.println(array_eventi[i].getTipo());
            System.out.println(array_eventi[i].getData());
            System.out.println(array_eventi[i].formattaEvento());
            System.out.println(array_eventi[i].getNome());
        }
    }


}
