package p000X;

import android.util.ArrayMap;
import java.util.Map;

/* renamed from: X.A1k */
/* loaded from: classes5.dex */
public final class C21074A1k {
    public final C273418w A00 = AbstractC165607oQ.A0L();
    public final Map A01 = new ArrayMap();

    public static final Integer A00(C21074A1k c21074A1k, String str) {
        if (str == null) {
            return null;
        }
        return (Integer) c21074A1k.A01.get(str);
    }

    public final void A01(String str, String str2, String str3) {
        Integer numA00 = A00(this, str);
        if (numA00 != null) {
            int iIntValue = numA00.intValue();
            if (str3 != null) {
                C273418w.A0C(this.A00).markerAnnotate(689574854, iIntValue, str2, str3);
            }
        }
    }
}
