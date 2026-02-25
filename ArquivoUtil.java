import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
 
public class ArquivoUtil {
 
    private static final String ARQUIVO = "events.data";
 
    public static void salvarEventos(ArrayList<Evento> eventos) {
 
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {
 
            for (Evento e : eventos) {
                writer.write(e.toFileString());
                writer.newLine();
            }
 
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo.");
        }
    }
 
    public static ArrayList<Evento> carregarEventos() {
 
        ArrayList<Evento> eventos = new ArrayList<>();
 
        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
 
            String linha;
 
            while ((linha = reader.readLine()) != null) {
 
                String[] partes = linha.split(";");
 
                Evento evento = new Evento(
                        partes[0],
                        partes[1],
                        Categoria.valueOf(partes[2]),
                        LocalDateTime.parse(partes[3]),
                        partes[4]
                );
 
                eventos.add(evento);
            }
 
        } catch (IOException e) {
            System.out.println("Arquivo ainda não existe.");
        }
 
        return eventos;
    }
}
