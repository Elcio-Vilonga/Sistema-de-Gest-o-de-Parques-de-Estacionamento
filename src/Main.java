// Importação das classes do projeto
import Classes.Parques;
import Classes.Viaturas;

// Importação das bibliotecas nativas do Java necessárias para o código funcionar
import java.util.ArrayList;             // Para criar listas dinâmicas (arrays que crescem)
import java.util.InputMismatchException;// Para tratar erros quando o utilizador digita texto em vez de números
import java.util.Objects;               // Para usar métodos utilitários de comparação de objetos
import java.util.Scanner;               // Para ler dados inseridos no teclado

// Bibliotecas necessárias para ler e gravar ficheiros de texto em disco
import java.io.BufferedReader;          // Para ler um ficheiro linha a linha de forma eficiente
import java.io.BufferedWriter;          // Para gravar num ficheiro de forma eficiente
import java.io.File;                    // Para verificar se um ficheiro já existe
import java.io.FileReader;              // Para abrir um ficheiro para leitura
import java.io.FileWriter;              // Para abrir um ficheiro para escrita
import java.io.IOException;             // Para tratar erros de leitura/escrita sem crashar o programa

void main() {
    // Declaração de variáveis para as opções dos menus principal e secundários
    int op, op1;

    // Criação das listas em memória para guardar os parques e as viaturas
    ArrayList<Parques> parque = new ArrayList<>();
    ArrayList<Viaturas> viatura = new ArrayList<>();

    // Inicialização de UM único Scanner que será partilhado por todo o programa
    Scanner teclado = new Scanner(System.in);

    // Ao arrancar o programa, carrega tudo o que já estava gravado em ficheiro
    // (se for a primeira vez a correr o programa, os ficheiros ainda não existem
    // e os métodos simplesmente deixam as listas vazias, sem dar erro)
    carregarParques(parque);
    carregarViaturas(viatura);

    if (!parque.isEmpty() || !viatura.isEmpty()){
        System.out.println("Dados anteriores carregados com sucesso a partir dos ficheiros.");
    }

    // Loop principal do programa: mantém o menu ativo até a opção 6 (Sair) ser escolhida
    do {
        // Exibição do menu principal
        System.out.println("\n######## Sistema de Gestao de Parques de Estacionamento ########");
        System.out.println("1 - Registrar dados \t\t\t\t 2 - Atualizar dados");
        System.out.println("3 - Consultar dados \t\t\t\t 4 - Aplicar multas");
        System.out.println("5 - Pagamento do estacionamento \t 6 - Sair");

        // Chama o método seguro para ler inteiros, evitando que o programa crashe
        op = lerInteiro(teclado, "Opcao: ");

        // Estrutura de decisão baseada na opção escolhida pelo utilizador
        switch (op){
            case 1: // Menu de Registos
                System.out.println("1 - Registrar Parque \n2 - Registrar Viatura");
                op1 = lerInteiro(teclado, "Opcao: "); // Lê opção do submenu

                // Encaminha para o método correspondente
                if (op1 == 1) registrarParques(parque, teclado);
                else if (op1 == 2) registrarViatuar(parque, viatura, teclado);
                else System.out.println("Opcao invalida");

                esperarEnter(teclado); // Pausa a consola antes de voltar ao menu
                break;

            case 2: // Menu de Atualizações
                System.out.println("1 - Atualizar dados de um parque \n2 - Atualizar dados de uma viatura");
                op1 = lerInteiro(teclado, "Opcao: ");

                if (op1 == 1) atualizarParques(parque, teclado);
                else if (op1 == 2) atualizarViaturas(viatura, parque, teclado);
                else System.out.println("Opcao invalida");

                esperarEnter(teclado);
                break;

            case 3: // Menu de Consultas
                System.out.println("1 - Consultar dados de um parque \n2 - Consultar dados de uma viatura");
                op1 = lerInteiro(teclado, "Opcao: ");

                if (op1 == 1) consultarParques(parque, viatura);
                else if (op1 == 2) consultartViatura(viatura, parque);
                else System.out.println("Opcao invalida");

                esperarEnter(teclado);
                break;

            case 4: // Menu de Multas
                multas(viatura, teclado);
                esperarEnter(teclado);
                break;

            case 5: // Menu de Pagamentos e Saída
                pagarEstacionamento(viatura, parque, teclado);
                esperarEnter(teclado);
                break;

            case 6: // Opção de Sair
                System.out.println("Volte sempre!");
                esperarEnter(teclado);
                break;

            default: // Caso o utilizador insira um número fora do intervalo 1-6
                System.out.println("Opcao invalida");
        }

        // Depois de qualquer operação do menu (registar, atualizar, multar, pagar, etc.),
        // grava sempre o estado atual das duas listas em ficheiro. Assim, mesmo que o
        // programa seja fechado de forma inesperada, os dados mais recentes não se perdem.
        gravarParques(parque);
        gravarViaturas(viatura);

    } while (op != 6); // A repetição para quando op for 6
}

// ===================================================================================
// MÉTODOS AUXILIARES DE TRATAMENTO DE ERROS
// ===================================================================================

// Método que garante a leitura de um número inteiro sem crashar o sistema
public int lerInteiro(Scanner t, String mensagem) {
    while (true) { // Loop infinito que só quebra quando o return é acionado
        try {
            System.out.print(mensagem); // Mostra a mensagem passada por parâmetro (ex: "Opcao: ")
            int valor = t.nextInt();    // Tenta ler o número
            t.nextLine();               // Limpa o caractere 'Enter' (\n) que sobrou no buffer
            return valor;               // Se der certo, devolve o valor e sai do método
        } catch (InputMismatchException e) { // Se o utilizador digitar uma letra/símbolo:
            System.out.println("Erro: Insira apenas números inteiros válidos.");
            t.nextLine(); // Descarta o lixo (letras) do buffer para não causar loop infinito
        }
    }
}

// Método semelhante ao de cima, mas especializado para números com casas decimais (float)
public float lerFloat(Scanner t, String mensagem) {
    while (true) {
        try {
            System.out.print(mensagem);
            float valor = t.nextFloat();
            t.nextLine(); // Limpa o buffer do enter
            return valor;
        } catch (InputMismatchException e) {
            System.out.println("Erro: Insira apenas números válidos (ex: 1,5 ou 1.5 dependendo do sistema).");
            t.nextLine(); // Limpa o lixo inserido no scanner
        }
    }
}

// Método para pausar a execução até o utilizador carregar no Enter
public static void esperarEnter(Scanner t) {
    System.out.print("Pressione ENTER para continuar...");
    t.nextLine(); // Fica à espera de uma quebra de linha
}

// ===================================================================================
// PERSISTÊNCIA EM FICHEIRO (gravar e carregar dados em disco)
// ===================================================================================

// Nomes dos ficheiros de texto onde os dados são gravados, na mesma pasta do programa
public static final String FICHEIRO_PARQUES = "parques.txt";
public static final String FICHEIRO_VIATURAS = "viaturas.txt";

// Lê o ficheiro de parques (se existir) e preenche a lista em memória.
// Cada linha do ficheiro corresponde a um parque (ver Parques.daLinha()).
public void carregarParques(ArrayList<Parques> parque){
    File ficheiro = new File(FICHEIRO_PARQUES);

    if (!ficheiro.exists()) return; // Primeira vez a usar o programa: ainda não há ficheiro, nada a carregar

    try (BufferedReader leitor = new BufferedReader(new FileReader(ficheiro))) {
        String linha;
        while ((linha = leitor.readLine()) != null) {
            if (!linha.isBlank()) { // Ignora linhas vazias, caso existam
                try {
                    parque.add(Parques.daLinha(linha));
                } catch (Exception e) {
                    // Se uma linha estiver corrompida/mal formatada, avisa e ignora-a,
                    // em vez de deixar o programa todo crashar
                    System.out.println("Aviso: linha invalida ignorada no ficheiro de parques.");
                }
            }
        }
    } catch (IOException e) {
        System.out.println("Aviso: nao foi possivel ler o ficheiro de parques (" + e.getMessage() + ")");
    }
}

// Lê o ficheiro de viaturas (se existir) e preenche a lista em memória.
// Cada linha do ficheiro corresponde a uma viatura (ver Viaturas.daLinha()).
public void carregarViaturas(ArrayList<Viaturas> viatura){
    File ficheiro = new File(FICHEIRO_VIATURAS);

    if (!ficheiro.exists()) return; // Primeira vez a usar o programa: ainda não há ficheiro, nada a carregar

    try (BufferedReader leitor = new BufferedReader(new FileReader(ficheiro))) {
        String linha;
        while ((linha = leitor.readLine()) != null) {
            if (!linha.isBlank()) {
                try {
                    viatura.add(Viaturas.daLinha(linha));
                } catch (Exception e) {
                    System.out.println("Aviso: linha invalida ignorada no ficheiro de viaturas.");
                }
            }
        }
    } catch (IOException e) {
        System.out.println("Aviso: nao foi possivel ler o ficheiro de viaturas (" + e.getMessage() + ")");
    }
}

// Grava a lista de parques no ficheiro de texto, uma linha por parque.
// O ficheiro anterior é sempre substituído pelo estado atual da lista.
public void gravarParques(ArrayList<Parques> parque){
    try (BufferedWriter escritor = new BufferedWriter(new FileWriter(FICHEIRO_PARQUES))) {
        for (Parques p : parque) {
            escritor.write(p.paraLinha());
            escritor.newLine();
        }
    } catch (IOException e) {
        System.out.println("Aviso: nao foi possivel gravar o ficheiro de parques (" + e.getMessage() + ")");
    }
}

// Grava a lista de viaturas no ficheiro de texto, uma linha por viatura.
// O ficheiro anterior é sempre substituído pelo estado atual da lista.
public void gravarViaturas(ArrayList<Viaturas> viatura){
    try (BufferedWriter escritor = new BufferedWriter(new FileWriter(FICHEIRO_VIATURAS))) {
        for (Viaturas v : viatura) {
            escritor.write(v.paraLinha());
            escritor.newLine();
        }
    } catch (IOException e) {
        System.out.println("Aviso: nao foi possivel gravar o ficheiro de viaturas (" + e.getMessage() + ")");
    }
}

// ===================================================================================
// LÓGICA DE NEGÓCIO E OPERAÇÕES DO SISTEMA
// ===================================================================================

// Regista um novo parque no sistema
public void registrarParques(ArrayList<Parques> parque, Scanner t){
    String nome;
    float valorH, valorA;
    int i; // Variável de controle para continuar a registar

    do {
        nome = nomeParque(parque, t); // Pede o nome validando o formato

        // Loop para garantir que o valor da hora não é negativo ou zero
        do {
            valorH = lerFloat(t, "Insira o valor por hora: ");
            if(valorH <= 0) System.out.println("Valor inválido. Deve ser maior que 0.");
        } while (valorH <= 0);

        // Loop para garantir que o valor adicional não é negativo ou zero
        do {
            valorA = lerFloat(t, "Insira o valor da hora adicional: ");
            if(valorA <= 0) System.out.println("Valor inválido. Deve ser maior que 0.");
        } while (valorA <= 0);

        // Adiciona o novo parque instanciado à lista de parques
        parque.add(new Parques(nome, valorH, valorA));

        System.out.println("Continuar a regitrar: \n 1 - Sim \t 2 - Nao");
        i = lerInteiro(t, "Opcao: "); // Pergunta se quer inserir outro
    } while (i == 1);
}

// Regista a entrada de uma viatura num parque específico
public void registrarViatuar(ArrayList<Parques> parque, ArrayList<Viaturas> viatura, Scanner t){
    String matricula;
    int horaE, op, opM, cont = 0, n = 3, n1 = 3; // Contadores e limites de tentativas
    boolean valorR;

    // Verifica primeiro se existem parques com vagas disponíveis (entre 1 e 10 lugares)
    for (Parques parques : parque) {
        if (parques.contEspaco() > 0 && parques.contEspaco() <= 10) {
            cont++; // Conta quantos parques têm vaga
        }
    }

    // Se existir pelo menos um parque criado e com vagas
    if (!parque.isEmpty() && cont > 0){
        matricula = matricula(viatura, t); // Pede e valida a matrícula
        horaE = horaEntrada(t);            // Pede e valida a hora de entrada

        // Mostra a lista de parques com vagas disponíveis
        System.out.println("\n ID \t\t Nome do parque \t\t Espacos livres \t\t " +
                "Valor hora \t\t Valor hora adiocnal");
        for (int i = 0; i < parque.size(); i++){
            if (parque.get(i).contEspaco() > 0 && parque.get(i).contEspaco() <= 10){
                // Imprime os detalhes do parque (i+1 para mostrar ID começando em 1 e não em 0)
                System.out.println(" "+(i+1)+"\t\t\t   "+parque.get(i).getNome()
                        +"\t\t\t\t\t"+parque.get(i).contEspaco()
                        +"\t\t\t\t\t"+parque.get(i).getValorH()
                        +"\t\t\t\t\t"+parque.get(i).getValorA());
            }
        }

        op = lerInteiro(t, "Insira o ID do parque onde pretende estacionar: ");

        // Validação da escolha do parque
        do {
            cont = 0;
            op = op - 1; // Ajusta o ID visual (1, 2, 3) para o índice da lista (0, 1, 2)

            if (op >= parque.size() || op < 0){ // Se o parque não existir
                op = lerInteiro(t, "Parque nao existe. Tens ("+n+") tentativas. Escolha: ");
                n--; // Gasta uma tentativa
                if (n == 0) break; // Sai se esgotar as tentativas
            } else if (parque.get(op).contEspaco() > 0 && parque.get(op).contEspaco() <= 10){
                cont++; // Parque válido e com espaço
            } else { // Se o parque existir mas estiver cheio
                op = lerInteiro(t, "Parque sem espaco. Tens ("+n1+") tentativas. Escolha: ");
                n1--;
                if (n1 == 0) break;
            }
        } while (cont == 0); // Repete enquanto não escolher um parque válido

        if (cont > 0){ // Se encontrou um parque válido
            System.out.println("Espacos disponiveis:");
            parque.get(op).espacosDisponiveis(); // Mostra mapa de espaços do parque
            opM = lerInteiro(t, "Em qual espaco ira estacionar: ");

            // Tenta estacionar no espaço escolhido
            valorR = parque.get(op).estacionarCarro(matricula, opM);
            while (!valorR){ // Se o espaço já estiver ocupado (valorR == false)
                opM = lerInteiro(t, "Espaco ocupado ou invalido. Insira outro: ");
                valorR = parque.get(op).estacionarCarro(matricula, opM);
            }

            // Regista a viatura no sistema com todos os dados associados
            viatura.add(new Viaturas(matricula, horaE, op, opM));
            System.out.println("Carro estacionado com sucesso");
        } else {
            System.out.println("Operacao cancelada.");
        }
    } else {
        System.out.println("Nao tem parques disponiveis ou com vagas.");
    }
}

// Altera os valores cobrados por um parque
public void atualizarParques(ArrayList<Parques> parque, Scanner t){
    int id, op;
    float valor, valorA;

    if (!parque.isEmpty()){ // Se existem parques
        // Lista todos os parques e os seus valores atuais
        System.out.println("\n ID \t\t Nome do parque \t\t Valor hora \t\t Valor hora adiciona");
        for (int i = 0; i < parque.size(); i++){
            System.out.println(" "+(i+1)+"\t\t\t   "+parque.get(i).getNome()
                    +"\t\t\t\t"+parque.get(i).getValorH()
                    +"\t\t\t\t\t"+parque.get(i).getValorA());
        }

        id = lerInteiro(t, "Informe o ID do parque:") - 1; // Pede o ID e ajusta ao índice (0-based)

        // Valida se o ID pertence a um parque real na lista
        while (id < 0 || id >= parque.size()){
            id = lerInteiro(t, "ID invalido, digite outro: ") - 1;
        }

        // Submenu para escolher o que alterar
        System.out.println("1 - Valor hora \n2 - Valor adiconal \n3 - Cancelar");
        op = lerInteiro(t, "Opcao: ");

        while (op < 1 || op > 3){
            op = lerInteiro(t, "Opcao invalida. Digite novamente: ");
        }

        if (op == 1){ // Atualiza o valor hora
            valor = lerFloat(t, "Novo valor hora: ");
            parque.get(id).setValorH(valor);
            System.out.println("Dados atualizados com sucesso");
        } else if (op == 2) { // Atualiza o valor adicional
            valorA = lerFloat(t, "Novo valor adicional: ");
            parque.get(id).setValorA(valorA);
            System.out.println("Dados atualizados com sucesso");
        } else {
            System.out.println("Cancelado."); // Opção 3
        }
    } else {
        System.out.println("Nao existe parque registrado.");
    }
}

// Atualiza dados de uma viatura (ex: dar mais horas ou retirar do parque)
public void atualizarViaturas(ArrayList<Viaturas> viatura, ArrayList<Parques> parque, Scanner t){
    int id, op, adHora, cont = 0;

    if (!viatura.isEmpty()){
        // Conta quantas viaturas já terminaram a estadia (já têm hora de saída registada)
        for (Viaturas viaturas : viatura) {
            if (viaturas.getHoraS() > 0) cont++;
        }

        if (cont > 0){ // Se houver viaturas prontas para atualizar
            // Mostra apenas viaturas que já têm hora de saída
            System.out.println("\n ID \t\t Matricula \t\t Hora Entrada \t\t Hora Saida");
            for (int i = 0; i < viatura.size(); i++) {
                if (viatura.get(i).getHoraS() > 0)
                    System.out.println(" " + (i + 1) + "\t\t\t" + viatura.get(i).getMatricula()
                            + "\t\t\t\t" + viatura.get(i).getHoraE()
                            + "\t\t\t\t\t" + viatura.get(i).getHoraS());
            }

            id = lerInteiro(t, "Informe o ID da viatura: ") - 1;

            // Verifica se ID é válido E se a viatura tem hora de saída
            while (id < 0 || id >= viatura.size() || viatura.get(id).getHoraS() <= 0){
                id = lerInteiro(t, "ID invalido. Digite outro: ") - 1;
            }

            System.out.println("1 - Adicionar hora \n2 - Retirar Viatura \n3 - Cancelar");
            op = lerInteiro(t, "Opcao: ");

            while (op < 1 || op > 3){
                op = lerInteiro(t, "Opcao invalida: ");
            }

            if (op == 1){ // Adiciona horas extra
                do {
                    adHora = lerInteiro(t, "Insira a hora adicional: ");
                    if(adHora <= 0) System.out.println("Hora invalida.");
                } while (adHora <= 0);

                viatura.get(id).setHoraAD(adHora); // Regista horas extra no objeto da viatura
                System.out.println("Hora adicionada com sucesso");

            } else if (op == 2) { // Remove a viatura totalmente do sistema
                // Liberta a vaga no parque associado a esta viatura
                parque.get(viatura.get(id).getIdParque()).removerCarro(viatura.get(id).getMatricula());
                // Apaga a viatura da lista global
                viatura.remove(id);
                System.out.println("Viatura retirada com sucesso");
            }
        } else {
            System.out.println("Nao ha viaturas que efetuaram pagamento/hora de saida.");
        }
    } else {
        System.out.println("Nao exite viaturas registradas.");
    }
}

// Gera um relatório detalhado por parque (faturação, lotação, etc.)
public void consultarParques(ArrayList<Parques> parques, ArrayList<Viaturas> viaturas) {
    int cont, cont1, c, c1, c2 = 0;
    float totalFaturacao, percentualLotacao, multas;

    // Primeiro, conta (em c2) quantos parques têm viaturas que já saíram/pagaram
    for (Parques parse : parques) {
        cont = 0;
        for (Viaturas natural : viaturas) {
            if (Objects.equals(parse.getNome(), parques.get(natural.getIdParque()).getNome())
                    && natural.getHoraS() > 0) {
                cont++;
            }
        }
        if (cont > 0) c2++;
    }

    if (c2 > 0){ // Se existem dados para processar
        int i = 0;
        int[] idParques = new int[c2]; // Array para guardar apenas os IDs de parques válidos para relatório

        // Guarda os índices dos parques que possuem dados relevantes no array idParques
        for (int j = 0; j < parques.size(); j++) {
            cont1 = 0;
            for (Viaturas viatura : viaturas) {
                if (Objects.equals(parques.get(j).getNome(), parques.get(viatura.getIdParque()).getNome())
                        && viatura.getHoraS() > 0) {
                    cont1++;
                }
            }
            if (cont1 > 0 && i < c2){
                idParques[i] = j;
                i++;
            }
        }

        // Loop para gerar e imprimir o relatório para cada parque válido
        for (int j = 0; j < c2; j++){
            c = 0; c1 = 0; // c = carros multados, c1 = carros totais no parque
            multas = 0;
            totalFaturacao = 0;

            System.out.println("Nome do Parque:" + parques.get(idParques[j]).getNome());
            System.out.println("Lugares ocupados:");
            parques.get(idParques[j]).espacosOcupados();   // Imprime mapa de ocupados
            System.out.println();
            System.out.println("Lugares Disponiveis:");
            parques.get(idParques[j]).espacosDisponiveis(); // Imprime mapa de disponíveis

            // Cálculo financeiro
            for (Viaturas viaturas1 : viaturas){
                if (viaturas1.getIdParque() == idParques[j] && viaturas1.getMult() > 0 && viaturas1.getHoraS() > 0){
                    c++; // Conta mais um carro multado
                    // Calcula o valor a pagar com multa e acumula
                    multas += viaturas1.valorPagar(parques.get(idParques[j]).getValorH(),
                            viaturas1.getHoraAD());
                    totalFaturacao += multas;
                } else if (viaturas1.getIdParque() == idParques[j] && viaturas1.getMult() == 0 && viaturas1.getHoraS() > 0) {
                    // Calcula e acumula o valor normal (sem multa)
                    totalFaturacao += viaturas1.valorPagar(parques.get(idParques[j]).getValorH(),
                            viaturas1.getHoraAD());
                }
            }

            System.out.println("Quantidades de Viaturas Multadas:" + c);
            System.out.println("Faturacao por multas:" + multas);
            System.out.print("Viaturas no parque:");

            // Imprime as matrículas que estão neste parque específico
            for (Viaturas viaturas1 : viaturas) {
                if (viaturas1.getIdParque() == idParques[j]) {
                    System.out.print(viaturas1.getMatricula() + " ");
                    c1++;
                }
            }
            System.out.println();

            // Calcula a lotação (assumindo que o máximo é sempre 10 lugares)
            percentualLotacao = (float) (c1 * 100) / 10;
            System.out.println("Percentual de lotacao:" + percentualLotacao + "%");
            System.out.println("Faturacao total:" + totalFaturacao);
            System.out.println("------------------------");
        }

    } else {
        System.out.println("Nao tem dados suficientes para a consulta");
    }
}

// Consulta o histórico de viaturas que já saíram e efetuaram pagamento
public void consultartViatura(ArrayList<Viaturas> viaturas, ArrayList<Parques> parques){
    int cont = 0;
    float valor;

    // Verifica quantas viaturas já têm hora de saída
    for (Viaturas viatura : viaturas) {
        if (viatura.getHoraS() > 0) cont++;
    }

    if (!viaturas.isEmpty() && cont > 0){
        System.out.println("Matricula \t Hora de Entrada \t Hora de saida " +
                "\t Valor pago \t Nome do Parque \t Espaço \t Multado");

        // Itera sobre a lista de viaturas
        for (Viaturas viatura : viaturas) {
            // Re-calcula o valor pago (com base nos precos do parque onde o carro estava)
            valor = viatura.valorPagar(parques.get(viatura.getIdParque()).getValorH(),
                    parques.get(viatura.getIdParque()).getValorA());

            if (viatura.getHoraS() > 0) { // Se já saiu
                // Usa um operador condicional (ternário implícito) para imprimir "Sim" ou "Nao" nas multas
                String multado = viatura.getMult() > 0 ? "Sim" : "Nao";

                System.out.println(viatura.getMatricula() + "\t\t\t" + viatura.getHoraE() + "\t\t\t\t" +
                        viatura.getHoraS() + "\t\t\t\t" + valor + "\t\t\t" +
                        parques.get(viatura.getIdParque()).getNome() + "\t\t\t" +
                        viatura.getEspacoEscolhido() + "\t\t\t " + multado);
            }
        }
    } else {
        System.out.println("Nenhuma viatura solicitou o pagamento ainda");
    }
}

// Aplica uma multa a uma viatura usando a sua matrícula
public void multas(ArrayList<Viaturas> viatura, Scanner t){
    String matricula;
    int cont, n = 3, id = 0; // n controla o número de tentativas se falhar a digitação

    if (!viatura.isEmpty()){
        System.out.print("Insira a matricula da viatura a multar: ");
        matricula = t.nextLine().trim().toUpperCase(); // Limpa espaços extras e põe maiúsculas

        // Procura a matrícula informada na lista de viaturas ativas
        do {
            cont = 0;
            for (int i = 0; i < viatura.size(); i++){
                if (matricula.equals(viatura.get(i).getMatricula())){
                    cont++;
                    id = i; // Guarda a posição exata da viatura na lista
                }
            }
            if (cont == 0){ // Se não achou
                System.out.print("Matricula nao encontrada, ("+n+") tentativas restantes: ");
                matricula = t.nextLine().trim().toUpperCase();
                n--;
            }
        } while (cont == 0 && n > 0);

        if (cont > 0){ // Se a viatura foi localizada com sucesso
            System.out.println("1 - Multa por matricula \n2 - Multa por mal estacionamento");
            int tipoMulta = lerInteiro(t, "Opcao: ");

            while (tipoMulta < 1 || tipoMulta > 2){
                tipoMulta = lerInteiro(t, "Opcao invalida, escolha 1 ou 2: ");
            }

            viatura.get(id).setMul(tipoMulta); // Regista o tipo de multa no objeto da viatura
            System.out.println("Multa aplicada com sucesso");
        } else {
            System.out.println("Operacao cancelada. (Tentativas esgotadas)");
        }
    } else {
        System.out.println("Nao tem viaturas cadastradas");
    }
}

// Termina a estadia de uma viatura, estipula a hora de saída e mostra quanto pagar
public void pagarEstacionamento(ArrayList<Viaturas> viatura, ArrayList<Parques> parque, Scanner t){
    String matricula;
    int cont, contN = 3, id = 0, horaS;
    float valor;

    if (!parque.isEmpty() && !viatura.isEmpty()) {
        System.out.print("Digite a matricula do carro: ");
        matricula = t.nextLine().trim().toUpperCase();

        // Procura a matrícula para saber quem vai pagar
        do {
            cont = 0;
            for (int i = 0; i < viatura.size(); i++){
                if (matricula.equals(viatura.get(i).getMatricula())){
                    cont++;
                    id = i;
                    break; // Assim que acha, para a pesquisa otimizando tempo
                }
            }
            if (cont == 1) break; // Sai do do-while

            System.out.print("Matricula nao registada. ("+contN+") tentativas: ");
            matricula = t.nextLine().trim().toUpperCase();
            contN--;
        } while (contN > 0);

        if (contN == 0){
            System.out.println("Operacao cancelada.");
        } else if(viatura.get(id).getHoraS() == 0){ // Carro encontrado
            horaS = lerInteiro(t, "Digite a hora de saida: ");

            // Valida se a hora de saída faz sentido cronológico (deve ser posterior à entrada e menor que 24)
            while (horaS <= viatura.get(id).getHoraE() || horaS > 23){
                horaS = lerInteiro(t, "Hora invalida. Insira hora maior que a de entrada " +
                        "("+viatura.get(id).getHoraE()+") e menor que 24: ");
            }

            viatura.get(id).setHoraS(horaS); // Define a saída

            // Invoca a lógica de negócio do cálculo financeiro que vive na classe Viaturas
            valor = viatura.get(id).valorPagar(parque.get(viatura.get(id).getIdParque()).getValorH(),
                    parque.get(viatura.get(id).getIdParque()).getValorA());

            System.out.println("Total pagamento = " + valor); // Emite o recibo final
        }else {
            System.out.println("Essa viatura ja possui hora de saida");
        }
    } else {
        System.out.println("Nao existe viaturas ou parques registrados");
    }
}

// ===================================================================================
// MÉTODOS DE VALIDAÇÃO DE INPUT E FORMATAÇÃO
// ===================================================================================

// Exige que o utilizador insira uma matrícula e valida o formato exato dela
public String matricula(ArrayList<Viaturas> viatura, Scanner t){
    int op;
    String matricula;

    // Oferece dois formatos aceites em Portugal (antigo e novo)
    System.out.println("1 - XX-NN-NN-XX \t 2 - XXX-NN-NN");
    op = lerInteiro(t, "Escolha o formato da matricula: ");
    while (op != 1 && op != 2){
        op = lerInteiro(t, "Opcao invalida. Escolha 1 ou 2: ");
    }

    boolean valida = false; // Flag para controlar o ciclo do input
    do {
        System.out.print("Insira a matricula: ");
        matricula = t.nextLine().trim().toUpperCase(); // Obtém a string do utilizador

        // Verifica se a matrícula já existe no parque para impedir duplicações
        boolean existe = false;
        for (Viaturas v : viatura) {
            if (v.getMatricula().equals(matricula)) {
                existe = true;
                break;
            }
        }

        if (existe) {
            System.out.println("Essa matricula ja esta registada.");
            continue; // Pula as próximas linhas e volta a pedir a matrícula
        }

        // Validação rigorosa do tamanho e posição dos traços '-'
        try {
            if (op == 1 && matricula.length() == 11 && matricula.charAt(2) == '-' &&
                    matricula.charAt(5) == '-' && matricula.charAt(8) == '-' &&
                    (int) matricula.charAt(0) >= 65 && (int) matricula.charAt(0) <= 90 &&
                    (int) matricula.charAt(1) >= 65 && (int) matricula.charAt(1) <= 90 &&
                    (int) matricula.charAt(9) >= 65 && (int) matricula.charAt(9) <= 90 &&
                    (int) matricula.charAt(10) >= 65 && (int) matricula.charAt(10) <= 90 &&
                    (int) matricula.charAt(3) >= 48 && (int) matricula.charAt(3) <= 57 &&
                    (int) matricula.charAt(4) >= 48 && (int) matricula.charAt(4) <= 57 &&
                    (int) matricula.charAt(6) >= 48 && (int) matricula.charAt(6) <= 57 &&
                    (int) matricula.charAt(7) >= 48 && (int) matricula.charAt(7) <= 57){
                valida = true; // Formato 1 validado
            } else if (op == 2 && matricula.length() == 9 && matricula.charAt(3) == '-'
                    && matricula.charAt(6) == '-' && (int) matricula.charAt(0) >= 65 &&
                    (int) matricula.charAt(0) <= 90 && (int) matricula.charAt(1) >= 65 &&
                    (int) matricula.charAt(1) <= 90 && (int) matricula.charAt(2) >= 65 &&
                    (int) matricula.charAt(2) <= 90  && (int) matricula.charAt(4) >= 48 &&
                    (int) matricula.charAt(4) <= 57 && (int) matricula.charAt(5) >= 48 &&
                    (int) matricula.charAt(5) <= 57 && (int) matricula.charAt(7) >= 48 &&
                    (int) matricula.charAt(7) <= 57 && (int) matricula.charAt(8) >= 48 &&
                    (int) matricula.charAt(8) <= 57) {
                valida = true; // Formato 2 validado
            } else {
                System.out.println("Formato invalido!"); // Falhou as regras de traços ou tamanho
            }
        } catch (Exception e) {
            System.out.println("Formato invalido!"); // Evita que o charAt() de strings curtas quebre o programa
        }
    } while (!valida);

    return matricula; // Retorna a string final perfeita
}

// Exige uma hora válida para entrar num parque
public int horaEntrada(Scanner t){
    int horaE = lerInteiro(t, "Insira a hora de entrada: ");

    // Força o horário de funcionamento entre as 1h00 e as 20h00
    while (horaE <= 0 || horaE > 20){
        horaE = lerInteiro(t, "Hora invalida (1 a 20), digite outro valor: ");
    }
    return horaE;
}

// Exige e verifica regras rígidas na criação do nome do Parque
public String nomeParque(ArrayList<Parques> parque, Scanner t){
    String nome;
    boolean valido = false;

    do {
        System.out.print("Insira o nome do parque (Formato PXXX-Nome): ");
        nome = t.nextLine().trim().toUpperCase();

        // Valida se tem tamanho suficiente e se possui o P,numeros e letras nos lugares esperados/ e o Traço nos locais certos (ex: P001-Norte)
        if(nome.length() < 5 || nome.charAt(0) != 'P' || nome.charAt(4) != '-' ||
                (int) nome.charAt(1) < 48 || (int) nome.charAt(1) > 57 ||
                (int) nome.charAt(2) < 48 || (int) nome.charAt(2) > 57 ||
                (int) nome.charAt(3) < 48 || (int) nome.charAt(3) > 57 ||
                (int) nome.charAt(5) < 65 || (int) nome.charAt(5) > 90) {
            System.out.println("Formato invalido!");
            continue; // Repete o loop
        }

        // Valida se já existe um parque com exatamente este nome (Não permite duplicados)
        boolean existe = false;
        for (Parques p : parque) {
            if (p.getNome().equals(nome)) {
                existe = true;
                break;
            }
        }

        if(existe) {
            System.out.println("Ja existe um parque com esse nome!");
        } else {
            valido = true; // Passou em todas as validações
        }
    } while (!valido);

    return nome;
}
