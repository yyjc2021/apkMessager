package p000X;

/* renamed from: X.OBd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50065OBd implements Runnable {
    public static final String __redex_internal_original_name = "TigonNetworkSessionListenerManagerModule$1$1";
    public final /* synthetic */ OHZ A00;
    public final /* synthetic */ Runnable A01;

    public RunnableC50065OBd(OHZ ohz, Runnable runnable) {
        this.A00 = ohz;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            AbstractC13400bm.A00(this.A00.A01, -1727435135);
        } catch (IllegalArgumentException | SecurityException unused) {
        }
        this.A01.run();
    }
}
