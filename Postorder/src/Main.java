
public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Tree minhaArvore = new Tree();
        minhaArvore.inserir(50);
        minhaArvore.inserir(30);
        minhaArvore.inserir(70);
        minhaArvore.inserir(20);
        minhaArvore.inserir(40);
        minhaArvore.inserir(60);
        minhaArvore.inserir(80);
        System.out.println("Resultado do Percurso P�s-Ordem:");
        minhaArvore.mostrarPosOrdem();
    }
}