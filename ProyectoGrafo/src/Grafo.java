public class Grafo {
    int[][] matriz;
    public Grafo(){
    }
    public void inicializar(int n){
        matriz=new int[n][n];
        for (int i=0;i< n;i++){
            for(int j=0;j<n;j++){
                matriz[i][j]=0;
            }
        }
    }
    public void agregarAristas(Arista arista){
        matriz[arista.x][arista.y]=arista.peso;
        matriz[arista.y][arista.x]=arista.peso;
    }

    public boolean hayEnlace(int v1, int v2){
        if(matriz[v1][v2]!=0){
            return true;
        }
        return false;
    }

    public int peso(int v1, int v2){
        return matriz[v1][v2];
    }
    public int dimension(){
        return matriz.length;
    }

}
