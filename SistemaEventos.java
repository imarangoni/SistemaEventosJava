import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
 
public class SistemaEventos {
 
    private ArrayList<Evento> eventos;
 
    public SistemaEventos() {
        eventos = new ArrayList<>();
    }
 
    public void adicionarEvento(Evento evento) {
        eventos.add(evento);
    }
 
    public ArrayList<Evento> getEventos() {
        return eventos;
    }
 
    public void listarEventos() {
        for (int i = 0; i < eventos.size(); i++) {
            System.out.println(i + " - " + eventos.get(i));
        }
    }
 
    public void ordenarPorHorario() {
        Collections.sort(eventos, Comparator.comparing(Evento::getHorario));
    }
 
    public void eventosOcorrendoAgora(String cidadeUsuario) {
        LocalDateTime agora = LocalDateTime.now();
 
        for (Evento e : eventos) {
            if (e.getEndereco().toLowerCase().contains(cidadeUsuario.toLowerCase())
                    && e.getHorario().isBefore(agora.plusHours(1))
                    && e.getHorario().isAfter(agora.minusHours(1))) {
 
                System.out.println("Ocorrendo agora: " + e.getNome());
            }
        }
    }
 
    public void eventosPassados() {
        LocalDateTime agora = LocalDateTime.now();
 
        for (Evento e : eventos) {
            if (e.getHorario().isBefore(agora)) {
                System.out.println("Já ocorreu: " + e.getNome());
            }
        }
    }
}
