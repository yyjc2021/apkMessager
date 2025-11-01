package p000X;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public final class K5B implements AnonymousClass495 {
    public final /* synthetic */ JKW A00;
    public final /* synthetic */ JKW A01;
    public final /* synthetic */ CountDownLatch A02;

    public K5B(JKW jkw, JKW jkw2, CountDownLatch countDownLatch) {
        this.A01 = jkw;
        this.A02 = countDownLatch;
        this.A00 = jkw2;
    }

    @Override // p000X.AnonymousClass495
    public void BtJ(C4AG c4ag) {
        this.A02.countDown();
    }

    @Override // p000X.AnonymousClass495
    public void C4U(C4AG c4ag) {
        try {
            this.A00.A00 = c4ag.Anr();
        } finally {
            this.A02.countDown();
        }
    }

    @Override // p000X.AnonymousClass495
    public void CHJ(C4AG c4ag) {
        if (c4ag.BXc()) {
            try {
                this.A01.A00 = c4ag.BAr();
            } finally {
                this.A02.countDown();
            }
        }
    }

    @Override // p000X.AnonymousClass495
    public void CN0(C4AG c4ag) {
    }
}
