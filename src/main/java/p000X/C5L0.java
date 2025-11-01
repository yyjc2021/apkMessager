package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.5L0 */
/* loaded from: classes4.dex */
public final class C5L0 implements C4Z4 {
    public OVU A00;
    public final Object A01 = new Object();
    public final Executor A02;

    public C5L0(OVU ovu, Executor executor) {
        this.A02 = executor;
        this.A00 = ovu;
    }

    @Override // p000X.C4Z4
    public final void DO4(AnonymousClass416 anonymousClass416) {
        if (anonymousClass416.A0F() || anonymousClass416.A05) {
            return;
        }
        synchronized (this.A01) {
        }
        this.A02.execute(new RunnableC50088OCa(this, anonymousClass416));
    }
}
