package p000X;

/* renamed from: X.Q8f, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53232Q8f {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "RUNNING";
            case 2:
                return "CANCELED";
            case 3:
                return "FAILED";
            default:
                return "INITIALIZED";
        }
    }
}
