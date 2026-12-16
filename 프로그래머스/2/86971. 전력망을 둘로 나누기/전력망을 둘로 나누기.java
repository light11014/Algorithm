import java.util.*;

class Solution {
    public int solution(int n, int[][] wires) {
        List<Integer>[] graph = new ArrayList[n + 1];
        
        for(int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        
        for(int[] wire : wires) {
            graph[wire[0]].add(wire[1]);
            graph[wire[1]].add(wire[0]);
        }
        
        int answer = n;

        for (int[] wire : wires) {
            int count = bfs(n, graph, wire[0], wire[1]);
            answer = Math.min(Math.abs(count - (n - count)), answer);
        }
        
        return answer;
    }
    
    private int bfs(int n, List<Integer>[] graph, int a, int b) {
        boolean[] visited = new boolean[n + 1];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(1);
        visited[1] = true;

        int count = 1;

        while (!queue.isEmpty()) {
            int cur = queue.poll();

            for (int next : graph[cur]) {
                if ((cur == a && next == b) ||
                    (cur == b && next == a)) continue;

                if (visited[next]) continue;

                visited[next] = true;
                queue.offer(next);
                count++;
            }
        }

        return count;
    }
}

