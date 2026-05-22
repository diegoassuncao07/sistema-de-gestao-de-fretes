import model.Eletronico;
import model.Perecivel;
import service.Porto;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Eletronico eletronico1 = new Eletronico("Celular", 1.5);
        Perecivel perecivel1 = new Perecivel("Tomate", 0.150);
        Porto porto = new Porto();

        porto.adicionarCarga(eletronico1);
        porto.adicionarCarga(perecivel1);
        porto.gerarRelatorio();
    }
}