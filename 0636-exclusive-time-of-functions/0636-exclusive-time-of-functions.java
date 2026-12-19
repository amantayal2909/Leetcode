class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        Stack<Integer> s = new Stack<>();
        int results[] = new int[n];
        int prevTime = 0;

        for(String log: logs){
            String arr[] = log.split(":");
            int function = Integer.valueOf(arr[0]);
            String status= arr[1];
            int time = Integer.valueOf(arr[2]);

            if(status.equals("start")){
                if(!s.isEmpty()){
                    results[s.peek()] += time - prevTime;
                }
                s.push(function);
                prevTime =time;
            }
            else{
                if(!s.isEmpty()){
                    results[s.pop()] += time - prevTime+1;
                }
                prevTime = time+1;
            }

        }
        return results;

    }
}

/*Is problem mein Stack (LIFO) ka use karke har function ka exclusive execution time calculate karte hain. start hone par agar Stack empty nahi hai, toh currently executing previous function ka time time - prevTime se calculate karke result mein add karte hain, phir new function ko Stack mein push karte hain. end hone par current function ko pop karke uska time time - prevTime + 1 se calculate karte hain, kyunki end timestamp inclusive hota hai. Har start par prevTime = time aur har end par prevTime = time + 1 update karte hain. Recursion handle karne ke liye same function ID Stack mein multiple times aa sakti hai.*/