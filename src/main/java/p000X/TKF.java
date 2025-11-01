package p000X;

/* loaded from: classes11.dex */
public abstract class TKF {
    public static final Integer[] A00;

    static {
        Integer num = C0RG.A00;
        A00 = new Integer[]{C0RG.A01, num, C0RG.A0N, C0RG.A0C};
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "M";
            case 2:
                return "Q";
            case 3:
                return "H";
            default:
                return "L";
        }
    }
}
