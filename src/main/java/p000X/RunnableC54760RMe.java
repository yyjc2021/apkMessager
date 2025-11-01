package p000X;

/* renamed from: X.RMe */
/* loaded from: classes10.dex */
public final class RunnableC54760RMe implements Runnable {
    public static final String __redex_internal_original_name = "MsgrGrootPlayerImpl$pause$1";
    public final /* synthetic */ R96 A00;

    public RunnableC54760RMe(R96 r96) {
        this.A00 = r96;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C50905Ogl.A03(this.A00.A02, null, true);
        } catch (Exception e) {
            C18960nH.A0H("MsgrGrootPlayerImpl", "Error pausing playback", e);
        }
    }
}
