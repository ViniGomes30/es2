class Pilha extends Vetor {
    int topo;

    public Pilha(int tamanho) {
        super(tamanho);
        topo = -1;
    }

    public void push(String nomeDVD) throws Exception {
        topo++;
        add(topo, nomeDVD);
    }

    public String top() throws Exception {
        return get(topo); 

    }

    public void pop() throws Exception {
        remove(topo);
        topo--;
    }

    public int size() {
        return topo + 1;
    }
}
