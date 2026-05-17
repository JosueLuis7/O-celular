// Josue Luis Pimenta Alecrim
// 1261948087

public class App {

    public static void main(String[] args) throws Exception {

        Celular celular = new Celular();
        celular.marca = "Sansung";
        celular.modelo = "S23";
        celular.bateria = 72;
        celular.ligado = true;
        celular.armazenamentoUsado = 122;
        celular.armazenamentoTotal = 512;

        celular.ligar();
        celular.desligar();
        celular.carregarBateria(20);
        celular.usarArmazenamento();
        celular.exibirStatus();
    }
}
