class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<List<Integer>> fleet = new ArrayList<>();
        Deque<Double> fleetEnd = new ArrayDeque<>();

        for (int i = 0; i < speed.length; i++) {
            fleet.add(new ArrayList<>(Arrays.asList(position[i], speed[i])));
        }

        fleet.sort((a, b) -> Integer.compare(b.get(0), a.get(0)));

        outer:
        for (List<Integer> cars : fleet) {
            double steps = (double) (target - cars.get(0)) / cars.get(1);

// [4, 2, 0] [1, 3, 2]   6 3 5
// [8, 7, 6, 5, 4, 3]  1 1 1 2 2 2

            while (!fleetEnd.isEmpty() && fleetEnd.peek() >= steps) {
                double oldTime = fleetEnd.pop();
                oldTime = oldTime > steps ? oldTime : steps;
                fleetEnd.push(oldTime);
                continue outer;
            }

            fleetEnd.push(steps);
        }

        // System.out.println(fleetEnd);

        return fleetEnd.size();
    }
}
