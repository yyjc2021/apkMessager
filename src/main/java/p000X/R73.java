package p000X;

import android.os.SystemClock;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class R73 implements InterfaceC22228Ai6 {
    public final /* synthetic */ R8S A00;

    public R73(R8S r8s) {
        this.A00 = r8s;
    }

    @Override // p000X.InterfaceC22228Ai6
    public void BtX(C9TU c9tu) {
        R8S r8s = this.A00;
        r8s.A07 = c9tu;
        CountDownLatch countDownLatch = r8s.A05;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // p000X.InterfaceC22228Ai6
    public void Bta() {
        CountDownLatch countDownLatch = this.A00.A05;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // p000X.InterfaceC22228Ai6
    public void Btg(long j) {
    }

    @Override // p000X.InterfaceC22228Ai6
    public void Bth(long j) {
    }

    @Override // p000X.InterfaceC22228Ai6
    public void Bti(long j) {
        this.A00.A03.A02(C53759QaS.A0X, Long.valueOf(j));
    }

    @Override // p000X.InterfaceC22228Ai6
    public void CMq(double d) {
        InterfaceC55902Rs4 interfaceC55902Rs4;
        InterfaceC56147Rwm interfaceC56147Rwm = this.A00.A08.A06;
        if (interfaceC56147Rwm == null || (interfaceC55902Rs4 = ((C51671OxO) interfaceC56147Rwm).A04) == null) {
            return;
        }
        if (C54138Qq1.A0A()) {
            interfaceC55902Rs4.COR();
        } else {
            C18N.A1C(C54138Qq1.A00(), new Object[]{interfaceC55902Rs4, Double.valueOf(d)}, 13);
        }
    }

    @Override // p000X.InterfaceC22228Ai6
    public long now() {
        return SystemClock.elapsedRealtime();
    }
}
