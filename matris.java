package ödev4;

import java.util.Random;

public class matris {
    static int[][] rastgele(int r,int c){
        Random random = new Random();
        int [][] matris = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matris[i][j] = random.nextInt(100);
            }
        }
       return matris;
    }
}
