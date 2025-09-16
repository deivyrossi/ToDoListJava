
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;




 class Tarefa {
    String descricao;
    boolean concluido;

    Tarefa(String descricao) {
        this.descricao = descricao;
        this.concluido = false;
    }
}

public class ToDoList {

 
    public static void adicionarTarefa(List<Tarefa> tarefas, String descricao) {
        Tarefa t = new Tarefa(descricao);
        t.concluido = false;
        tarefas.add(t);
    }

    public static void listarTarefas(List<Tarefa> tarefas){

        if(tarefas.isEmpty()){
            System.out.println("Lista vazia");
        }

        for (int idx = 0; idx < tarefas.size(); idx++) {
            
            Tarefa tarefa = tarefas.get(idx);
            String status = tarefa.concluido ? "[x]" : "[ ]";
            System.out.println((idx + 1) + ". " + status + " " + tarefa.descricao);
        }
    }

    public static void marcarTarefa(List<Tarefa> tarefas, int indice){
        indice = indice - 1;
        if(indice >= 0 && indice <= tarefas.size()){
            tarefas.get(indice).concluido = true;

            System.out.println("Tarefa marcada");

        }else{
            System.out.println("Tarefa Inválida");
        }
    }

    public static void removerTarefa(List<Tarefa> tarefas, int indice){
        indice = indice - 1;

        if(indice >= 0 && indice <= tarefas.size()){
            tarefas.remove(indice);
        }else{
            System.out.println("Indice invalido");
        }

    }

    public static void mostrarMenu(){

        System.out.println("Menu:");
        System.out.println("1. Adicionar tarefa");
        System.out.println("2. Listar tarefas");
        System.out.println("3. Marcar tarefa");
        System.out.println("4. Remover tarefa");
        System.out.println("5. Sair");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int op = 0;
        List<Tarefa> tarefas = new ArrayList<>();

        while(op != 5){

            mostrarMenu();
            op = scanner.nextInt();

            switch (op) {
                case 1 -> {
                    System.out.println("Digite a descrição da tarefa");
                    scanner.nextLine(); // consume leftover newline
                    String descricao = scanner.nextLine();
                    adicionarTarefa(tarefas, descricao);
                }
                case 2 -> listarTarefas(tarefas);
                case 3 -> {
                    System.out.println("Digite o índice da tarefa: ");
                    int indice = scanner.nextInt();
                    marcarTarefa(tarefas, indice);
                }
                case 4 -> {
                    System.out.println("Digite o índice da tarefa a ser removida: ");
                    int index = scanner.nextInt();
                    removerTarefa(tarefas, index);
                }
                case 5 -> System.out.println("Saindo...");
                default -> System.out.println("Opção Inválida");
            }

        }

        scanner.close();

    }
    
}
