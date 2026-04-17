import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Escolha o processador:");
            System.out.println("1 - I3\n2 - I5\n3 - I7\n4 - Ryzen5\n5 - Ryzen7");
            int p = sc.nextInt();

            Processador proc = switch (p) {
                case 1 -> Processador.I3;
                case 2 -> Processador.I5;
                case 3 -> Processador.I7;
                case 4 -> Processador.RYZEN5;
                case 5 -> Processador.RYZEN7;
                default -> throw new IllegalArgumentException("Processador inválido");
            };

            System.out.println("Escolha a memória RAM:");
            System.out.println("1 - 8GB\n2 - 16GB\n3 - 32GB");
            int r = sc.nextInt();

            MemoriaRAM ram = switch (r) {
                case 1 -> MemoriaRAM.GB8;
                case 2 -> MemoriaRAM.GB16;
                case 3 -> MemoriaRAM.GB32;
                default -> throw new IllegalArgumentException("Memória RAM inválida");
            };

            System.out.println("Escolha o armazenamento:");
            System.out.println("1 - SSD256\n2 - SSD512\n3 - SSD1TB");
            int a = sc.nextInt();

            Armazenamento armazenamento = switch (a) {
                case 1 -> Armazenamento.SSD256;
                case 2 -> Armazenamento.SSD512;
                case 3 -> Armazenamento.SSD1TB;
                default -> throw new IllegalArgumentException("Armazenamento inválido");
            };

            System.out.println("Escolha a placa de vídeo:");
            System.out.println("1 - INTEGRADA\n2 - GTX1660\n3 - RTX3060\n4 - RTX4060");
            int v = sc.nextInt();

            PlacaDeVideo placa = switch (v) {
                case 1 -> PlacaDeVideo.INTEGRADA;
                case 2 -> PlacaDeVideo.GTX1660;
                case 3 -> PlacaDeVideo.RTX3060;
                case 4 -> PlacaDeVideo.RTX4060;
                default -> throw new IllegalArgumentException("Placa de vídeo inválida");
            };

            System.out.println("Escolha o sistema operacional:");
            System.out.println("1 - WINDOWS10\n2 - WINDOWS11\n3 - LINUX");
            int s = sc.nextInt();

            SistemaOperacional so = switch (s) {
                case 1 -> SistemaOperacional.WINDOWS10;
                case 2 -> SistemaOperacional.WINDOWS11;
                case 3 -> SistemaOperacional.LINUX;
                default -> throw new IllegalArgumentException("Sistema operacional inválido");
            };

            Notebook notebook = new Notebook.Builder()
                    .processador(proc)
                    .memoriaRAM(ram)
                    .armazenamento(armazenamento)
                    .placaDeVideo(placa)
                    .sistemaOperacional(so)
                    .build();

            System.out.println(notebook);
        }
    }
}