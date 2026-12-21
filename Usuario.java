// Classe abstrata: não dá para criar um "Usuario" puro
public abstract class Usuario {
    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
