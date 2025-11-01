package p000X;

import java.util.concurrent.CountDownLatch;

/* renamed from: X.5i0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5i0 implements C4Z3, OVU, InterfaceC163287kC {
    public final CountDownLatch A00 = new CountDownLatch(1);

    public /* synthetic */ C5i0(C7NC c7nc) {
    }

    @Override // p000X.C4Z3
    public final void BtE() {
        this.A00.countDown();
    }

    @Override // p000X.OVU
    public final void onFailure(Exception exc) {
        this.A00.countDown();
    }

    @Override // p000X.InterfaceC163287kC
    public final void onSuccess(Object obj) {
        this.A00.countDown();
    }

    public C5i0() {
    }
}
