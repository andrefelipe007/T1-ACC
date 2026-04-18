package QuickUnionPonderado;

public class QuickUnionPonderado{

    private int[] parent;
    private int[] size;
    private int acessaVet;

    public QuickUnionPonderado(int n){

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++){
            parent[i] = i;
            size[i] = 1;
            acessaVet += 2;
        }
    }

    public int getAcessaVet(){
        return acessaVet;
    }

    public int find(int p){

        int before = acessaVet;

        while (p != parent[p]){
            acessaVet += 2;
            p = parent[p];
        }

        acessaVet++;
        return p;
    }

    public boolean connected(int p, int q){
        return find(p) == find(q);
    }


    public int union(int p, int q){

        int before = acessaVet;

        int rootP = find(p);
        int rootQ = find(q);

        if (rootP == rootQ) return acessaVet - before;

        acessaVet += 2;

        if(size[rootP] < size[rootQ]){

            parent[rootP] = rootQ;
            size[rootQ] += size[rootP];

            acessaVet += 2;

        }else{

            parent[rootQ] = rootP;
            size[rootP] += size[rootQ];

            acessaVet += 2;
        }

        return acessaVet - before;
    }
}