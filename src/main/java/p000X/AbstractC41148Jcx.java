package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Jcx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41148Jcx {
    public static int A00(Integer num) {
        int iIntValue = num.intValue();
        return AbstractC22353AkE.A04(1 != iIntValue ? "ICON" : "TEXT", iIntValue);
    }

    public static String A01(Integer num) {
        return num != null ? 1 - num.intValue() != 0 ? "ICON" : "TEXT" : StrictModeDI.empty;
    }
}
