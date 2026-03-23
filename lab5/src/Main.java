import java.io.*;
import java.util.*;

public class Main {
    static int[] listaA, listaB, listaC, listaD;
    static int n, m, p;

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader("D:\\lab5\\lab5\\src\\input.txt"));
        Scanner scanner = new Scanner(bufferedReader);
        CitireFisier(scanner);
        scanner.close();
        listaC = new int[n + m];
        Interclasare(listaA, n, listaB, m, listaC);
        QSort(listaD, 0, p - 1);

        FileWriter writer = new FileWriter("output.txt");
        for(int i = 0; i < n + m; i++) {
            writer.write(String.valueOf(listaC[i]));
            if(i < n + m - 1) writer.write(" ");
            else writer.write("\n");
        }
        for(int i = 0; i<p; i++){
            writer.write(String.valueOf(listaD[i]));
            if(i < p- 1) writer.write(" ");
            else writer.write("\n");
        }
        writer.close();
    }

    public static void CitireFisier(Scanner scanner) {
        n = scanner.nextInt();
        scanner.nextLine();
        listaA = new int[n];
        for(int i = 0; i < n; i++) listaA[i] = scanner.nextInt();
        scanner.nextLine();
        m = scanner.nextInt();
        listaB = new int[m];
        for(int i = 0; i < m; i++) listaB[i] = scanner.nextInt();
        p = scanner.nextInt();
        listaD = new int[p];
        for(int i = 0; i < m; i++) listaD[i] = scanner.nextInt();
    }

    public static void Interclasare(int[] a, int nn, int[] b, int mm, int[] c) {
        int k = 0, i = 0, j = 0;
        while(i < nn && j < mm) {
            if(a[i] <= b[j]) {
                c[k++] = a[i++];
            } else {
                c[k++] = b[j++];
            }
        }
        while(i < nn) c[k++] = a[i++];
        while(j < mm) c[k++] = b[j++];
    }

    public static void QSort(int[] a, int p, int q) {
        int i = p, j = q;
        if (p >= q) return;
        int x = a[(p + q) / 2];
        do {
            while (a[i] < x) i++;
            while (x < a[j]) j--;
            if (i <= j) {
                int aux = a[i];
                a[i] = a[j];
                a[j] = aux;
                i++;
                j--;
            }
        } while (i <= j);

        if (p < j) QSort(a, p, j);
        if (i < q) QSort(a, i, q);
    }
}
