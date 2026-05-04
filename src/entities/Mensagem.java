package entities;

public class Mensagem {
    private String nome;
    private String contato;
    private int motivo; // 1 = reclamação, 2 = sugestão
    private String texto;

    public Mensagem(String nome, String contato, int motivo, String texto) {
        this.nome = nome;
        this.contato = contato;
        this.motivo = motivo;
        this.texto = texto;
    }

    public String getNome() {
        return nome;
    }

    public String getContato() {
        return contato;
    }

    public int getMotivo() {
        return motivo;
    }

    public String getTexto() {
        return texto;
    }

    public String getMotivoDescricao() {
        return (motivo == 1) ? "Reclamação" : "Sugestão";
    }

    @Override
    public String toString() {
        return "\n--- Mensagem ---" + "\nNome: " + nome + "\nContato: " + contato + "\nMotivo: " + getMotivoDescricao() + "\nTexto: " + texto;
    }
}
