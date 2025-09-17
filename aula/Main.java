public class Main {
    public static void main(String[] args) throws Exception {
        Pilha DVDs = new Pilha(100);
        DVDs.push("Star Wars");
        DVDs.push("Indiana Jones");
        DVDs.push("Matrix");
        System.out.println("Qtd de DVDs: " + DVDs.size);
        DVDs.pop();
        System.out.println("Topo da pilha após pop: " + DVDs.top());
        DVDs.push("Max Verstappen");
        System.out.println("Topo da pilha após push: " + DVDs.top());

    }
}
