class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn=new boolean[101];
        for(int bulb:bulbs){
            isOn[bulb]=!isOn[bulb];
        }
        List<Integer> on=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(isOn[i]==true){
                on.add(i);
            }
        }
        return on;
    }
}