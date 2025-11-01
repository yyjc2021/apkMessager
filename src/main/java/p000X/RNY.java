package p000X;

/* loaded from: classes10.dex */
public final class RNY implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayer$FbHeroPlayerListener$onStopBuffering$1";
    public final /* synthetic */ C51063OjQ A00;

    public RNY(C51063OjQ c51063OjQ) {
        this.A00 = c51063OjQ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C02M.A05("FbHeroPlayer.mVideoPlayerListener.onStopBuffering", 1851883932);
        try {
            this.A00.A0R.CWx();
            C02M.A00(-1865758384);
        } catch (Throwable th) {
            C02M.A00(657817368);
            throw th;
        }
    }
}
