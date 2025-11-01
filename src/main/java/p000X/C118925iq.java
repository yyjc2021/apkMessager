package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.5iq */
/* loaded from: classes4.dex */
public final class C118925iq {
    public final Map A00;

    public C118925iq(int i) {
        this.A00 = new LinkedHashMap();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.5iq) */
    public static final synchronized String A00(C118925iq c118925iq, String str, boolean z, boolean z2) {
        String strA0P;
        synchronized (c118925iq) {
            C24750yX.A0G(str, 0);
            String strA0Z = z ? AbstractC10760Rg.A0Z(str, "_start") : z2 ? AbstractC10760Rg.A0Z(str, "_end") : str;
            C24750yX.A0G(strA0Z, 0);
            Map map = c118925iq.A00;
            Integer num = (Integer) map.get(strA0Z);
            strA0P = AbstractC10760Rg.A0P(str, '_', num != null ? num.intValue() : 0);
            Integer num2 = (Integer) map.get(strA0Z);
            int iIntValue = num2 != null ? num2.intValue() : 0;
            if (iIntValue < 5) {
                iIntValue++;
            }
            map.put(strA0Z, Integer.valueOf(iIntValue));
            if (z) {
                strA0P = AbstractC10760Rg.A0Z(strA0P, "_start");
            } else if (z2) {
                strA0P = AbstractC10760Rg.A0Z(strA0P, "_end");
            }
        }
        return strA0P;
    }

    public final synchronized void A01() {
        this.A00.clear();
    }

    public C118925iq() {
        this(5);
    }
}
