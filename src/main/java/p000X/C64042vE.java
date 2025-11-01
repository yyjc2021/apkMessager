package p000X;

import com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchEnd;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2vE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64042vE implements InterfaceC162417ih {

    /* renamed from: $t */
    public final int f260$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C64042vE(C4H1 c4h1, ThreadKey threadKey, int i) {
        this.f260$t = i;
        switch (i) {
            case 0:
            case 2:
                this.A00 = c4h1;
                this.A01 = threadKey;
                break;
            case 1:
            default:
                this.A01 = threadKey;
                this.A00 = c4h1;
                break;
        }
    }

    @Override // p000X.InterfaceC162417ih
    public final void C5C() {
        if (1 - this.f260$t != 0) {
            ((C4H1) this.A00).A01((ThreadKey) this.A01, "MsysThreadViewLauncher parallel fetch title bar completed");
            return;
        }
        ThreadKey threadKey = (ThreadKey) this.A01;
        C25W.A01(null, new ThreadViewParallelFetchEnd(C18O.A03(threadKey)));
        ((C4H1) this.A00).A01(threadKey, "MsysThreadViewLauncher parallel fetch message list completed");
    }
}
