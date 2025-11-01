package p000X;

import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KTU implements Runnable {
    public static final String __redex_internal_original_name = "CountdownTimerManager$updateCountdownFuture$1";
    public final /* synthetic */ C41625Jkg A00;

    public KTU(C41625Jkg c41625Jkg) {
        this.A00 = c41625Jkg;
    }

    @Override // java.lang.Runnable
    public void run() {
        C41625Jkg c41625Jkg = this.A00;
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) c41625Jkg.A05.get();
        if (interfaceC164647mX == null) {
            c41625Jkg.A00.A00(0L);
            C41625Jkg.A00(c41625Jkg);
            return;
        }
        AnonymousClass713 anonymousClass713 = c41625Jkg.A01;
        c41625Jkg.A04.set(c41625Jkg.A02.schedule(this, anonymousClass713.A01(interfaceC164647mX) ? 2147483647L : 1000L, TimeUnit.MILLISECONDS));
        long jA00 = anonymousClass713.A00(interfaceC164647mX);
        if (jA00 <= 0) {
            C41625Jkg.A00(c41625Jkg);
            C89744Gn c89744Gn = (C89744Gn) c41625Jkg.A06.get();
            if (c89744Gn != null) {
                c89744Gn.A00(new C40478JFx());
            }
        }
        c41625Jkg.A00.A00(Long.valueOf(AbstractC93734aB.A07(jA00)));
    }
}
