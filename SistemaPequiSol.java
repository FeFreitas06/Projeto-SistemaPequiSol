import javax.swing.JOptionPane;
import java.util.ArrayList;

public class SistemaPequiSol {

    private static ArrayList<Satelite> catalogo = new ArrayList<>();

    public static void main(String[] args) {
        String opcao;

        while (true) {
            opcao = JOptionPane.showInputDialog(null,
                "MENU DO SISTEMA\n" +
                "Sistema Pequi-Sol — Catálogo de Satélites\n\n" +
                "1. Registrar novo satélite\n" +
                "2. Pesquisar por ID\n" +
                "3. Alterar status\n" +
                "4. Excluir\n" +
                "5. Listar todos\n" +
                "6. Sair\n\n" +
                "Escolha uma opção:",
                "Sistema Pequi-Sol", JOptionPane.PLAIN_MESSAGE);

            if (opcao == null) {
                continue;
            }

            try {
                int escolha = Integer.parseInt(opcao.trim());

                switch (escolha) {
                    case 1:
                        registrarSatelite();
                        break;
                    case 2:
                        pesquisarPorId();
                        break;
                    case 3:
                        alterarStatus();
                        break;
                    case 4:
                        excluirSatelite();
                        break;
                    case 5:
                        listarTodos();
                        break;
                    case 6:
                        JOptionPane.showMessageDialog(null,
                            "Encerrando o Sistema Pequi-Sol. Até logo!",
                            "Sistema Pequi-Sol", JOptionPane.INFORMATION_MESSAGE);
                        System.exit(0);
                        break;
                    default:
                        JOptionPane.showMessageDialog(null,
                            "Opção inválida. Digite um número entre 1 e 6.",
                            "Erro", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                    "Entrada inválida: digite um número.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void registrarSatelite() {
        String tipoStr = JOptionPane.showInputDialog(null,
            "Tipo de satélite:\n" +
            "1. CubeSat\n" +
            "2. Satélite de Comunicação\n" +
            "3. Satélite de Observação\n\n" +
            "Escolha o tipo:");

        if (tipoStr == null) return;

        int tipo;
        try {
            tipo = Integer.parseInt(tipoStr.trim());
            if (tipo < 1 || tipo > 3) {
                JOptionPane.showMessageDialog(null,
                    "Tipo inválido. Escolha 1, 2 ou 3.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "Entrada inválida: digite um número.",
                "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String idStr = JOptionPane.showInputDialog(null, "Informe o ID do satélite:");
            if (idStr == null) return;
            int id = Integer.parseInt(idStr.trim());

            if (buscarPorId(id) != null) {
                JOptionPane.showMessageDialog(null,
                    "Já existe um satélite cadastrado com o ID " + id + ". Cadastro não realizado.",
                    "ID Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String nome = JOptionPane.showInputDialog(null, "Informe o nome do satélite:");
            if (nome == null) return;

            String altStr = JOptionPane.showInputDialog(null, "Informe a altitude orbital (km):");
            if (altStr == null) return;
            double altitudeKm = Double.parseDouble(altStr.trim());
            if (altitudeKm <= 0) {
                throw new IllegalArgumentException("A altitude deve ser maior que zero.");
            }

            String statusInput = JOptionPane.showInputDialog(null,
                "Informe o status do satélite:\n(operacional / manutenção / desativado)");
            if (statusInput == null) return;
            String status = statusInput.trim().toLowerCase();
            if (!status.equals("operacional") && !status.equals("manutenção") && !status.equals("desativado")) {
                JOptionPane.showMessageDialog(null,
                    "Status inválido. Use: operacional, manutenção ou desativado.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Satelite satelite = null;

            if (tipo == 1) {
                String massaStr = JOptionPane.showInputDialog(null, "Informe a massa do CubeSat (kg):");
                if (massaStr == null) return;
                double massaKg = Double.parseDouble(massaStr.trim());
                if (massaKg <= 0) {
                    throw new IllegalArgumentException("A massa deve ser maior que zero.");
                }
                satelite = new CubeSat(id, nome, altitudeKm, status, massaKg);

            } else if (tipo == 2) {
                String bandaStr = JOptionPane.showInputDialog(null, "Informe a largura de banda (Mbps):");
                if (bandaStr == null) return;
                double larguraBanda = Double.parseDouble(bandaStr.trim());
                if (larguraBanda <= 0) {
                    throw new IllegalArgumentException("A largura de banda deve ser maior que zero.");
                }
                satelite = new SateliteComunicacao(id, nome, altitudeKm, status, larguraBanda);

            } else {
                String resolStr = JOptionPane.showInputDialog(null, "Informe a resolução dos sensores (metros):");
                if (resolStr == null) return;
                double resolucao = Double.parseDouble(resolStr.trim());
                if (resolucao <= 0) {
                    throw new IllegalArgumentException("A resolução deve ser maior que zero.");
                }
                satelite = new SateliteObservacao(id, nome, altitudeKm, status, resolucao);
            }

            catalogo.add(satelite);
            JOptionPane.showMessageDialog(null,
                "Satélite registrado com sucesso!\n\n" + satelite.toString(),
                "Sucesso", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "Entrada inválida: digite um número.",
                "Erro", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null,
                e.getMessage(),
                "Valor Inválido", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void pesquisarPorId() {
        String idStr = JOptionPane.showInputDialog(null, "Informe o ID do satélite:");
        if (idStr == null) return;

        try {
            int id = Integer.parseInt(idStr.trim());
            Satelite s = buscarPorId(id);

            if (s != null) {
                JOptionPane.showMessageDialog(null,
                    s.toString(),
                    "Satélite Encontrado", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null,
                    "Nenhum satélite encontrado com o ID " + id + ".",
                    "Não Encontrado", JOptionPane.WARNING_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "Entrada inválida: digite um número.",
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void alterarStatus() {
        String idStr = JOptionPane.showInputDialog(null, "Informe o ID do satélite:");
        if (idStr == null) return;

        try {
            int id = Integer.parseInt(idStr.trim());
            Satelite s = buscarPorId(id);

            if (s == null) {
                JOptionPane.showMessageDialog(null,
                    "Nenhum satélite encontrado com o ID " + id + ".",
                    "Não Encontrado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String novoStatus = JOptionPane.showInputDialog(null,
                "Status atual: " + s.getStatus() +
                "\n\nInforme o novo status:\n(operacional / manutenção / desativado)");
            if (novoStatus == null) return;

            novoStatus = novoStatus.trim().toLowerCase();
            if (!novoStatus.equals("operacional") && !novoStatus.equals("manutenção") && !novoStatus.equals("desativado")) {
                JOptionPane.showMessageDialog(null,
                    "Status inválido. Use: operacional, manutenção ou desativado.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            s.setStatus(novoStatus);
            JOptionPane.showMessageDialog(null,
                "Status atualizado com sucesso!\n\n" + s.toString(),
                "Sucesso", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "Entrada inválida: digite um número.",
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void excluirSatelite() {
        String idStr = JOptionPane.showInputDialog(null, "Informe o ID do satélite a ser excluído:");
        if (idStr == null) return;

        try {
            int id = Integer.parseInt(idStr.trim());
            Satelite s = buscarPorId(id);

            if (s == null) {
                JOptionPane.showMessageDialog(null,
                    "Nenhum satélite encontrado com o ID " + id + ".",
                    "Não Encontrado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            catalogo.remove(s);
            JOptionPane.showMessageDialog(null,
                "Satélite \"" + s.getNome() + "\" (ID: " + id + ") excluído com sucesso.",
                "Excluído", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "Entrada inválida: digite um número.",
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void listarTodos() {
        if (catalogo.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Nenhum satélite cadastrado.",
                "Lista de Satélites", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String lista = "";
        for (Satelite s : catalogo) {
            lista += s.toString() + "\n----------------------------------------\n";
        }

        JOptionPane.showMessageDialog(null,
            lista,
            "Lista de Satélites — " + catalogo.size() + " cadastrado(s)",
            JOptionPane.INFORMATION_MESSAGE);
    }

    private static Satelite buscarPorId(int id) {
        for (Satelite s : catalogo) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }
}
