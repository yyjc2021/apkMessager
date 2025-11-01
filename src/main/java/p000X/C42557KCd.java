package p000X;

import android.os.Handler;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.KCd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42557KCd implements InterfaceC44283Ku4 {

    /* renamed from: $t */
    public final int f2393$t;
    public final Object A00;

    public C42557KCd(Object obj, int i) {
        this.f2393$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44283Ku4
    public final void C7D() {
        if (2 - this.f2393$t != 0) {
            ((CountDownLatch) this.A00).countDown();
        } else {
            ((Handler) ((C37523HsI) this.A00).A06.get()).post(new RunnableC42940KRs(this));
        }
    }
}
