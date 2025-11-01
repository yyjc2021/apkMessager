package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class L83 implements C4Z4 {
    public final OVS A00;
    public final AnonymousClass416 A01;
    public final Executor A02;

    public L83(OVS ovs, AnonymousClass416 anonymousClass416, Executor executor) {
        this.A02 = executor;
        this.A00 = ovs;
        this.A01 = anonymousClass416;
    }

    @Override // p000X.C4Z4
    public final void DO4(AnonymousClass416 anonymousClass416) {
        this.A02.execute(new L99(this, anonymousClass416));
    }
}
