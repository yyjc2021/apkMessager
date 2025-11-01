package p000X;

/* renamed from: X.FqT, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33490FqT {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "SERVER";
                break;
            case 2:
                str = "LOWER_THAN_SERVER";
                break;
            default:
                str = "HIGHER_THAN_SERVER";
                break;
        }
        return str.hashCode() + iIntValue;
    }
}
