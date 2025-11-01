package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.2Kj */
/* loaded from: classes2.dex */
public final class C50502Kj implements InterfaceC88784By {
    public final C2EG A00;
    public final Executor A01;
    public final InterfaceC88784By A02;
    public final InterfaceC872143w A03;
    public final boolean A04;

    public C50502Kj(C2EG c2eg, InterfaceC88784By interfaceC88784By, InterfaceC872143w interfaceC872143w, Executor executor, boolean z) {
        if (executor == null) {
            C0CO.A02(executor);
            throw C0RU.createAndThrow();
        }
        this.A01 = executor;
        this.A00 = c2eg;
        this.A02 = interfaceC88784By;
        this.A03 = interfaceC872143w;
        this.A04 = z;
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        this.A02.CjS(new C2LR(interfaceC877346o, c4Hb, this, this.A03, this.A04), c4Hb);
    }
}
