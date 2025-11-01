package p000X;

/* loaded from: classes9.dex */
public abstract class N66 {
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            default:
                return 0;
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "NETWORK_ERROR";
            case 2:
                return "STORAGE_ERROR";
            case 3:
                return AbstractC36434HSp.A00(73);
            default:
                return "SUCCESS_FLOW";
        }
    }
}
