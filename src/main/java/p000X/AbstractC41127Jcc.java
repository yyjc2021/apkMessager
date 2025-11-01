package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Jcc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41127Jcc {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "Center";
                break;
            case 2:
                str = "End";
                break;
            default:
                str = "Start";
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
                return "Center";
            case 2:
                return "End";
            default:
                return "Start";
        }
    }
}
