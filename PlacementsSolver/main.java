import java.io.File;
import java.math.BigInteger;
import java.nio.file.Files;
import java.util.Arrays;
import org.json.JSONObject;

public class Main {

    public static void main(String[] args) throws Exception {

        // ----------- LOAD BOTH TEST CASES -----------

        String[] files = {
            "testcase1.json",
            "testcase2.json"
        };

        for (String fileName : files) {
            System.out.println("\n===============================");
            System.out.println("Processing: " + fileName);
            System.out.println("===============================");

            processTestcase(fileName);
        }
    }

    // ----------- PROCESS ONE TESTCASE -----------
    public static void processTestcase(String filename) throws Exception {

        String jsonText = new String(Files.readAllBytes(new File(filename).toPath()));
        JSONObject obj = new JSONObject(jsonText);

        int n = obj.getJSONObject("keys").getInt("n");

        // All roots stored here
        BigInteger[] roots = new BigInteger[n];

        for (int i = 1; i <= n; i++) {

            JSONObject rootObj = obj.getJSONObject(String.valueOf(i));

            int base = Integer.parseInt(rootObj.getString("base"));
            String value = rootObj.getString("value");

            // Convert to decimal
            roots[i - 1] = new BigInteger(value, base);
        }

        // Build polynomial
        BigInteger[] poly = new BigInteger[n + 1];
        Arrays.fill(poly, BigInteger.ZERO);
        poly[0] = BigInteger.ONE; // leading coefficient

        for (BigInteger r : roots) {

            BigInteger[] newPoly = new BigInteger[n + 1];
            Arrays.fill(newPoly, BigInteger.ZERO);

            for (int i = 0; i < poly.length - 1; i++) {
                newPoly[i] = newPoly[i].add(poly[i]);
                newPoly[i + 1] = newPoly[i + 1].subtract(poly[i].multiply(r));
            }
            poly = newPoly;
        }

        // ----------- PRINT RESULT -----------
        System.out.println("Final Polynomial:");
        for (int i = 0; i < poly.length; i++) {
            System.out.println("x^" + (n - i) + " : " + poly[i]);
        }
    }
}
