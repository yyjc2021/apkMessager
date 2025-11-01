package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Dfb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28714Dfb implements Runnable {
    public static final String __redex_internal_original_name = "AAMSpeakingStateController$bindUris$1$1";
    public final /* synthetic */ E93 A00;
    public final /* synthetic */ AtomicBoolean A01;

    public RunnableC28714Dfb(E93 e93, AtomicBoolean atomicBoolean) {
        this.A01 = atomicBoolean;
        this.A00 = e93;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A01.compareAndSet(false, true)) {
            return;
        }
        this.A00.Bqi();
    }
}
