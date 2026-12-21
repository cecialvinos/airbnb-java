// Classe abstrata: não dá para criar um "Usuario" puro
public abstract class Usuario {
    private String nome;

    // Construtor sem parâmetros
    public Usuario() {
    }

    // Construtor com parâmetros
    public Usuario(String nome) {
        setNome(nome);
    }

    public String getNome() {
        return nome;
    }

    // Validação: o nome não pode ser vazio
    public void setNome(String nome) {
        if (!nome.isEmpty()) {
            this.nome = nome;
        }
    }
}
