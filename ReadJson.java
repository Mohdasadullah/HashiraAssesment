import java.nio.file.Files;
import java.nio.file.Paths;
import org.json.JSONObject;
import java.math.BigInteger;

public class ReadJson {
    public static void main(String[] args) throws Exception {
        String content = new String(Files.readAllBytes(Paths.get("input2.json")));
        JSONObject obj = new JSONObject(content);

        int n = obj.getJSONObject("keys").getInt("n");
        int k = obj.getJSONObject("keys").getInt("k");

        BigInteger[] x = new BigInteger[k];
        BigInteger[] y = new BigInteger[k];

        int count = 0;
        for (int i = 1; count < k; i++) {
            String key = String.valueOf(i);
            if (!obj.has(key)) continue;

            JSONObject point = obj.getJSONObject(key);
            int base = Integer.parseInt(point.getString("base"));
            String val = point.getString("value");

            x[count] = BigInteger.valueOf(i);               
            y[count] = new BigInteger(val, base);            
            count++;
        }
        BigInteger result = BigInteger.ZERO;

        for (int j = 0; j < k; j++) {
            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for (int i = 0; i < k; i++) {
                if (i == j) continue;

                numerator = numerator.multiply(x[i].negate());               
                denominator = denominator.multiply(x[j].subtract(x[i]));    
            }

            BigInteger term = y[j].multiply(numerator).divide(denominator);
            result = result.add(term);
        }
        System.out.println("Constant term (P(0)) = " + result);
    }
}
