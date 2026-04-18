package QuickFind;

public class QuickFind{
    private int[] id;
    private int count;
    private int acessaVet; 

    public QuickFind(int n){
        count = n;
        id = new int[n];
        for (int i = 0; i < n; i++){
            id[i] = i;
            acessaVet++; 
        }
    }

    public int getAcessaVet(){
        return acessaVet;
    }

    public int count(){
        return count;
    }

    public int find(int p) {
        validate(p);
        acessaVet++; 
        return id[p];
    }

    private void validate(int p) {
        if (p < 0 || p >= id.length) {
            throw new IllegalArgumentException();
        }
    }

    public boolean connected(int p, int q) {
        return find(p) == find(q);
    }

    public void union(int p, int q) {
        validate(p);
        validate(q);

        acessaVet += 2;
        int pID = id[p];
        int qID = id[q];

        if (pID == qID) return;

        for (int i = 0; i < id.length; i++){
            acessaVet++; 
            if (id[i] == pID){
                id[i] = qID;
                acessaVet++; 
            }
        }

        count--;
    }
}