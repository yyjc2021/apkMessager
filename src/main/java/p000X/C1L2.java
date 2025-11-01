package p000X;

import java.util.Map;

/* renamed from: X.1L2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1L2 {
    public static C1L2 A01;
    public final C1KS A00;

    public C1L2(C1KS c1ks) {
        this.A00 = c1ks;
    }

    public void A00(C48K c48k, int i, int i2, boolean z) {
        C1KS c1ks = this.A00;
        if (!c1ks.A00 || (c48k instanceof C1L8)) {
            return;
        }
        String strA00 = C1M8.A00(c48k.A02());
        if ("".equals(strA00)) {
            strA00 = AnonymousClass001.A0X(c48k);
        }
        C1MA c1maA04 = c48k.A04();
        Integer numValueOf = Integer.valueOf(i2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strA00);
        stringBuffer.append("_");
        stringBuffer.append(i);
        stringBuffer.append("_");
        stringBuffer.append(numValueOf != null ? numValueOf.intValue() : 0);
        String string = stringBuffer.toString();
        Map map = c1ks.A01.A00;
        C1M9 c1m9 = (C1M9) map.get(string);
        if (c1m9 != null) {
            if (c1maA04 != null) {
                C1MA c1ma = c1m9.A08;
                c1ma.A02.putAll(c1maA04.A02);
                c1ma.A01.putAll(c1maA04.A01);
                c1ma.A00.putAll(c1maA04.A00);
            }
            try {
                c1m9.A00(z ? 4 : 2);
                c1ks.Bfi(c1m9);
                map.remove(string);
            } catch (Throwable th) {
                C18960nH.A0K("MBLog", "Failed to end event for %s with trigger id: %d and key: %d, is timed out: %s ", th, strA00, Integer.valueOf(i), numValueOf, Boolean.valueOf(z));
            }
        }
    }
}
