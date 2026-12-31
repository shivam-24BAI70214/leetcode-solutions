class Solution {
    public int findCenter(int[][] edges) {
        int center=-1;
        if(edges[0][0]==edges[1][0]){
            center=edges[0][0];
        }
        if(edges[0][0]==edges[1][1]){
            center=edges[0][0];
        }
        if(edges[0][1]==edges[1][0]){
            center=edges[0][1];
        }
        if(edges[0][1]==edges[1][1]){
            center=edges[0][1];
        }
        return center;
    }
}