package Classes;                           // Define o pacote onde a classe está localizada

public class Parques {                     // Declaração da classe Parques

    private final String nome;             // Nome único do parque (imutável após criação)
    private final String[] espacos = new String[150]; // Array de 150 espaços de estacionamento
    private float valorH;                  // Valor por hora de estacionamento
    private float valorA;                  // Valor por hora adicional

    // Separadores usados ao gravar/ler os dados em ficheiro de texto
    private static final String SEP = ";";        // Separa os campos principais (nome, valores, espaços)
    private static final String SEP_ESPACOS = ","; // Separa cada espaço dentro da lista de espaços
    private static final String VAZIO = "_";       // Representa um espaço livre (em vez de null) no ficheiro

    // Construtor da classe: inicializa nome e valores
    public Parques(String nome, float valorH, float valorA){
        this.nome = nome;                  // Define nome do parque
        this.valorH = valorH;              // Define valor por hora
        this.valorA = valorA;              // Define valor adicional
    }

    // Métodos getters (acessam valores dos atributos)
    public String getNome(){return nome;}                  // Retorna nome do parque
    public float getValorA() {return valorA;}              // Retorna valor adicional
    public float getValorH() {return valorH;}              // Retorna valor por hora

    // Métodos setters (alteram valores mutáveis)
    public void setValorH(float valorH){this.valorH = valorH;} // Atualiza valor por hora
    public void setValorA(float valorA){this.valorA = valorA;} // Atualiza valor adicional

    // Conta espaços livres (máximo 10 usados para testes)
    public int contEspaco(){
        int vagasLivres = 10;              // Assume 10 vagas livres inicialmente
        for (int i = 0; i < 150; i++){     // Percorre todos os 150 espaços
            if (espacos[i] != null){       // Se espaço ocupado
                vagasLivres--;             // Diminui contador de vagas livres
            }
        }
        return vagasLivres;              // Retorna número de vagas livres
    }

    // Mostra espaços disponíveis
    public void espacosDisponiveis(){
        for (int i = 0; i < espacos.length; i++){ // Percorre todos os espaços
            if (espacos[i] == null){              // Se espaço está vazio
                System.out.print(i+" ");          // Mostra índice do espaço disponível
            }
        }
    }

    // Mostra espaços ocupados
    public void espacosOcupados(){
        for (int i = 0; i < espacos.length; i++){ // Percorre todos os espaços
            if (espacos[i] != null){              // Se espaço está ocupado
                System.out.print(i+" ");          // Mostra índice do espaço ocupado
            }
        }
    }

    // Estaciona carro em espaço específico
    public boolean estacionarCarro(String matricula, int numParque){
        if (espacos[numParque] == null){          // Se espaço está vazio
            espacos[numParque] = matricula;       // Registra matrícula no espaço
            return true;                          // Retorna sucesso
        }else {
            return false;                         // Retorna falha (espaço ocupado)
        }
    }

    // Remove carro do parque
    public void removerCarro (String matricula){
        for (int i = 0; i < espacos.length; i++){ // Percorre todos os espaços
            if (espacos[i] != null && espacos[i].equals(matricula)){ // Se espaço contém matrícula
                espacos[i] = null;                // Libera espaço
            }
        }
    }

    // ===================================================================================
    // PERSISTÊNCIA EM FICHEIRO
    // ===================================================================================

    // Converte os dados deste parque (incluindo o estado de todos os espaços) numa única
    // linha de texto, para gravar em ficheiro.
    // Formato: nome;valorH;valorA;espaco0,espaco1,espaco2,...,espaco149
    // Um espaço livre é representado por "_" (não pode ser deixado em branco, senão
    // perdíamos a posição ao separar a linha pela vírgula).
    public String paraLinha(){
        StringBuilder sb = new StringBuilder();
        sb.append(nome).append(SEP).append(valorH).append(SEP).append(valorA).append(SEP);

        for (int i = 0; i < espacos.length; i++){
            sb.append(espacos[i] == null ? VAZIO : espacos[i]); // "_" se livre, matrícula se ocupado
            if (i < espacos.length - 1) sb.append(SEP_ESPACOS);
        }

        return sb.toString();
    }

    // Cria um objeto Parques a partir de uma linha de texto lida do ficheiro.
    // Esta operação é o inverso exato de paraLinha().
    public static Parques daLinha(String linha){
        String[] partes = linha.split(SEP);

        String nome = partes[0];
        float valorH = Float.parseFloat(partes[1]);
        float valorA = Float.parseFloat(partes[2]);

        Parques p = new Parques(nome, valorH, valorA);

        // Repõe o estado de cada espaço (quem está estacionado em cada um), se existir essa informação
        if (partes.length > 3 && !partes[3].isEmpty()){
            String[] vagas = partes[3].split(SEP_ESPACOS);
            for (int i = 0; i < vagas.length && i < p.espacos.length; i++){
                if (!vagas[i].equals(VAZIO)){
                    p.espacos[i] = vagas[i]; // Acesso direto permitido: mesma classe (Parques)
                }
            }
        }

        return p;
    }
}
