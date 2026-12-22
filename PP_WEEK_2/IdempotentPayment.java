import java.util.*;

/*  
   Scenario Coding (45 mins)
Build an Idempotent Payment / Order Ledger Processor in C++ and java
Input: Sequential transfer events (txn_id, idempotency_key, from_acc, to_acc, amount)

Rules: If idempotency_key was already processed, skip execution and return the original result. Reject if balance < amount, amount <= 0, or from_acc == to_acc.


*/

public class IdempotentPayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Map<String, Long> acc = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String acId = sc.next();
            long amt = sc.nextLong();
            acc.put(acId, amt);
        }

        int m = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        Map<String, String> checkKey = new HashMap<>();

        for (int i = 0; i < m; i++) {
            String reqId = sc.next();
            String key = sc.next();
            String a1 = sc.next();
            String a2 = sc.next();
            long amt = sc.nextLong();

            // 1. Idempotency Replay Check (MUST run first)
            if (checkKey.containsKey(key)) {
                sb.append(checkKey.get(key)).append('\n');
                continue;
            }

            // 2. Self-Transfer & Existence Check
            if (!acc.containsKey(a1) || !acc.containsKey(a2) || a1.equals(a2)) {
                checkKey.put(key, "REJECTED");
                sb.append("REJECTED\n");
                continue;
            }

            // 3. Input Validity Check
            if (amt <= 0) {
                checkKey.put(key, "REJECTED");
                sb.append("REJECTED\n");
                continue;
            }

            // 4. Sufficient Balance Check
            long senderAmt = acc.get(a1);
            long revAmt = acc.get(a2);
            if (amt > senderAmt) {
                checkKey.put(key, "REJECTED");
                sb.append("REJECTED\n");
                continue;
            }

            // Execute transfer and cache result
            long newSenderAmt = senderAmt - amt;
            long newRevAmt = revAmt + amt;
            acc.put(a1, newSenderAmt);
            acc.put(a2, newRevAmt);

            String result = "SUCCESS " + newSenderAmt + " " + newRevAmt;
            checkKey.put(key, result);
            sb.append(result).append('\n');
        }

        System.out.print(sb.toString());
    }
}

