package itmo.st.lab1.task1;

public class Arctg {
    public <T extends Number> Double arctg(T value) {
        if (value == null)
            return null;

        Double x = value.doubleValue();
        if (x.equals(Double.NaN))
            return Double.NaN;

        if (Math.abs(x) == 1)
            return Math.PI / 4 * Math.signum(x);

        Double res = 0.0;
        Double prevRes = -1.0;
        Integer n = 1;

        while (Math.abs(res - prevRes) > Double.MIN_VALUE) {
            prevRes = res;
            res += Math.pow(-1, n - 1) * Math.pow(Math.abs(x) < 1 ? x : 1 / x, 2 * n - 1)
                    / (2 * Double.valueOf(n++) - 1);
        }

        return Math.abs(x) < 1 ? res : -res + Math.signum(x) * Math.PI / 2;
    }
}
