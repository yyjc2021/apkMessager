package p000X;

import com.facebook.fbshorts.analytics.interruption.FbShortsInterruptionStateManager;

/* renamed from: X.KQy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42920KQy implements Runnable {
    public static final String __redex_internal_original_name = "FbShortsInterruptionStateManager$interruptionTimeout$1";
    public final /* synthetic */ FbShortsInterruptionStateManager A00;

    public RunnableC42920KQy(FbShortsInterruptionStateManager fbShortsInterruptionStateManager) {
        this.A00 = fbShortsInterruptionStateManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1BN.A09();
        FbShortsInterruptionStateManager fbShortsInterruptionStateManager = this.A00;
        if (fbShortsInterruptionStateManager.A03.compareAndSet(true, false)) {
            C41639Jkv c41639Jkv = (C41639Jkv) C273418w.A0D(fbShortsInterruptionStateManager.A00);
            C0M4 c0m4 = c41639Jkv.A05.A00;
            C18N.A0W(c0m4).markerAnnotate(594094608, "fail_reason", "timeout");
            C41639Jkv.A00(c41639Jkv);
            C18N.A0W(c0m4).markerEnd(594094608, (short) 3);
            ((C40707JPa) C273418w.A0D(c41639Jkv.A03)).A01.incrementAndGet();
            JRH jrh = c41639Jkv.A01;
            long jCurrentMonotonicTimestamp = C18N.A0W(c0m4).currentMonotonicTimestamp();
            jrh.A01.markerAnnotate(1012337920, jrh.A00, "fail_message", "timeout");
            JRH.A00(jrh, jCurrentMonotonicTimestamp, (short) 3);
            if (c41639Jkv.A06) {
                JYA jya = c41639Jkv.A00;
                int i = jya.A01;
                int i2 = jya.A00;
                InterfaceC17960lN interfaceC17960lN = jya.A03;
                if (interfaceC17960lN == null) {
                    C24750yX.A0O("clock");
                    throw C0RU.createAndThrow();
                }
                jya.A02(i, i2, interfaceC17960lN.now(), "timeout");
            }
        }
    }
}
