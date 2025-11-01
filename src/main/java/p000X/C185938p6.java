package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.8p6 */
/* loaded from: classes5.dex */
public final class C185938p6 {
    public long A00;
    public AtomicLong A01;
    public final C273418w A02 = C273318u.A00(131137);

    @NeverInline
    public C185938p6() {
    }

    @NeverInline
    public final void A00() {
        this.A00 = ((Random) this.A02.A00.get()).nextLong();
        this.A01 = new AtomicLong(0L);
    }
}
