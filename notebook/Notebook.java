public final class Notebook {

    private final Processador processador;
    private final MemoriaRAM memoriaRAM;
    private final Armazenamento armazenamento;
    private final PlacaDeVideo placaDeVideo;
    private final SistemaOperacional sistemaOperacional;

    private Notebook(Builder builder) {
        this.processador = builder.processador;
        this.memoriaRAM = builder.memoriaRAM;
        this.armazenamento = builder.armazenamento;
        this.placaDeVideo = builder.placaDeVideo;
        this.sistemaOperacional = builder.sistemaOperacional;
    }

    @Override
    public String toString() {
        return "Notebook {" +
                "\n Processador: " + processador +
                "\n RAM: " + memoriaRAM +
                "\n Armazenamento: " + armazenamento +
                "\n Placa de Vídeo: " + placaDeVideo +
                "\n Sistema Operacional: " + sistemaOperacional +
                "\n}";
    }

    public static class Builder {

        private Processador processador;
        private MemoriaRAM memoriaRAM;
        private Armazenamento armazenamento;
        private PlacaDeVideo placaDeVideo;
        private SistemaOperacional sistemaOperacional;

        public Builder processador(Processador processador) {
            this.processador = processador;
            return this;
        }

        public Builder memoriaRAM(MemoriaRAM memoriaRAM) {
            this.memoriaRAM = memoriaRAM;
            return this;
        }

        public Builder armazenamento(Armazenamento armazenamento) {
            this.armazenamento = armazenamento;
            return this;
        }

        public Builder placaDeVideo(PlacaDeVideo placaDeVideo) {
            this.placaDeVideo = placaDeVideo;
            return this;
        }

        public Builder sistemaOperacional(SistemaOperacional sistemaOperacional) {
            this.sistemaOperacional = sistemaOperacional;
            return this;
        }

        public Notebook build() {
            if (processador == null || memoriaRAM == null || sistemaOperacional == null) {
                throw new IllegalStateException("Componentes obrigatórios não definidos!");
            }
            return new Notebook(this);
        }
    }
}