package p000X;

/* loaded from: classes8.dex */
public final class KVS implements Runnable {
    public static final String __redex_internal_original_name = "CountdownTimerManager$maybeUpdateCountdownFuture$1";
    public final /* synthetic */ InterfaceC164647mX A00;
    public final /* synthetic */ C41625Jkg A01;

    public KVS(InterfaceC164647mX interfaceC164647mX, C41625Jkg c41625Jkg) {
        this.A01 = c41625Jkg;
        this.A00 = interfaceC164647mX;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C89744Gn c89744Gn;
        C41625Jkg c41625Jkg = this.A01;
        long jA00 = c41625Jkg.A01.A00(this.A00);
        if (jA00 <= 0 && (c89744Gn = (C89744Gn) c41625Jkg.A06.get()) != null) {
            c89744Gn.A00(new C40478JFx());
        }
        c41625Jkg.A00.A00(Long.valueOf(AbstractC93734aB.A07(jA00)));
    }
}
