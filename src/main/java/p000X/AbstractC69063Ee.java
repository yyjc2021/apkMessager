package p000X;

/* renamed from: X.3Ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC69063Ee {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "INTRINSIC";
                break;
            case 2:
                str = "SPECIFIED";
                break;
            default:
                str = "RELATIVE";
                break;
        }
        return str.hashCode() + iIntValue;
    }
}
