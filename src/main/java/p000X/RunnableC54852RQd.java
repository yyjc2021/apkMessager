package p000X;

/* renamed from: X.RQd */
/* loaded from: classes10.dex */
public final class RunnableC54852RQd implements Runnable {
    public static final String __redex_internal_original_name = "MsgrGrootPlayerImpl$seekTo$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ R96 A01;

    public RunnableC54852RQd(R96 r96, int i) {
        this.A01 = r96;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            R96 r96 = this.A01;
            if (r96.A03.get()) {
                r96.A02.Cud(this.A00);
            }
        } catch (Exception e) {
            C18960nH.A0H("MsgrGrootPlayerImpl", "Error seeking to position", e);
        }
    }
}
