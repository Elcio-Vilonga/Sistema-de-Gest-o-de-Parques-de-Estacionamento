package Classes;                          // Define o pacote onde a classe está localizada

public class Viaturas {                   // Declaração da classe Viaturas

    private final String matricula;       // A matrícula da viatura (imutável após criação)
    private final int horaE;              // Hora de entrada (imutável após criação)
    private int horaS, horaAD = 0;        // Hora de saída e horas adicionais (podem ser alteradas)
    private final int idParque;           // ID do parque onde a viatura está estacionada
    private final int espacoEscolhido;    // Número do espaço escolhido no parque
    private int mult = 0;                 // Tipo de multa aplicada (0 = sem multa, 1 ou 2 = multa)

    // Separador usado ao gravar/ler os dados em ficheiro de texto
    private static final String SEP = ";";

    // Construtor da classe: inicializa os atributos obrigatórios
    public Viaturas(String matricula, int horaE, int idParque, int espacoEscolhido){
        this.matricula = matricula;       // Define matrícula
        this.horaE = horaE;               // Define hora de entrada
        this.idParque = idParque;         // Define ID do parque
        this.espacoEscolhido = espacoEscolhido; // Define espaço escolhido
    }

    // Métodos getters (acessam valores dos atributos)
    public String getMatricula(){return matricula;}       // Retorna matrícula
    public int getHoraE(){return horaE;}                  // Retorna hora de entrada
    public int getHoraS(){return horaS;}                  // Retorna hora de saída
    public int getIdParque(){return idParque;}            // Retorna ID do parque
    public int getEspacoEscolhido(){return espacoEscolhido;} // Retorna espaço escolhido
    public int getHoraAD(){return horaAD;}                // Retorna horas adicionais
    public int getMult(){return mult;}                    // Retorna tipo de multa

    // Métodos setters (alteram valores dos atributos mutáveis)
    public void setMul(int mult){this.mult = mult;}       // Define tipo de multa
    public void setHoraAD(int horaAD){this.horaAD = horaAD;} // Define horas adicionais
    public void setHoraS(int horaS){this.horaS = horaS;}  // Define hora de saída

    // Método para calcular o valor a pagar pelo estacionamento
    public float valorPagar(float valorH, float valorAD){
        // Calcula valor base: (tempo estacionado * valor hora) + (horas adicionais * valor adicional)
        float v = (((horaS - horaE) * valorH)) + (horaAD * valorAD);

        // Caso tenha horas adicionais e sem multa
        if (horaAD > 0 && mult == 0){
            return v;

            // Caso tenha horas adicionais e multa tipo 1 (multiplica por 10)
        } else if (horaAD > 0 && mult == 1) {
            v = v * 10;
            return v;

            // Caso tenha horas adicionais e multa tipo 2 (multiplica por 2)
        } else if (horaAD > 0 && mult == 2) {
            v = v * 2;
            return v;

            // Caso não tenha horas adicionais e multa tipo 1
        } else if (horaAD == 0 && mult == 1) {
            v = (((horaS - horaE) * valorH)) * 10;
            return v;

            // Caso não tenha horas adicionais e multa tipo 2
        } else if (horaAD == 0 && mult == 2) {
            v = (((horaS - horaE) * valorH)) * 2;
            return v;

            // Caso padrão: sem multa e sem horas adicionais
        } else {
            v = (((horaS - horaE) * valorH));
            return v;
        }
    }

    // ===================================================================================
    // PERSISTÊNCIA EM FICHEIRO
    // ===================================================================================

    // Converte os dados desta viatura numa única linha de texto, para gravar em ficheiro.
    // Formato: matricula;horaE;horaS;horaAD;idParque;espacoEscolhido;mult
    public String paraLinha(){
        return matricula + SEP + horaE + SEP + horaS + SEP + horaAD + SEP
                + idParque + SEP + espacoEscolhido + SEP + mult;
    }

    // Cria um objeto Viaturas a partir de uma linha de texto lida do ficheiro.
    // Esta operação é o inverso exato de paraLinha().
    public static Viaturas daLinha(String linha){
        String[] p = linha.split(SEP);

        // Reconstrói primeiro os campos obrigatórios através do construtor normal
        Viaturas v = new Viaturas(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[4]), Integer.parseInt(p[5]));

        // Repõe os campos que só podem ser alterados depois de criado o objeto
        v.horaS = Integer.parseInt(p[2]);
        v.horaAD = Integer.parseInt(p[3]);
        v.mult = Integer.parseInt(p[6]);

        return v;
    }
}
