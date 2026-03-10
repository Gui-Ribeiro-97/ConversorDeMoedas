package com.seuprojeto.currencyconverter.app;

import com.seuprojeto.currencyconverter.model.CurrencyResponse;
import com.seuprojeto.currencyconverter.service.CurrencyService;
import com.seuprojeto.currencyconverter.service.CurrencyConverter;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CurrencyService service = new CurrencyService();
        CurrencyConverter converter = new CurrencyConverter();

        boolean running = true;

        while (running) {
            System.out.println("\n=== Conversor de Moedas ===");
            System.out.println("1. Converter de Dólar Americano (USD) para Real Brasileiro (BRL)");
            System.out.println("2. Converter de Real Brasileiro (BRL) para Dólar Americano (USD)");
            System.out.println("3. Converter de Peso Argentino (ARS) para Real Brasileiro (BRL)");
            System.out.println("4. Converter de Real Brasileiro (BRL) para Peso Argentino (ARS)");
            System.out.println("5. Converter de Peso Colombiano (COP) para Dólar Americano (USD)");
            System.out.println("6. Converter de Dólar Americano (USD) para Peso Colombiano (COP)");
            System.out.println("7. Converter de Peso Chileno (CLP) para Boliviano Boliviano (BOB)");
            System.out.println("8. Converter de Boliviano Boliviano (BOB) para Peso Chileno (CLP)");
            System.out.println("0. Sair do programa");
            System.out.print("Escolha uma opção: ");

            int option = scanner.nextInt();

            switch (option) {
                case 1 -> convert(service, converter, "USD", "BRL", scanner);
                case 2 -> convert(service, converter, "BRL", "USD", scanner);
                case 3 -> convert(service, converter, "ARS", "BRL", scanner);
                case 4 -> convert(service, converter, "BRL", "ARS", scanner);
                case 5 -> convert(service, converter, "COP", "USD", scanner);
                case 6 -> convert(service, converter, "USD", "COP", scanner);
                case 7 -> convert(service, converter, "CLP", "BOB", scanner);
                case 8 -> convert(service, converter, "BOB", "CLP", scanner);
                case 0 -> running = false;
                default -> System.out.println("Opção inválida!");
            }
        }
        System.out.println("Programa encerrado.");
    }

    private static void convert(CurrencyService service, CurrencyConverter converter, String from, String to, Scanner scanner) {
        try {
            System.out.print("Digite o valor em " + from + ": ");
            double amount = scanner.nextDouble();

            CurrencyResponse response = service.getRates(from);
            double result = converter.convert(amount, to, response);

            System.out.printf("%.2f %s = %.2f %s%n", amount, from, result, to);
        } catch (Exception e) {
            System.out.println("Erro ao converter: " + e.getMessage());
        }
    }
}
