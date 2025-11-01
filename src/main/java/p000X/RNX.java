package p000X;

/* loaded from: classes10.dex */
public final class RNX implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayer$FbHeroPlayerListener$onStartBuffering$1";
    public final /* synthetic */ C51063OjQ A00;

    public RNX(C51063OjQ c51063OjQ) {
        this.A00 = c51063OjQ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C02M.A05("FbHeroPlayer.mVideoPlayerListener.onStartBuffering", -511367466);
        try {
            this.A00.A0R.CVp();
            C02M.A00(-549442705);
        } catch (Throwable th) {
            C02M.A00(1598595786);
            throw th;
        }
    }
}
