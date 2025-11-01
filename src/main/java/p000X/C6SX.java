package p000X;

import java.util.concurrent.Future;

/* renamed from: X.6SX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6SX {
    public Future A00;
    public final C273418w A01 = C273518x.A00(147528);
    public final String A02;

    public C6SX(String str) {
        this.A02 = str;
    }

    public final void A00(Runnable runnable, boolean z) {
        if (!z) {
            runnable.run();
            return;
        }
        Future future = this.A00;
        if (future != null) {
            future.cancel(false);
        }
        this.A00 = null;
        this.A00 = ((InterfaceC88614Az) C273418w.A0D(this.A01)).DDo(C0RG.A01, C0RG.A00, runnable, this.A02);
    }
}
