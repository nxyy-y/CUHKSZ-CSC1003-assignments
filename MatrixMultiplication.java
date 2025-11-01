import java.util.Scanner;
public class MatrixMultiplication {

    //虚数两位存在1ist里，【j,k】
    public static int[] num(String a){
        int[] list=new int[2];
        int ad2=0;
        for(int i=0;i<a.length();i++){
            if(a.charAt(i)=='+'){
                list[0]=Integer.parseInt(a.substring(0,i));
                ad2=i;
            }
            else if(a.charAt(i)=='*'){
            list[1]=Integer.parseInt(a.substring(ad2+1,i));
            }
        }
        return list;
    }

    //虚数乘法
    public static int[] multiple(int[] a,int[] b){
        int[] ans = new int[2];
        ans[0] = a[0]*b[0]-a[1]*b[1];
        ans[1] = a[1]*b[0]+a[0]*b[1];
        return ans;

    }

    public static void main(String[] args) {
        //读入
        Scanner scanner = new Scanner(System.in);
        int m =scanner.nextInt();
        int n = scanner.nextInt();
        int p = scanner.nextInt();
        scanner.nextLine();
        int[][][] mat1=new int[m][n][2];
        int[][][] mat2=new int[n][p][2];
        int matr[][][]=new int[m][p][2];
//mat1
        for(int i=0;i<m;i++){
            String line = scanner.nextLine();
            String[] elems = line.split(" ");
            for(int j=0;j<n;j++){
                mat1[i][j]=num(elems[j]);
            }
        }
//mat2
        for(int i=0;i<n;i++){
            String line = scanner.nextLine();
            String[] elems = line.split(" ");
            for(int j=0;j<p;j++){
                mat2[i][j]=num(elems[j]);
            }
        }   
        scanner.close();
        //计算
        for(int i=0;i<m;i++){
            for(int j=0;j<p;j++){
                for(int k=0;k<n;k++){
                    matr[i][j][0]+=multiple(mat1[i][k], mat2[k][j])[0];
                    matr[i][j][1]+=multiple(mat1[i][k], mat2[k][j])[1];
                }


            }
        }
        //输出
        for(int i=0;i<m;i++){
            for(int j=0;j<p;j++){
                int a=matr[i][j][0];
                int b=matr[i][j][1];
                if(b>0)
                    System.out.printf("%d+%d*i ",a,b);
                else
                    System.out.printf("%d%d*i ",a,b);
            }
            System.out.println();

        }
    }
}
