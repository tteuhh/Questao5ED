public class App {
    public static void main(String[] args) throws Exception {
         Fila fila = new Fila(5);
        
        
        fila.enqueue(10);
        fila.enqueue(20);
        fila.enqueue(30);

        System.out.println("Primeiro elemento: " + fila.peek());

         System.out.println("Removendo todos os elementos:");
        while (!fila.isEmpty()) {
            System.out.println("Elemento removido: " + fila.dequeue());
    }
}
    }

    //Sobre as questões justificativas, não sei como devo mandar para a senhora, então, vou responder aqui mesmo.

    //Questão 1: A pilha. Isso porque a pilha segue o princípio LIFO (Last In, First Out), ou seja, o último comando que foi feito é o primeiro a ser desfeito.

    //Questão 2: Para guardar os exames, eu usaria uma pilha implementada com lista encadeada.
//A pilha é adequada porque o sistema precisa imprimir os exames na ordem inversa à de chegada, e a pilha já fornece naturalmente essa ordem ao desempilhar.
//Escolheria lista encadeada em vez de array porque não sabemos quantos exames serão registrados por dia, e a lista encadeada permite que a estrutura cresça dinamicamente sem desperdício de memória ou necessidade de redimensionamento.

//Questão 3: A pilha trata as tarefas prioritárias, e como ela é LIFO, a última tarefa prioritária a chegar será a primeira a ser executada.
// A fila trata as tarefas comuns em ordem FIFO, então a primeira a chegar na fila será a primeira a ser executada depois que a pilha estiver vazia.