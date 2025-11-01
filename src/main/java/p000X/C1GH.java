package p000X;

import android.util.Pair;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1GH */
/* loaded from: classes2.dex */
public final class C1GH {
    public boolean A00;
    public final C0SJ A02 = new C0SJ(0);
    public final C0SJ A01 = new C0SJ(0);
    public final C273418w A03 = C273518x.A00(66918);

    public final synchronized void A00(String str, TimeUnit timeUnit, long j) {
        if (!this.A00) {
            this.A02.put(str, new Pair(Long.valueOf(j), timeUnit));
        }
    }
}
