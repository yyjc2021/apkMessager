package p000X;

/* renamed from: X.RMg */
/* loaded from: classes10.dex */
public final class RunnableC54762RMg implements Runnable {
    public static final String __redex_internal_original_name = "MsgrGrootPlayerImpl$release$1";
    public final /* synthetic */ R96 A00;

    public RunnableC54762RMg(R96 r96) {
        this.A00 = r96;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.A00.A02.release();
        } catch (Exception e) {
            C18960nH.A0H("MsgrGrootPlayerImpl", "Error releasing player", e);
        }
    }
}
