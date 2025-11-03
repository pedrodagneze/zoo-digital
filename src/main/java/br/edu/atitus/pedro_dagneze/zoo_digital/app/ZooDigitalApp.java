package br.edu.atitus.pedro_dagneze.zoo_digital.app;

import br.edu.atitus.pedro_dagneze.zoo_digital.animais.*;
import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ZooDigitalApp {

    private static List<Animal> listaAnimais = new ArrayList<>();

    private static Scanner scanner = new Scanner(System.in);
    
    private static List<Animal> zoo = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("--- BEM-VINDO AO ZOO DIGITAL CLI ---");
        inicializarAnimais();
        
        menuPrincipal();
    }
    
   
    private static void inicializarAnimais() {
        Leao leao = new Leao("Simba", 5, "Dourada");
        Baleia baleia = new Baleia("Jubarte", 12, "Preta e Branca");

        Gaviao gaviao = new Gaviao("Harpia", 7, "Marrom");
        Avestruz avestruz = new Avestruz("Corsa", 4, "Cinza");
        
        Tubarao tubarao = new Tubarao("Tubarão Martelo", 9, "Mar");
        Sardinha sardinha = new Sardinha("Peixoto", 2, "Mar");

        Crocodilo crocodilo = new Crocodilo("Aligator", 15, "Densa e Escamosa");
        Tartaruga tartaruga = new Tartaruga("Shelly", 35, "Carapaça Dura");
        Cobra cobra = new Cobra("Naja", 6, "Escamosa e Seca");
        Lagartixa lagartixa = new Lagartixa("Leo", 1, "Fina e Camuflada");
        
        zoo.add(leao);
        zoo.add(baleia);
        zoo.add(gaviao);
        zoo.add(avestruz);
        zoo.add(tubarao);
        zoo.add(sardinha);
        zoo.add(crocodilo);
        zoo.add(tartaruga);
        zoo.add(cobra);
        zoo.add(lagartixa);
 
        listaAnimais.addAll(zoo);
    }


    private static void menuPrincipal() {
        int opcao = 0;
        
        do {
            try {
                exibirMenu();
                String input = scanner.nextLine(); 
                if (input.isEmpty()) continue;
                opcao = Integer.parseInt(input); 

                switch (opcao) {
                    case 1:
                        cadastrarAnimal();
                        break;
                    case 2:
                        listarTodosAnimais();
                        break;
                    case 3:
                        listarAnimaisComportamento(Corredor.class);
                        break;
                    case 4:
                        listarAnimaisComportamento(Nadador.class);
                        break;
                    case 5:
                        listarAnimaisComportamento(Voador.class);
                        break;
                    case 6:
                        listarAnimaisComportamento(Predador.class);
                        break;
                    case 7:
                        exibirTotalDeAnimais();
                        break;
                    case 8:
                        acoesEspecificas(); 
                        break;
                    case 0:
                        System.out.println("Saindo do Zoo Digital. Até mais!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite apenas números.");
            } catch (Exception e) {
                System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
                e.printStackTrace();
            }

        } while (opcao != 0);
        
        scanner.close(); 
    }

    private static void exibirMenu() {
        System.out.println("\n------------------------------------");
        System.out.println("Escolha uma opção:");
        System.out.println("1 - Cadastrar Animal");
        System.out.println("2 - Listar Todos Animais (Polimorfismo)");
        System.out.println("3 - Listar Animais Corredores");
        System.out.println("4 - Listar Animais Nadadores");
        System.out.println("5 - Listar Animais Voadores");
        System.out.println("6 - Listar Animais Predadores");
        System.out.println("7 - Exibir Total de Animais");
        System.out.println("8 - Ações Específicas de Grupo (Mamíferos/Aves/Répteis/Peixes)");
        System.out.println("0 - Sair");
        System.out.print("Opção: ");
    }

    private static void cadastrarAnimal() {
        System.out.println("\n--- CADASTRO DE ANIMAL ---");
        System.out.println("Escolha o tipo de animal a cadastrar:");
        System.out.println("M - Mamifero, A - Ave, P - Peixe, R - Reptil");
        System.out.print("Tipo (M/A/P/R): ");
        String tipo = scanner.nextLine().toUpperCase();

        if (tipo.length() != 1) {
            System.out.println("Opção de tipo inválida.");
            return;
        }

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Idade: ");
        int idade;
        try {
            idade = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Idade inválida.");
            return;
        }

        Animal novoAnimal = null;
        try {
            switch (tipo) {
                case "M":
                    System.out.print("Cor do Pelo: ");
                    String corPelo = scanner.nextLine();
                    novoAnimal = new Leao(nome, idade, corPelo); 
                    break;
                case "A":
                    System.out.print("Cor das Penas: ");
                    String corPenas = scanner.nextLine();
                    novoAnimal = new Gaviao(nome, idade, corPenas); 
                    break;
                case "P":
                    System.out.print("Tipo de Água (Mar/Rio): ");
                    String tipoAgua = scanner.nextLine();
                    novoAnimal = new Tubarao(nome, idade, tipoAgua); 
                    break;
                case "R":
                    System.out.print("Tipo de Pele (Ex: Escamosa, Dura): ");
                    String tipoPele = scanner.nextLine();
                    novoAnimal = new Crocodilo(nome, idade, tipoPele);
                    break;
                default:
                    System.out.println("Tipo de animal desconhecido.");
                    return;
            }
        } catch (Exception e) {
            System.out.println("Erro ao instanciar animal: Verifique o construtor: " + e.getMessage());
            return;
        }

        listaAnimais.add(novoAnimal);
        System.out.println("Animal " + nome + " cadastrado com sucesso! Total criado: " + Animal.getContador());
    }

    private static void listarTodosAnimais() {
        System.out.println("\n--- LISTAGEM DE TODOS OS ANIMAIS (Polimorfismo) ---");
        if (zoo.isEmpty()) {
            System.out.println("Nenhum animal cadastrado na lista padrão.");
            return;
        }
        
        int i = 1;
        for (Animal animal : zoo) {
            System.out.println("------------------------------------");
            System.out.printf("%d. Nome: %s | Tipo: %s | Idade: %d\n", 
                i++, animal.getNome(), animal.getTipoAnimal(), animal.getIdade());
            
            animal.emitirSom(); 
            animal.comer();
        }
    }
    

    private static void acoesEspecificas() {
        System.out.println("\n--- AÇÕES ESPECÍFICAS DE GRUPO ---");

        System.out.println("\n> Ações de Mamíferos:");
        for (Animal a : zoo) {
            if (a instanceof Mamifero) {
                Mamifero m = (Mamifero) a;
                System.out.print("- " + m.getNome() + " (Pelo: " + m.getCorPelo() + "): ");
                m.amamentar();
            }
        }
        
        System.out.println("\n> Ações de Aves:");
        for (Animal a : zoo) {
            if (a instanceof Ave) {
                Ave av = (Ave) a;
                System.out.print("- " + av.getNome() + " (Penas: " + av.getCorPenas() + "): ");
                av.botar();
            }
        }
        
        System.out.println("\n> Ações de Répteis:");
        for (Animal a : zoo) {
            if (a instanceof Reptil) {
                Reptil r = (Reptil) a;
                System.out.print("- " + r.getNome() + " (Pele: " + r.getTipoPele() + "): ");
                r.rastejar();
            }
        }
        
        System.out.println("\n> Ações de Peixes:");
        for (Animal a : zoo) {
            if (a instanceof Peixe) {
                Peixe p = (Peixe) a;
                System.out.print("- " + p.getNome() + " (Água: " + p.getTipoAgua() + "): ");
                p.soltarBolhas();
            }
        }
    }


    private static void listarAnimaisComportamento(Class<?> comportamentoInterface) {
        String nomeComportamento = comportamentoInterface.getSimpleName();
        System.out.println("\n--- LISTAGEM DE ANIMAIS " + nomeComportamento.toUpperCase() + "ES ---");
        
        if (zoo.isEmpty()) {
            System.out.println("Nenhum animal cadastrado na lista padrão.");
            return;
        }

        int count = 0;
        for (Animal animal : zoo) {
            if (comportamentoInterface.isInstance(animal)) {
                
                System.out.println("------------------------------------");
                System.out.printf("Nome: %s | Tipo: %s | Idade: %d\n", 
                    animal.getNome(), animal.getTipoAnimal(), animal.getIdade());
                
                if (comportamentoInterface.equals(Corredor.class)) {
                    ((Corredor) animal).correr();
                } else if (comportamentoInterface.equals(Nadador.class)) {
                    ((Nadador) animal).nadar();
                } else if (comportamentoInterface.equals(Voador.class)) {
                    ((Voador) animal).voar();
                } else if (comportamentoInterface.equals(Predador.class)) {
                    ((Predador) animal).cacar(); 
                }
                count++;
            }
        }
        if (count == 0) {
            System.out.println("Nenhum animal encontrado que possa " + nomeComportamento.toLowerCase() + ".");
        }
    }

    private static void exibirTotalDeAnimais() {
        System.out.println("\n--- TOTAL DE ANIMAIS ---");
        System.out.println("Total de animais criados na aplicação: " + Animal.getContador());
    }
}
