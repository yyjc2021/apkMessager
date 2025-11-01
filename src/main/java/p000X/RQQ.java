package p000X;

/* loaded from: classes10.dex */
public final class RQQ implements Runnable {
    public static final String __redex_internal_original_name = "WhatsAppWorkers$schedule$wrapped$1";
    public final /* synthetic */ C52C A00;
    public final /* synthetic */ Runnable A01;

    public RQQ(C52C c52c, Runnable runnable) {
        this.A00 = c52c;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C52C.A01.execute(this.A01);
    }
}
