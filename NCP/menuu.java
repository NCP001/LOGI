import java.util.*;
import java.math.BigInteger;

public class menuu {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String opcion;
        do {
            System.out.println("\n=== MENÚ DE EJERCICIOS ===");
            System.out.println("1  - Subcadena palíndroma más larga");
            System.out.println("2  - Suma de pares únicos (Two Sum)");
            System.out.println("3  - Matriz espiral");
            System.out.println("4  - Intervalos no superpuestos (mínimo a eliminar)");
            System.out.println("5  - Longitud subcadena sin repeticiones");
            System.out.println("6  - Número de islas");
            System.out.println("7  - Número feliz");
            System.out.println("8  - Número Armstrong");
            System.out.println("9  - Palíndromo numérico");
            System.out.println("10 - Factorial grande");
            System.out.println("0  - Salir");
            System.out.print("Elige opción: ");
            opcion = sc.nextLine().trim();

            switch (opcion) {
                case "1": ejecutarPregunta1(); break;
                case "2": ejecutarPregunta2(); break;
                case "3": ejecutarPregunta3(); break;
                case "4": ejecutarPregunta4(); break;
                case "5": ejecutarPregunta5(); break;
                case "6": ejecutarPregunta6(); break;
                case "7": ejecutarPregunta7(); break;
                case "8": ejecutarPregunta8(); break;
                case "9": ejecutarPregunta9(); break;
                case "10": ejecutarPregunta10(); break;
                case "0": System.out.println("Saliendo..."); break;
                default: System.out.println("Opción no válida. Intenta de nuevo.");
            }
        } while (!opcion.equals("0"));
    }

    /* ---------- Lectura segura ---------- */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try { return Integer.parseInt(line); }
            catch (Exception e) { System.out.println("Entrada inválida. Ingresa un número entero."); }
        }
    }
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try { return Double.parseDouble(line); }
            catch (Exception e) { System.out.println("Entrada inválida. Ingresa un número decimal."); }
        }
    }
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    /* ---------- Pregunta 1 ---------- */
    private static void ejecutarPregunta1() {
        String s = readLine("Ingrese una cadena: ");
        System.out.println("Palíndromo más largo: " + longestPalindrome(s));
    }
    private static String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);
            int len2 = expandAroundCenter(s, i, i + 1);
            int len = Math.max(len1, len2);
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }
    private static int expandAroundCenter(String s, int L, int R) {
        while (L >= 0 && R < s.length() && s.charAt(L) == s.charAt(R)) {
            L--; R++;
        }
        return R - L - 1;
    }

    /* ---------- Pregunta 2 (Two Sum) ---------- */
    private static void ejecutarPregunta2() {
        int n = readInt("Ingrese tamaño del arreglo: ");
        int[] nums = new int[n];
        System.out.println("Ingrese " + n + " números (uno por línea o en la misma línea):");
        for (int i = 0; i < n; i++) nums[i] = readInt("Elemento " + (i+1) + ": ");
        int target = readInt("Ingrese target: ");
        System.out.println("Resultado: " + hasTwoSum(nums, target));
    }
    private static boolean hasTwoSum(int[] nums, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (seen.contains(target - num)) return true;
            seen.add(num);
        }
        return false;
    }

    /* ---------- Pregunta 3 (Matriz Espiral) ---------- */
    private static void ejecutarPregunta3() {
        int n = readInt("Ingrese n (matriz n x n): ");
        int total = n * n;
        System.out.println("Ingrese " + total + " números (separados por espacios o líneas).");
        List<Integer> tokens = new ArrayList<>();
        while (tokens.size() < total) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split("\\s+");
            for (String p : parts) {
                if (p.isEmpty()) continue;
                try { tokens.add(Integer.parseInt(p)); }
                catch (Exception e) { System.out.println("Ignorado: " + p); }
            }
        }
        int[][] mat = new int[n][n];
        int idx = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                mat[i][j] = tokens.get(idx++);
        List<Integer> espiral = spiralOrder(mat);
        System.out.println("Recorrido en espiral: " + espiral);
    }
    private static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        if (matrix.length == 0) return res;
        int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) res.add(matrix[top][i]);
            top++;
            for (int i = top; i <= bottom; i++) res.add(matrix[i][right]);
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) res.add(matrix[bottom][i]);
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) res.add(matrix[i][left]);
                left++;
            }
        }
        return res;
    }

    /* ---------- Pregunta 4 (Intervalos) ---------- */
    private static void ejecutarPregunta4() {
        int m = readInt("Ingrese cantidad de intervalos: ");
        int[][] intervals = new int[m][2];
        System.out.println("Ingrese cada intervalo como: inicio fin (uno por línea):");
        for (int i = 0; i < m; i++) {
            intervals[i][0] = readInt("Intervalo " + (i+1) + " inicio: ");
            intervals[i][1] = readInt("Intervalo " + (i+1) + " fin: ");
        }
        System.out.println("Mínimo a eliminar: " + eraseOverlapIntervals(intervals));
    }
    private static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[1], b[1]));
        int removed = 0;
        int end = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < end) removed++;
            else end = intervals[i][1];
        }
        return removed;
    }

    /* ---------- Pregunta 5 (Subcadena sin repeticiones) ---------- */
    private static void ejecutarPregunta5() {
        String s = readLine("Ingrese una cadena: ");
        System.out.println("Longitud máxima sin repetir: " + lengthOfLongestSubstring(s));
    }
    private static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> last = new HashMap<>();
        int max = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (last.containsKey(c)) start = Math.max(start, last.get(c) + 1);
            last.put(c, i);
            max = Math.max(max, i - start + 1);
        }
        return max;
    }

    /* ---------- Pregunta 6 (Islas) ---------- */
    private static void ejecutarPregunta6() {
        int filas = readInt("Ingrese filas: ");
        int columnas = readInt("Ingrese columnas: ");
        char[][] grid = new char[filas][columnas];
        System.out.println("Ingrese cada fila. Formatos válidos:");
        System.out.println(" - Sin espacios: 10101");
        System.out.println(" - Con espacios: 1 0 1 0 1");
        for (int i = 0; i < filas; i++) {
            while (true) {
                String line = readLine("Fila " + (i+1) + ": ").trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\s+");
                if (parts.length == columnas) {
                    for (int j = 0; j < columnas; j++) grid[i][j] = parts[j].charAt(0);
                    break;
                } else if (parts.length == 1 && parts[0].length() == columnas) {
                    for (int j = 0; j < columnas; j++) grid[i][j] = parts[0].charAt(j);
                    break;
                } else {
                    System.out.println("Formato inválido. Intenta de nuevo.");
                }
            }
        }
        System.out.println("Número de islas: " + numIslands(grid));
    }
    private static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int count = 0;
        for (int i=0;i<grid.length;i++)
            for (int j=0;j<grid[0].length;j++)
                if (grid[i][j] == '1') { count++; dfsIsland(grid,i,j); }
        return count;
    }
    private static void dfsIsland(char[][] g,int i,int j) {
        if (i<0||j<0||i>=g.length||j>=g[0].length||g[i][j]=='0') return;
        g[i][j] = '0';
        dfsIsland(g,i+1,j); dfsIsland(g,i-1,j); dfsIsland(g,i,j+1); dfsIsland(g,i,j-1);
    }

    /* ---------- Pregunta 7 (Número feliz) ---------- */
    private static void ejecutarPregunta7() {
        int n = readInt("Ingrese un número entero: ");
        System.out.println("¿Feliz? " + isHappy(n));
    }
    private static boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();
        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            n = nextHappy(n);
        }
        return n == 1;
    }
    private static int nextHappy(int n) {
        int tot = 0;
        while (n > 0) {
            int d = n % 10; n /= 10;
            tot += d * d;
        }
        return tot;
    }

    /* ---------- Pregunta 8 (Armstrong) ---------- */
    private static void ejecutarPregunta8() {
        int num = readInt("Ingrese un número: ");
        System.out.println("¿Armstrong? " + isArmstrong(num));
    }
    private static boolean isArmstrong(int num) {
        String s = String.valueOf(num);
        int n = s.length();
        int sum = 0;
        for (char c : s.toCharArray()) sum += Math.pow(c - '0', n);
        return sum == num;
    }

    /* ---------- Pregunta 9 (Palíndromo numérico) ---------- */
    private static void ejecutarPregunta9() {
        int x = readInt("Ingrese un número: ");
        System.out.println("¿Palíndromo? " + isPalindromeNum(x));
    }
    private static boolean isPalindromeNum(int x) {
        if (x < 0) return false;
        int orig = x, rev = 0;
        while (x != 0) {
            int d = x % 10;
            rev = rev * 10 + d;
            x /= 10;
        }
        return orig == rev;
    }

    /* ---------- Pregunta 10 (Factorial grande) ---------- */
    private static void ejecutarPregunta10() {
        int n = readInt("Ingrese n (ej: 20): ");
        System.out.println("Factorial de " + n + " = " + factorialBig(n));
    }
    private static BigInteger factorialBig(int n) {
        BigInteger res = BigInteger.ONE;
        for (int i = 2; i <= n; i++) res = res.multiply(BigInteger.valueOf(i));
        return res;
    }
}