package questoes;

public class questaoSala {
    public static void main(String[] args){
        for(int i = 1; i < 120; i++){
            if (i % 20 == 0) {
                System.out.println("ATENÇÃO, PAREM DE CONVERSAR");
            } else {
                System.out.println("ATENÇÃO!");
            }
        }
    }  
}
