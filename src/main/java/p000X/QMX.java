package p000X;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public final class QMX {
    public final ConcurrentHashMap A00 = AbstractC50863Ofy.A15();

    public R6B A00(String str) {
        R6B r6b = (R6B) this.A00.get(str);
        if (r6b != null) {
            return r6b;
        }
        throw AbstractC10760Rg.A06("input not set ", str);
    }
}
