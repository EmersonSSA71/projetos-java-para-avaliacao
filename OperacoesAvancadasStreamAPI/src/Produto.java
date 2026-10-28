import java.util.Objects;

public class Produto {
    private final String nome;
    private final double preco;

        public Produto(String nome, double preco) {
            this.nome = nome;
            this.preco = preco;
        }

        public String getNome() { return nome; }
        public double getPreco() { return preco; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Produto produto = (Produto) o;
            return Double.compare(produto.preco, preco) == 0 &&
                    Objects.equals(nome, produto.nome);
        }

        @Override
        public int hashCode() {
            return Objects.hash(nome, preco);
        }

    @Override
    public String toString() {
        return "Produto: " + getNome() + " | Preço: R$ " + getPreco();
    }
}
