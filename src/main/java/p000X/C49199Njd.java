package p000X;

import java.util.concurrent.CountDownLatch;

/* renamed from: X.Njd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49199Njd implements InterfaceC50450OTf {
    public CountDownLatch A00 = new CountDownLatch(1);
    public boolean A01 = true;

    @Override // p000X.InterfaceC50450OTf
    public synchronized void CAi(boolean z) {
        this.A01 = z;
        this.A00.countDown();
    }
}
