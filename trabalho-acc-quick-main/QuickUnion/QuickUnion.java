package QuickUnion;

public class QuickUnion{
    private int[] parent;
    private int count;
    private int acessaVet;

    public QuickUnion(int n){
        parent = new int[n];
        count = n;
        acessaVet = 0;

        for (int i = 0; i < n; i++){
            parent[i] = i;
            acessaVet++;
        }
    }

    public void resetAcessaVet() {
        this.acessaVet = 0;
    }

    public long getAcessaVet() {
        return this.acessaVet;
    }

    public int count() {
        return count;
    }

    public int find(int p) {
        validate(p);

        while (p != parent[p]) {
            acessaVet += 2;
            p = parent[p];
        }

        acessaVet++;
        return p;
    }

    private void validate(int p) {
        if (p < 0 || p >= parent.length) {
            throw new IllegalArgumentException("index fora dos limites");
        }
    }

    public void union(int p, int q) {
        int rootP = find(p);
        int rootQ = find(q);

        if (rootP == rootQ) return;

        parent[rootP] = rootQ;
        acessaVet++;
        count--;
    }
}