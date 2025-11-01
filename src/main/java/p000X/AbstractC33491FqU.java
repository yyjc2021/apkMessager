package p000X;

/* renamed from: X.FqU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33491FqU {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "COMPOSER_BLOCK";
                break;
            case 2:
                str = "ABOVE_COMPOSER_BANNER";
                break;
            default:
                str = "BOTTOM_SHEET";
                break;
        }
        return str.hashCode() + iIntValue;
    }
}
