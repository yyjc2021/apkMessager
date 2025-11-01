package p000X;

/* renamed from: X.QAt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53292QAt {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "ZERO";
                break;
            case 2:
                str = "SPACE";
                break;
            default:
                str = "NONE";
                break;
        }
        return str.hashCode() + iIntValue;
    }
}
