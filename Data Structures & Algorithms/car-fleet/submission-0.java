class Solution {
    public int carFleet(int target, int[] position, int[] speed){
        int carsFleet = 0;
        Stack<Double> stack = new Stack<>();
        HashMap<Integer, Integer> cars = new HashMap<>();
        for (int i = 0; i < position.length;i++){
            cars.put(position[i] , speed[i]);
        }
        Arrays.sort(position);
        for (int i = position.length - 1; i >= 0 ; i--){
            int pos = position[i];
            int carSpeed = cars.get(pos);
            double time = (double) (target - pos) / carSpeed;

            if (stack.isEmpty() || time > stack.peek()) {
                stack.push(time);
            }
        }
        return stack.size();
        
    }
}
