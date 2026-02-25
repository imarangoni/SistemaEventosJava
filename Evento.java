import java.time.LocalDateTime;
import java.util.ArrayList;
 
public class Evento {
 
    private String nome;
    private String endereco;
    private Categoria categoria;
    private LocalDateTime horario;
    private String descricao;
    private ArrayList<String> participantes;
 
    public Evento(String nome, String endereco, Categoria categoria,
                  LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
        this.participantes = new ArrayList<>();
    }
 
    public String getNome() {
        return nome;
    }
 
    public String getEndereco() {
        return endereco;
    }
 
    public LocalDateTime getHorario() {
        return horario;
    }
 
    public Categoria getCategoria() {
        return categoria;
    }
 
    public void adicionarParticipante(String nomeUsuario) {
        participantes.add(nomeUsuario);
    }
 
    public void removerParticipante(String nomeUsuario) {
        participantes.remove(nomeUsuario);
    }
 
    @Override
    public String toString() {
        return nome + " | " + categoria + " | " + horario;
    }
 
    public String toFileString() {
        return nome + ";" + endereco + ";" + categoria + ";" +
                horario + ";" + descricao;
    }
}
