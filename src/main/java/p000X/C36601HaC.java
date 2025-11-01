package p000X;

import java.util.Map;

/* renamed from: X.HaC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36601HaC {
    public final Object A00 = AnonymousClass001.A0S();
    public final Map A01 = AnonymousClass001.A0w();

    public int A00(HTZ htz, HTZ htz2, String str) {
        int iIncrementAndGet;
        C36693Hbg c36693Hbg = new C36693Hbg(htz2.A04, htz.A04, str);
        synchronized (this.A00) {
            Map map = this.A01;
            Integer num = (Integer) map.get(c36693Hbg);
            if (num != null) {
                iIncrementAndGet = num.intValue();
            } else {
                iIncrementAndGet = HYY.A00.incrementAndGet();
                map.put(c36693Hbg, Integer.valueOf(iIncrementAndGet));
            }
        }
        return iIncrementAndGet;
    }
}
