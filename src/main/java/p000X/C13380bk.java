package p000X;

import android.os.Handler;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13380bk extends AbstractC13350bh implements InterfaceC13270bZ, InterfaceC13110bJ {
    public long A00;
    public long A01;
    public Handler A02;
    public Runnable A03;
    public Runnable A04;
    public ConcurrentLinkedQueue A05;
    public AtomicBoolean A06;

    @Override // p000X.InterfaceC13110bJ
    public void ARy(boolean z) {
        this.A00 = z ? this.A01 : 60000L;
        this.A02.removeCallbacks(this.A03);
        this.A02.postDelayed(this.A03, this.A00);
    }

    @Override // p000X.InterfaceC13270bZ
    public void Cj0(C13320be c13320be) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.A05;
        concurrentLinkedQueue.add(c13320be);
        if (concurrentLinkedQueue.size() >= 256) {
            AtomicBoolean atomicBoolean = this.A06;
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            this.A02.post(this.A04);
        }
    }

    @Override // p000X.InterfaceC13270bZ
    public void start() {
        this.A02.postDelayed(this.A03, this.A00);
    }
}
