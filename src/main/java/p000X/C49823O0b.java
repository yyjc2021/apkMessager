package p000X;

import java.util.concurrent.CountDownLatch;

/* renamed from: X.O0b, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49823O0b implements InterfaceC50484OUw {
    public final /* synthetic */ InterfaceC50484OUw A00;
    public final /* synthetic */ NFD A01;
    public final /* synthetic */ SX7 A02;
    public final /* synthetic */ CountDownLatch A03;

    public C49823O0b(InterfaceC50484OUw interfaceC50484OUw, NFD nfd, SX7 sx7, CountDownLatch countDownLatch) {
        this.A01 = nfd;
        this.A02 = sx7;
        this.A03 = countDownLatch;
        this.A00 = interfaceC50484OUw;
    }

    @Override // p000X.InterfaceC50484OUw
    public void onFailure(Throwable th) {
        this.A00.onFailure(th);
        this.A03.countDown();
    }
}
