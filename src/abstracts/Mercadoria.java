package abstracts;

public abstract class Mercadoria {
    protected String descricao;
    protected double pesoKg;

    public Mercadoria(String descricao, double pesoKg){
        this.descricao = descricao;
        this.pesoKg = pesoKg;
    }

    public abstract boolean verificarSeguranca();

    @Override
    public String toString() {
        return "Mercadoria{" +
                "Carga='" + descricao + '\'' +
                ", Peso Kg=" + pesoKg +
                '}';
    }
}
