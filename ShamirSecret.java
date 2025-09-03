import java.util.*;

public class ShamirSecret {
    public static void main(String[] args) {
        // Input JSON manually as map (simulating parsed JSON)
        Map<Integer, String[]> data = new HashMap<>();
        data.put(1, new String[]{"10", "4"});
        data.put(2, new String[]{"2", "111"});
        data.put(3, new String[]{"10", "12"});
        data.put(6, new String[]{"4", "213"});

        int k = 3; // threshold

        // Convert values according to base
        Map<Integer, Integer> points = new HashMap<>();
        for (Map.Entry<Integer, String[]> entry : data.entrySet()) {
            int x = entry.getKey();
            int base = Integer.parseInt(entry.getValue()[0]);
            String val = entry.getValue()[1];
            int y = Integer.parseInt(val, base); // parse according to base
            points.put(x, y);
        }

        // Choose first k points
        List<Integer> xs = new ArrayList<>(points.keySet());
        Collections.sort(xs); // just to keep order
        double secret = 0.0;

        for (int i = 0; i < k; i++) {
            int xi = xs.get(i);
            int yi = points.get(xi);

            // Compute Lagrange basis polynomial at x=0
            double li = 1.0;
            for (int j = 0; j < k; j++) {
                if (i == j) continue;
                int xj = xs.get(j);
                li *= (0 - xj) / (double) (xi - xj);
            }

            secret += yi * li;
        }

        System.out.println("The secret (constant c) is: " + Math.round(secret));
    }
}
