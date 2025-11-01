package p000X;

/* renamed from: X.Slx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57357Slx {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "Horizontal";
                break;
            case 2:
                str = "Both";
                break;
            default:
                str = "Vertical";
                break;
        }
        return str.hashCode() + iIntValue;
    }
}
