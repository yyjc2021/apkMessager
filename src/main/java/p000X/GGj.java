package p000X;

/* loaded from: classes7.dex */
public abstract class GGj {
    public static final Integer[] A00 = C0RG.A00(5);

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "GROUP";
            case 2:
                return "EVENT";
            case 3:
                return "HIGHLIGHT";
            case 4:
                return "ARCHIVED";
            default:
                return "USER";
        }
    }
}
