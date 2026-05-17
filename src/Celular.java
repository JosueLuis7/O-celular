// Josue Luis Pimenta Alecrim
// 1261948087

public class Celular {

    public String marca;
    public String modelo;
    public int bateria; //— percentual de 0 a 100
    public boolean ligado;
    public double armazenamentoUsado; // — em GB
    public double armazenamentoTotal; // - em GB

    public Celular() {

    }

    public void ligar() {
        if (bateria > 0) {
            System.out.println("Aparelho inicializando.");
        }
    }

    public void desligar() {
        System.out.println("Aparelho desligando.");
    }

    public void carregarBateria(int percentual) {
        if (percentual <= 0) {
            System.out.println("Percentual inválido.");
            return;
        }
        int novoNivel = bateria + percentual;
        bateria = Math.min(novoNivel, 100);
        System.out.println("Bateria carregada. Nível atual: " + bateria + "%");
    }

    public void usarArmazenamento() {
        double armazanamentoDisponivel = armazenamentoTotal - armazenamentoUsado;
        if (armazenamentoUsado >= armazenamentoTotal) {
            System.out.println("Sem armazanamento na memoria.");
        } else {
            System.out.println(armazanamentoDisponivel + " de armazenamento disponivel.");
        }
    }

    public void exibirStatus() {
        System.out.println("Celular " + marca + " " + ligado + "\nBateria " + bateria + "\nArmazenamento " + armazenamentoUsado + " GB / " + armazenamentoTotal + " GB");
    }
}
