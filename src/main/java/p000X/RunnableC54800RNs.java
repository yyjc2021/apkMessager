package p000X;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.RNs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54800RNs implements Runnable {
    public static final String __redex_internal_original_name = "HeroPlayer$1";
    public final /* synthetic */ C118835ih A00;

    public RunnableC54800RNs(C118835ih c118835ih) {
        this.A00 = c118835ih;
    }

    @Override // java.lang.Runnable
    public void run() {
        C118835ih c118835ih = this.A00;
        AtomicLong atomicLong = C118835ih.A0h;
        Object obj = c118835ih.A0K;
        synchronized (obj) {
            obj.notifyAll();
        }
    }
}
