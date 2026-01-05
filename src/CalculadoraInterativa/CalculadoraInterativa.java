package CalculadoraInterativa;

import java.util.Scanner;

        public class CalculadoraInterativa {
            public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);
            int opcao;

            do {
                System.out.println("\n===== CALCULADORA =====");
                System.out.println("1 - Soma");
                System.out.println("2 - Subtração");
                System.out.println("3 - Multiplicação");
                System.out.println("4 - Divisão");
                System.out.println("5 - Potência");
                System.out.println("6 - Sair");
                System.out.print("Escolha uma opção: ");

                opcao = scanner.nextInt();

                switch (opcao) {
                    case 1:
                        soma(scanner);
                        break;

                    case 2:
                        subtracao(scanner);
                        break;

                    case 3:
                        System.out.print("Digite o primeiro número: ");
                        double m1 = scanner.nextDouble();

                        System.out.print("Digite o segundo número: ");
                        double m2 = scanner.nextDouble();

                        System.out.println("Resultado: " + (m1 * m2));
                        break;

                    case 4:
                        System.out.print("Digite o dividendo: ");
                        double d1 = scanner.nextDouble();

                        System.out.print("Digite o divisor: ");
                        double d2 = scanner.nextDouble();

                        if (d2 == 0) {
                            System.out.println("Erro: divisão por zero!");
                        } else {
                            double resultado = d1 / d2;
                            double resto = d1 % d2;

                            System.out.println("Resultado da divisão: " + resultado);
                            System.out.println("Resto da divisão: " + resto);
                        }
                        break;

                    case 5:
                        System.out.print("Digite a base: ");
                        double base = scanner.nextDouble();

                        System.out.print("Digite o expoente: ");
                        int expoente = scanner.nextInt();

                        double potencia = Math.pow(base, expoente);
                        System.out.println("Resultado: " + potencia);
                        break;

                    case 6:
                        System.out.println("Encerrando a calculadora...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } while (opcao != 6);

            scanner.close();
        }

        // ===== MÉTODO DE SOMA COM SUBMENU =====
        public static void soma(Scanner scanner) {
            System.out.print("Digite o primeiro número: ");
            double resultado = scanner.nextDouble();

            System.out.print("Digite o segundo número: ");
            resultado += scanner.nextDouble();

            int opcao;
            do {
                System.out.println("\nResultado atual: " + resultado);
                System.out.println("1 - Somar mais um número");
                System.out.println("2 - Voltar ao menu principal");
                System.out.print("Escolha: ");
                opcao = scanner.nextInt();

                if (opcao == 1) {
                    System.out.print("Digite o próximo número: ");
                    resultado += scanner.nextDouble();
                }

            } while (opcao != 2);
        }

        // ===== MÉTODO DE SUBTRAÇÃO COM SUBMENU =====
        public static void subtracao(Scanner scanner) {
            System.out.print("Digite o primeiro número: ");
            double resultado = scanner.nextDouble();

            System.out.print("Digite o segundo número: ");
            resultado -= scanner.nextDouble();

            int opcao;
            do {
                System.out.println("\nResultado atual: " + resultado);
                System.out.println("1 - Subtrair mais um número");
                System.out.println("2 - Voltar ao menu principal");
                System.out.print("Escolha: ");
                opcao = scanner.nextInt();

                if (opcao == 1) {
                    System.out.print("Digite o próximo número: ");
                    resultado -= scanner.nextDouble();
                }

            } while (opcao != 2);
        }
    }

