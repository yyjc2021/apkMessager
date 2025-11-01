package p000X;

/* renamed from: X.8ZE, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8ZE {
    public static boolean A00(Integer num) {
        switch (num.intValue()) {
            case 2:
            case 3:
            case 6:
            case 7:
                return true;
            case 4:
            case 5:
            default:
                return false;
        }
    }

    public static boolean A01(Integer num) {
        switch (num.intValue()) {
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    public static boolean A02(Integer num) {
        switch (num.intValue()) {
            case 1:
            case 3:
            case 5:
            case 7:
                return true;
            case 2:
            case 4:
            case 6:
            default:
                return false;
        }
    }
}
