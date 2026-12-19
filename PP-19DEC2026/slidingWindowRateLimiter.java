import java.util.*;
/*  

API Gateway – Sliding Window Rate Limiter
Problem Statement

You are developing an API Gateway that manages incoming requests from multiple clients.

Each client is assigned an API key with the following configuration:
- API_KEY – Unique API key name.
- windowSize – Time window in seconds.
- maxRequests – Maximum number of requests allowed within that window.
You are given M API key configurations and N incoming API requests.

Each incoming request contains:
- API key name.
- Timestamp (in seconds).
- Request ID (unique identifier).
Your task is to determine whether each incoming request should be accepted or rejected.

Output rules
- "SUCCESS" – If the request is within the allowed rate limit.
- "THROTTLED" – If the request exceeds the allowed rate limit.
- "INVALID" – If the API key does not exist.
Rules
1. Each API key must be processed independently.
2. For a request at timestamp t, consider only previously accepted requests in the range: [t-windowSize+1,t]
3. If the number of previously accepted requests in this window is less than maxRequests, accept the request.
4. Otherwise, reject it as "THROTTLED".
5. A throttled request must not be counted in future rate-limit calculations.
6. If an API key does not exist, return "INVALID".
7. Requests are provided in non-decreasing timestamp order.
8. Request IDs are unique.

2
KEY_A 10 3
KEY_B 5 2
10
KEY_A 1 R101
KEY_A 2 R102
KEY_B 2 R201
KEY_A 4 R103
KEY_A 5 R104
KEY_B 5 R202
KEY_A 8 R105
KEY_B 7 R203
KEY_C 8 R301
KEY_A 12 R106


SUCCESS
SUCCESS
SUCCESS
SUCCESS
THROTTLED
SUCCESS
THROTTLED
SUCCESS
INVALID
SUCCESS

Constraints : 
1 <= M <= 10^5
1 <= N <= 2 * 10^5
1 <= windowSize <= 10^9
1 <= maxRequests <= 10^5
0 <= timestamp <= 10^9



*/


public class slidingWindowRateLimiter1 {
    

   private static class  APIConfig{
          long seconds ;
          long maxReq;

          private Deque<Long> que = new ArrayDeque<>();

          public APIConfig(long sec , long maxx)
          {
              this.seconds =  sec;
              this.maxReq =  maxx;
          }

        boolean checkReq(long time)
        {
            long start =  time - seconds + 1;

            while(!que.isEmpty()  &&  que.peekFirst() < start)
             que.pollFirst();

             if(que.size() >= maxReq)
             {
                return false;
             }

             que.offerLast(time);
             return true;
        }

   }



    public static void main(String[] args)
    {
         Scanner sc = new Scanner(System.in);
         int n = sc.nextInt(); // no.of API Keys 

        HashMap<String,APIConfig> APIs = new HashMap<>() ;

        for(int i=1;i<=n;i++)
        {
             String key =  sc.next();
             Long sec = sc.nextLong();
             Long maxx =  sc.nextLong();

            APIs.put(key, new APIConfig(sec,maxx));

        }

        int m = sc.nextInt(); // no.of requests
        StringBuilder res = new StringBuilder();

        for(int i = 1;i<=m;i++)
        {
             String key = sc.next();
             Long time = sc.nextLong();
             String reqId = sc.next();

             APIConfig api = APIs.getOrDefault(key, null);
             if(api == null)
             {
                  res.append("INVALID\n");
                  continue;
             }
             
             if(!api.checkReq(time))
             {
                res.append("THROTTLED\n");
                
             }
             else
             {
                 res.append("SUCCESS\n");
             }

        }


        System.out.println(res.toString());
        

    }
}
