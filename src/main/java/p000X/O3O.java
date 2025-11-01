package p000X;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final /* synthetic */ class O3O implements OVT {
    public /* synthetic */ CountDownLatch A00;
    public /* synthetic */ AtomicReference A01;

    @Override // p000X.OVT
    public final /* synthetic */ void BwU(AnonymousClass416 anonymousClass416) {
        if (anonymousClass416.A0F()) {
            this.A01.set(anonymousClass416.A05());
        }
        this.A00.countDown();
    }
}
