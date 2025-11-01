package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class L82 implements C4Z3, OVU, InterfaceC163287kC, C4Z4 {
    public final OSR A00;
    public final AnonymousClass416 A01;
    public final Executor A02;

    public L82(OSR osr, AnonymousClass416 anonymousClass416, Executor executor) {
        this.A02 = executor;
        this.A00 = osr;
        this.A01 = anonymousClass416;
    }

    @Override // p000X.C4Z3
    public final void BtE() {
        this.A01.A06();
    }

    @Override // p000X.C4Z4
    public final void DO4(AnonymousClass416 anonymousClass416) {
        this.A02.execute(new L98(this, anonymousClass416));
    }

    @Override // p000X.OVU
    public final void onFailure(Exception exc) {
        this.A01.A0C(exc);
    }

    @Override // p000X.InterfaceC163287kC
    public final void onSuccess(Object obj) {
        this.A01.A0D(obj);
    }
}
