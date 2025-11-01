package p000X;

import java.util.concurrent.CountDownLatch;

/* renamed from: X.NeZ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48988NeZ implements InterfaceC93254Yl {
    public final CountDownLatch A00 = new CountDownLatch(1);
    public volatile boolean A01;

    @Override // p000X.InterfaceC93254Yl
    public void Ceb(boolean z) {
        this.A01 = z;
        this.A00.countDown();
    }
}
