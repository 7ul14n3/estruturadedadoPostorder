class Tree {
    TreeNode raiz;

    Tree() {
    }

    public void inserir(int valor) {
        if (this.raiz == null) {
            this.raiz = new TreeNode(valor);
        } else {
            this.raiz.inserir(valor);
        }

    }

    public void mostrarPosOrdem() {
        if (this.raiz != null) {
            this.raiz.posOrdem();
        }

    }
}
