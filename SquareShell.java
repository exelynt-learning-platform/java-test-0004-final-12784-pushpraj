public class SquareShell {
    public static void main(String[] args){
        final int IDK = 3; // Half the size of our pattern
        
        for(int i = -1*IDK; i <= IDK; i++){
            for(int j = -1*IDK; j <= IDK; j++){
                System.out.print((Math.max(Math.abs(i), Math.abs(j)) + 1) + " ");
            }
            System.out.println();
        }
    }
}
