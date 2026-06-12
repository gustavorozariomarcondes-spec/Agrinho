import java.util.Random;
import java.util.Scanner;

public class EcoAradoapp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n==================================================");
            System.out.println("                 EcoArado 🌾                      ");
            System.out.println("   Inovação e Sustentabilidade no Campo           ");
            System.out.println("==================================================");
            System.out.println("1 - Calculadora de Compostagem");
            System.out.println("2 - Previsão do Tempo (Simulador)");
            System.out.println("3 - Curiosidades Sustentáveis");
            System.out.println("4 - Jogar Desafio Eco-Campo");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    executarCalculadora(scanner);
                    break;
                case 2:
                    simularClima();
                    break;
                case 3:
                    mostrarCuriosidades();
                    break;
                case 4:
                    executarJogo(scanner);
                    break;
                case 5:
                    System.out.println("\nEncerrando o sistema EcoArado...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 5);

        System.out.println("\n==================================================");
        System.out.println("Projeto desenvolvido para o Concurso Agrinho 2026");
        System.out.println("Tema: Sustentabilidade");
        System.out.println("Desenvolvido por: GUSTAVO ROSÁRIO");
        System.out.println("==================================================");
        scanner.close();
    }

    private static void executarCalculadora(Scanner scanner) {
        System.out.println("\n--- 🍃 CALCULADORA DE COMPOSTAGEM ---");
        System.out.println("Selecione o Material Seco (Carbono):");
        System.out.println("1 - Serragem / Maravalha");
        System.out.println("2 - Folhas Secas / Palha");
        System.out.print("Opção: ");
        int seco = scanner.nextInt();

        System.out.println("\nSelecione o Material Úmido (Nitrogênio):");
        System.out.println("1 - Esterco Animal");
        System.out.println("2 - Restos de Alimentos / Hortaliças");
        System.out.print("Opção: ");
        int umido = scanner.nextInt();

        System.out.print("\nQuantidade de Material Úmido disponível (em kg): ");
        double qtdUmido = scanner.nextDouble();

        if (qtdUmido <= 0) {
            System.out.println("Quantidade inválida!");
            return;
        }

        double proporcao = 1.0;
        if (umido == 1) {
            proporcao = (seco == 1) ? 1.5 : 2.0;
        } else {
            proporcao = (seco == 1) ? 1.0 : 1.2;
        }

        double resultadoFinal = qtdUmido * proporcao;
        String nomeUmido = (umido == 1) ? "Esterco Animal" : "Restos de Alimentos";
        String nomeSeco = (seco == 1) ? "Serragem" : "Folhas Secas/Palha";

        System.out.println("\n--------------------------------------------------");
        System.out.println("📋 RECOMENDAÇÃO DE MISTURA:");
        System.out.printf("Para cada %.1f kg de %s, misture aproximadamente %.1f kg de %s para uma decomposição perfeita.%n", 
                qtdUmido, nomeUmido, resultadoFinal, nomeSeco);
        System.out.println("--------------------------------------------------");
    }

    private static void simularClima() {
        String[] climas = {
            "☀️ Ensolarado, 28°C. Ideal para o manejo da terra e revirar a compostagem.",
            "🌧️ Chuva Moderada, 22°C. Monitore o acúmulo de água nas valas de drenagem.",
            "⛅ Nublado, 19°C. Bom momento para fazer podas e aplicar compostos orgânicos."
        };
        Random random = new Random();
        int index = random.nextInt(climas.length);

        System.out.println("\n--- ☀️ TEMPO NO CAMPO (SIMULAÇÃO) ---");
        System.out.println("Condição atual: " + climas[index]);
        System.out.println("--------------------------------------------------");
    }

    private static void mostrarCuriosidades() {
        System.out.println("\n--- 💡 VOCÊ SABIA? ---");
        System.out.println("* Solo Vivo: Uma única colher de chá de solo saudável contém mais microrganismos benéficos do que pessoas no planeta.");
        System.out.println("* Economia Circular: A compostagem reduz em até 50% o volume de resíduos que iriam para aterros.");
        System.out.println("* Rotação de Culturas: Alternar milho com feijão devolve nitrogênio ao solo naturalmente.");
        System.out.println("--------------------------------------------------");
    }

    private static void ejecutarJogo(Scanner scanner) {
        System.out.println("\n--- 🎮 DESAFIO ECO-CAMPO ---");
        System.out.println("Onde devemos descartar as embalagens vazias de defensivos agrícolas após a tríplice lavagem?");
        System.out.println("1 - Lixo Comum");
        System.out.println("2 - Posto de Devolução / Destinação Correta");
        System.out.println("3 - Queimar no Pasto");
        System.out.println("4 - Enterrar perto do Rio");
        System.out.print("Sua resposta: ");
        int resposta = scanner.nextInt();

        System.out.println("\n--------------------------------------------------");
        if (resposta == 2) {
            System.out.println("✅ RESPOSTA CORRETA! A devolução protege o solo, a água e segue as normas ambientais.");
        } else {
            System.out.println("❌ RESPOSTA INCORRETA. Esse descarte polui a natureza e prejudica a saúde de todos no campo.");
        }
        System.out.println("--------------------------------------------------");
    }
}