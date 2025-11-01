package p000X;

import java.util.concurrent.Semaphore;

/* renamed from: X.R3n, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54388R3n implements C4EC {
    public final C52970PwY A00;
    public final Semaphore A01;
    public final C4AP A02;

    public C54388R3n(AnonymousClass456 anonymousClass456, C2AW c2aw) {
        C0CO.A02(anonymousClass456);
        C0CO.A01(Boolean.valueOf(C18O.A1T(c2aw.A01)));
        this.A00 = new C52970PwY();
        this.A01 = new Semaphore(1);
        this.A02 = new C54390R3q(this);
        anonymousClass456.CmS(this);
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
        Semaphore semaphore = this.A01;
        if (semaphore.tryAcquire()) {
            semaphore.release();
        }
    }
}
