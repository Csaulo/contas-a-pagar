package Principal;

import javax.swing.JOptionPane;
import java.time.LocalDate;

public class Main {

    static final int TAM = 100;
    static String[] beneficiarios = new String[TAM];
    static String[] documentos = new String[TAM];
    static String[] descricoes = new String[TAM];
    static double[] valores = new double[TAM];
    static LocalDate[] vencimentos = new LocalDate[TAM];
    static int quantidade = 0;
    static double[] saldoDevedor = new double[TAM];
    static boolean[] pagas = new boolean[TAM];

    public static void main(String[] args) {

        int opcao = 0;

        do {
            String input = JOptionPane.showInputDialog(
                    "=== CONTAS A PAGAR ===\n\n"
                    + "1. Cadastrar Despesa\n"
                    + "2. Listar Despesas\n"
                    + "3. Sair\n"
                    + "4. Dar baixa em despesa\n"
                    + "5. Excluir despesa\n"
                    + "6. Resumo financeiro\n"
                    + "7. Pesquisar despesa\n\n"
                    + "Digite a opção desejada:"
            );

            if (input == null) {
                break;
            }

            input = input.trim();

            try {
                opcao = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Opção inválida! Digite um número de 1 a 7.");
                continue;
            }

            if (opcao < 1 || opcao > 7) {
                JOptionPane.showMessageDialog(null,
                        "Opção inválida! Escolha uma opção de 1 a 7.");
                continue;
            }

            switch (opcao) {
                case 1:
                    cadastrarConta();
                    break;
                case 2:
                    listarContas();
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Encerrando o sistema...");
                    break;
                case 4:
                    darBaixa();
                    break;
                case 5:
                    excluirConta();
                    break;
                case 6:
                    resumoFinanceiro();
                    break;
                case 7:
                    pesquisarConta();
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }

        } while (opcao != 3);
    }

    static int localizarConta(String documento) {
        for (int i = 0; i < quantidade; i++) {
            if (documentos[i].equals(documento)) {
                return i;
            }
        }
        return -1;
    }

    static void cadastrarConta() {

        if (quantidade == TAM) {
            JOptionPane.showMessageDialog(null, "Limite de contas atingido!");
            return;
        }

        String documento = JOptionPane.showInputDialog(
                "Digite o documento da conta:");

        if (documento == null) {
            return;
        }

        documento = documento.trim();

        if (!validarTexto(documento)) {
            JOptionPane.showMessageDialog(null, "Documento inválido!");
            return;
        }

        if (localizarConta(documento) != -1) {
            JOptionPane.showMessageDialog(null, "Documento já cadastrado!");
            return;
        }

        String descricao = JOptionPane.showInputDialog(
                "Digite a descrição da conta:");

        if (descricao == null) {
            return;
        }
        descricao = descricao.trim();

        if (!validarTexto(descricao)) {
            JOptionPane.showMessageDialog(null, "Descrição inválida!");
            return;
        }

        String beneficiario = JOptionPane.showInputDialog(
                "Digite o beneficiário:");

        if (beneficiario == null) {
            return;
        }
        beneficiario = beneficiario.trim();
        if (!validarTexto(beneficiario)) {
            JOptionPane.showMessageDialog(null, "Beneficiário inválido!");
            return;
        }

        String entradaValor = JOptionPane.showInputDialog(
                "Digite o valor da conta:");

        if (entradaValor == null) {
            return;
        }

        if (!validarValor(entradaValor)) {
            JOptionPane.showMessageDialog(null, "Valor inválido!");
            return;
        }

        double valor = Double.parseDouble(entradaValor);

        String entradaData = JOptionPane.showInputDialog(
                "Digite o vencimento (AAAA-MM-DD):");

        if (entradaData == null) {
            return;
        }

        if (!validarData(entradaData)) {
            JOptionPane.showMessageDialog(null, "Data inválida!");
            return;
        }

        LocalDate vencimento = LocalDate.parse(entradaData);

        documentos[quantidade] = documento;
        descricoes[quantidade] = descricao;
        beneficiarios[quantidade] = beneficiario;
        valores[quantidade] = valor;
        vencimentos[quantidade] = vencimento;
        saldoDevedor[quantidade] = valor;
        pagas[quantidade] = false;

        quantidade++;

        JOptionPane.showMessageDialog(null, "Conta cadastrada com sucesso!");
    }

    static void listarContas() {

        if (quantidade == 0) {
            JOptionPane.showMessageDialog(null, "Nenhuma despesa cadastrada!");
            return;
        }

        String mensagem = "";

        for (int i = 0; i < quantidade; i++) {

            String situacao = obterSituacao(i);

            mensagem += "Documento: " + documentos[i]
                    + "\nBeneficiário: " + beneficiarios[i]
                    + "\nDescrição: " + descricoes[i]
                    + "\nValor original: R$ " + valores[i]
                    + "\nValor pago: R$ " + (valores[i] - saldoDevedor[i])
                    + "\nSaldo devedor: R$ " + saldoDevedor[i]
                    + "\nVencimento: " + vencimentos[i]
                    + "\nSituação: " + situacao
                    + "\n-------------------------\n";
        }

        JOptionPane.showMessageDialog(null, mensagem);
    }

    static void darBaixa() {

        String documento = JOptionPane.showInputDialog(
                "Digite o documento da despesa:");

        if (documento == null) {
            return;
        }

        int posicao = localizarConta(documento);

        if (posicao == -1) {
            JOptionPane.showMessageDialog(null, "Despesa não encontrada!");
            return;
        }

        if (pagas[posicao]) {
            JOptionPane.showMessageDialog(null,
                    "Essa despesa já está totalmente paga!");
            return;
        }

        JOptionPane.showMessageDialog(null,
                "Beneficiário: " + beneficiarios[posicao]
                + "\nDescrição: " + descricoes[posicao]
                + "\nValor original: R$ " + valores[posicao]
                + "\nSaldo devedor: R$ " + saldoDevedor[posicao]);

        String entradaPagamento = JOptionPane.showInputDialog(
                "Digite o valor que deseja pagar:");

        if (entradaPagamento == null) {
            return;
        }

        if (!validarValor(entradaPagamento)) {
            JOptionPane.showMessageDialog(null, "Valor inválido!");
            return;
        }

        double pagamento = Double.parseDouble(entradaPagamento);
        if (pagamento <= 0) {
            JOptionPane.showMessageDialog(null,
                    "O pagamento deve ser maior que zero!");
            return;
        }

        if (pagamento > saldoDevedor[posicao]) {
            JOptionPane.showMessageDialog(null,
                    "O pagamento não pode ultrapassar o saldo devedor!");
            return;
        }

        saldoDevedor[posicao] -= pagamento;

        if (saldoDevedor[posicao] < 0.01) {
            saldoDevedor[posicao] = 0;
            pagas[posicao] = true;
        }

        JOptionPane.showMessageDialog(null,
                "Pagamento registrado com sucesso!"
                + "\nValor pago: R$ " + pagamento
                + "\nSaldo restante: R$ " + saldoDevedor[posicao]
                + "\nSituação: " + obterSituacao(posicao));
    }

    static void excluirConta() {

        String documento = JOptionPane.showInputDialog(
                "Digite o documento que deseja excluir:");

        if (documento == null) {
            return;
        }

        int posicao = localizarConta(documento);

        if (posicao == -1) {
            JOptionPane.showMessageDialog(null, "Conta não encontrada!");
            return;
        }

        JOptionPane.showMessageDialog(null,
                "Documento: " + documentos[posicao]
                + "\nDescrição: " + descricoes[posicao]
                + "\nBeneficiário: " + beneficiarios[posicao]
                + "\nValor: R$ " + valores[posicao]
                + "\nSaldo devedor: R$ " + saldoDevedor[posicao]
                + "\nVencimento: " + vencimentos[posicao]);

        int resposta = JOptionPane.showConfirmDialog(
                null,
                "Deseja realmente excluir esta conta?",
                "Confirmação",
                JOptionPane.YES_NO_CANCEL_OPTION);

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        for (int i = posicao; i < quantidade - 1; i++) {
            documentos[i] = documentos[i + 1];
            descricoes[i] = descricoes[i + 1];
            beneficiarios[i] = beneficiarios[i + 1];
            valores[i] = valores[i + 1];
            vencimentos[i] = vencimentos[i + 1];
            saldoDevedor[i] = saldoDevedor[i + 1];
            pagas[i] = pagas[i + 1];
        }

        quantidade--;

        JOptionPane.showMessageDialog(null,
                "Conta excluída com sucesso!");
    }

    static void resumoFinanceiro() {

        int totalPagas = 0;
        int totalPendentes = 0;
        int totalVencidas = 0;

        double valorTotal = 0;
        double valorPago = 0;
        double valorVencido = 0;
        double valorPendente = 0;
        double totalEmAberto = 0;

        for (int i = 0; i < quantidade; i++) {

            valorTotal += valores[i];
            valorPago += valores[i] - saldoDevedor[i];

            if (pagas[i]) {
                totalPagas++;

            } else if (vencimentos[i].isBefore(LocalDate.now())) {
                totalVencidas++;
                valorVencido += saldoDevedor[i];

            } else {
                totalPendentes++;
                valorPendente += saldoDevedor[i];
            }

            totalEmAberto += saldoDevedor[i];
        }

        String mensagem = "=== RESUMO FINANCEIRO ===\n\n"
                + "Total de despesas: " + quantidade
                + "\nDespesas pagas: " + totalPagas
                + "\nDespesas pendentes: " + totalPendentes
                + "\nDespesas vencidas: " + totalVencidas
                + "\nValor em aberto: R$ " + totalEmAberto
                + "\n\n=== VALORES FINANCEIROS ==="
                + "\nValor total cadastrado: R$ " + valorTotal
                + "\nValor já pago: R$ " + valorPago
                + "\nValor vencido: R$ " + valorVencido
                + "\nValor pendente: R$ " + valorPendente;

        JOptionPane.showMessageDialog(null, mensagem);
    }

    static void pesquisarConta() {

        if (quantidade == 0) {
            JOptionPane.showMessageDialog(null,
                    "Nenhuma despesa cadastrada!");
            return;
        }

        String opcaoPesquisa = JOptionPane.showInputDialog(
                "=== PESQUISAR DESPESA ===\n\n"
                + "1. Pesquisar por documento\n"
                + "2. Pesquisar por beneficiário\n"
                + "Digite a opção:");

        if (opcaoPesquisa == null) {
            return;
        }

        switch (opcaoPesquisa) {
            case "1":
                pesquisarPorDocumento();
                break;
            case "2":
                pesquisarPorBeneficiario();
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opção inválida!");
        }
    }

    static void pesquisarPorDocumento() {

        String documento = JOptionPane.showInputDialog(
                "Digite o documento da despesa:");

        if (documento == null) {
            return;
        }

        int posicao = localizarConta(documento);

        if (posicao == -1) {
            JOptionPane.showMessageDialog(null,
                    "Despesa não encontrada!");
            return;
        }

        mostrarDespesa(posicao);
    }

    static void pesquisarPorBeneficiario() {

        String nome = JOptionPane.showInputDialog(
                "Digite o nome do beneficiário:");

        if (nome == null) {
            return;
        }

        String mensagem = "";
        int encontrados = 0;

        for (int i = 0; i < quantidade; i++) {

            if (beneficiarios[i].equalsIgnoreCase(nome.trim())) {

                mensagem += "\nDocumento: " + documentos[i]
                        + "\nBeneficiário: " + beneficiarios[i]
                        + "\nDescrição: " + descricoes[i]
                        + "\nValor: R$ " + valores[i]
                        + "\nSaldo devedor: R$ " + saldoDevedor[i]
                        + "\nVencimento: " + vencimentos[i]
                        + "\nSituação: " + obterSituacao(i)
                        + "\n-------------------------\n";

                encontrados++;
            }
        }

        if (encontrados == 0) {
            JOptionPane.showMessageDialog(null,
                    "Nenhuma despesa encontrada!");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Despesas encontradas: " + encontrados
                    + "\n" + mensagem);
        }
    }

    static void mostrarDespesa(int posicao) {

        String mensagem = "Documento: " + documentos[posicao]
                + "\nBeneficiário: " + beneficiarios[posicao]
                + "\nDescrição: " + descricoes[posicao]
                + "\nValor original: R$ " + valores[posicao]
                + "\nValor pago: R$ "
                + (valores[posicao] - saldoDevedor[posicao])
                + "\nSaldo devedor: R$ " + saldoDevedor[posicao]
                + "\nVencimento: " + vencimentos[posicao]
                + "\nSituação: " + obterSituacao(posicao);

        JOptionPane.showMessageDialog(null, mensagem);
    }

    static String obterSituacao(int posicao) {

        if (pagas[posicao]) {
            return "Paga";
        }

        if (vencimentos[posicao].isBefore(LocalDate.now())) {
            return "Vencida";
        }

        if (saldoDevedor[posicao] < valores[posicao]) {
            return "Pagamento parcial";
        }

        return "Pendente";
    }

    static boolean validarValor(String entrada) {

        if (entrada == null || entrada.trim().isEmpty()) {
            return false;
        }

        try {
            double valor = Double.parseDouble(entrada);
            return valor > 0 && Double.isFinite(valor);

        } catch (NumberFormatException e) {
            return false;
        }
    }

    static boolean validarData(String entrada) {

        if (entrada == null || entrada.length() != 10) {
            return false;
        }

        if (entrada.charAt(4) != '-' || entrada.charAt(7) != '-') {
            return false;
        }

        for (int i = 0; i < entrada.length(); i++) {
            char c = entrada.charAt(i);

            if (i != 4 && i != 7) {
                if (c < '0' || c > '9') {
                    return false;
                }
            }
        }

        try {
            LocalDate.parse(entrada);
            return true;
        } catch (java.time.format.DateTimeParseException e) {
            return false;
        }
    }

    static boolean validarInteiro(String entrada) {

        if (entrada == null || entrada.isEmpty()) {
            return false;
        }

        for (int i = 0; i < entrada.length(); i++) {
            char c = entrada.charAt(i);

            if (c < '0' || c > '9') {
                return false;
            }
        }

        try {
            Integer.parseInt(entrada);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    static boolean validarSN(String entrada) {

        if (entrada == null || entrada.isEmpty()) {
            return false;
        }

        return entrada.equalsIgnoreCase("S")
                || entrada.equalsIgnoreCase("N");
    }

    static boolean validarTexto(String entrada) {

        if (entrada == null || entrada.trim().isEmpty()) {
            return false;
        }

        return true;
    }
}
