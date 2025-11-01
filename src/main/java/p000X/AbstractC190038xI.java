package p000X;

/* renamed from: X.8xI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC190038xI {
    public static final Integer[] A00 = C0RG.A00(3);

    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "MASK";
                break;
            case 2:
                str = "NONE";
                break;
            default:
                str = "OVERLAY";
                break;
        }
        return str.hashCode() + iIntValue;
    }
}
