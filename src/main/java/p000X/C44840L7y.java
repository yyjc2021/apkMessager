package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.L7y */
/* loaded from: classes9.dex */
public final class C44840L7y implements C4Z3, OVU, InterfaceC163287kC, C4Z4 {
    public final OVS A00;
    public final AnonymousClass416 A01;
    public final Executor A02;

    public C44840L7y(OVS ovs, AnonymousClass416 anonymousClass416, Executor executor) {
        this.A02 = executor;
        this.A00 = ovs;
        this.A01 = anonymousClass416;
    }

    @Override // p000X.C4Z3
    public final void BtE() {
        this.A01.A06();
    }

    @Override // p000X.C4Z4
    public final void DO4(AnonymousClass416 anonymousClass416) {
        this.A02.execute(new L7z(this, anonymousClass416));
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
