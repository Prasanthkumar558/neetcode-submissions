class Solution {
    public double angleClock(int hour, int minutes) {

        double hourAngle = 30 * hour + 0.5 * minutes;
        double minutesAngle = 6 * minutes;
        double ans = Math.abs(hourAngle - minutesAngle);

        return Math.min(ans,360-ans);
    }
}
