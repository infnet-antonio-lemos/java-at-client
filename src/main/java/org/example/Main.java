package org.example;

import org.example.client.MensalistaClient;

public class Main {
    public static void main(String[] args) {
        MensalistaClient client = new MensalistaClient("http://localhost:7000");
        String matricula = "A123";
        String nome = "João Silva";
        String cargo = "Analista";
        Double salario = 5000.0;
        try {
            // 1. Criar mensalista
            String createResponse = client.criarMensalista(matricula, nome, cargo, salario);
            System.out.println("Criado mensalista:");
            System.out.println(createResponse);

            // 2. Listar mensalistas
            String listResponse = client.listarMensalistas();
            System.out.println("\nLista de mensalistas:");
            System.out.println(listResponse);

            // 3. Buscar detalhes por matrícula
            String detailResponse = client.buscarMensalistaPorMatricula(matricula);
            System.out.println("\nDetalhes do mensalista matricula " + matricula + ":");
            System.out.println(detailResponse);
        } catch (Exception e) {
            System.out.println("Erro ao consumir API: " + e.getMessage());
        }
    }
}