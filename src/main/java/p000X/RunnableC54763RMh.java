package p000X;

/* renamed from: X.RMh */
/* loaded from: classes10.dex */
public final class RunnableC54763RMh implements Runnable {
    public static final String __redex_internal_original_name = "MsgrGrootPlayerImpl$start$1";
    public final /* synthetic */ R96 A00;

    public RunnableC54763RMh(R96 r96) {
        this.A00 = r96;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.A00.A02.ChI();
        } catch (Exception e) {
            C18960nH.A0H("MsgrGrootPlayerImpl", "Error starting playback", e);
        }
    }
}
