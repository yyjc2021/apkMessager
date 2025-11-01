package p000X;

import java.util.Map;

/* renamed from: X.3XH, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3XH implements Runnable {
    public static final String __redex_internal_original_name = "TimeLimitedCache$$ExternalSyntheticLambda0";
    public final /* synthetic */ C3Ib A00;

    public /* synthetic */ C3XH(C3Ib c3Ib) {
        this.A00 = c3Ib;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3Ib c3Ib = this.A00;
        Map map = c3Ib.A04;
        C28051Cd c28051Cd = c3Ib.A03;
        map.remove(String.valueOf(c28051Cd));
        C48c c48c = c3Ib.A00;
        c48c.Co4(c28051Cd);
        c48c.Co4(c3Ib.A02);
        c48c.commit();
    }
}
