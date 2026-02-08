class LoopDemo{
    public static void main(String Tin[]) {
        int i;
        //for loop
        for(i=1; i<=10; i++){
            System.out.print(i + " ");
        }
        System.out.println();
        //while loop
        i=1;
        while(i<=10){
            System.out.print(i + " ");
            i += 1;
        }
        System.out.println();
        //do-while loop
        i=1;
        do{
            System.out.print(i + " ");
            i++;
        }while(i<=10);
        System.out.println();
        //Multiplication Table ni Sir Edwin hehe
        System.out.println();
        for(int x=1; x<=10; ++x){
            for(int y=1; y<=10; ++y){
                System.out.print("[" + (x*y) + "]" + "\t");
            }
            System.out.println();
        }

        System.out.println();
        //Triangles
        int rows = 5;
        for(int a=1; a<=rows; a++){
            for(int b=1; b<=a; b++)
                System.out.print('*');
            System.out.println();
        }

        System.out.println();

        rows=5;
        for(int a=rows; a>=1; a--){
            for(int b=1; b<=a; b++)
                System.out.print("*");
            System.out.println();
        }
        
     
        rows=5;
        for(int a=1; a<=rows; a++){
            for(int s=rows; s>a; s--){
                System.out.print(" ");
            }

            for(int b=1; b<=a; b++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();
        rows=5;
        for(int a=rows; a>=1; a--){
            for(int s=rows; s>a; s--)
                System.out.print(" ");

            for(int b=1; b<=a; b++)
                System.out.print("*");
            System.out.println();
        }

        System.out.println();
        rows=5;
        for(int a=1; a<=rows; a++){
            for(int s=rows; s>a; s--){
                System.out.print(" ");
            }
            for(int b=1; b<=(a*2-1); b++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();
        rows=5;
        for(int a=1; a<=rows; a++){
            for(int s=rows; s>a; s--){
                System.out.print(" ");
            }
            for(int b=1; b<=(a*2-1); b++){
                System.out.print("*");
            }
            System.out.println();
        }
        rows=4;
        for(int a=rows; a>=1; a--){
            for(int s=rows; s>=a; s--){
                System.out.print(" ");
            }
            for(int b=1; b<=(a*2-1); b++){
                System.out.print("*");
            }
            System.out.println();
        }


    }
    }