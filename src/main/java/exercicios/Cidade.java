package exercicios;

/**
 * Representa uma cidade de forma mutável.
 */
public class Cidade {
    private String nome;

    public Cidade() {
    }

    public Cidade(final String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(final String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Cidade[nome=" + nome + "]";
    }
}
