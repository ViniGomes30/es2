public class Vetor {
    public String[ ] A;      // armazena os elementos da lista
    public int capacity;     // capacidade do vetor
    public int size;         // elementos no vetor

    public Vetor(int capacity) {
        A = new String[capacity];
        this.size = 0;
        this.capacity = capacity;
    }
    
    public boolean isEmpty() {
        //verifica se o vetor está vazio 
        if (size==0)
            return true;
        else
            return false;
    }

    public int size() {
        // retorna a qtde de elementos da lista
        return size;
    }
    
    public String get(int i) throws Exception {
        //retorna o elemento i da lista
        if (i>=size)
            throw new Exception("Posição inexistente na lista");
        if (isEmpty())
            throw new Exception("A lista está vazia!");
        return A[i];
    }  
    
    public void set(int i, String n) throws Exception {
        // altera a posição i para o conteúdo n
        if (i>=size)
            throw new Exception("Posição inexistente na lista");
        if (isEmpty())
            throw new Exception("A lista está vazia!");
        A[i]=n;
    }
    
    public void add(int p, String n) throws Exception {
        //adiciona novo elemento na posição p
        if (size==capacity)
            throw new Exception("Não há mais espaço na lista!");
        if (p>size)
            throw new Exception("Posição de inserção é inválida!");
        for (int i=size;i>p;i--){
            A[i]=A[i-1];
        }
        A[p]=n;
        size++;        
    }

    public void remove(int p) throws Exception {
        //remove o elemento da posição p da lista
        if (isEmpty())
            throw new Exception("A lista está vazia!");
        if (p>=size)
            throw new Exception("Posição inválida para remoção!");
        for (int i=p;i<=size-2;i++){            
            A[i]=A[i+1];
        }
        size--;
        
    }

    public int search(String n) {
        //busca linear de n na lista
        for (int i=0;i<size;i++)
            if (A[i].equals(n))
                return i;
        return -1;            
    }

    public void mostraLista() {
        //exibe o conteúdo da lista
        System.out.println("\nElementos da lista");
        for (int i=0;i<size;i++)
            System.out.println(A[i]);
    }
}