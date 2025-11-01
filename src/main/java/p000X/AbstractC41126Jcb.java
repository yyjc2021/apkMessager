package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Jcb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41126Jcb {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "CENTER";
                break;
            case 2:
                str = "END";
                break;
            default:
                str = "START";
                break;
        }
        return AbstractC22353AkE.A04(str, iIntValue);
    }

    public static String A01(Integer num) {
        if (num == null) {
            return StrictModeDI.empty;
        }
        switch (num.intValue()) {
            case 1:
                return "CENTER";
            case 2:
                return "END";
            default:
                return "START";
        }
    }
}
