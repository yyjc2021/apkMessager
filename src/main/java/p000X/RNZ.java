package p000X;

/* loaded from: classes10.dex */
public final class RNZ implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayer$FbHeroPlayerListener$onVideoComplete$1";
    public final /* synthetic */ C51063OjQ A00;

    public RNZ(C51063OjQ c51063OjQ) {
        this.A00 = c51063OjQ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C02M.A05("FbHeroPlayer.mVideoPlayerListener.onStreamComplete", 128231054);
        try {
            C51063OjQ c51063OjQ = this.A00;
            c51063OjQ.A0R.CXH(c51063OjQ.A05.A0O);
            C02M.A00(-32386035);
        } catch (Throwable th) {
            C02M.A00(794600920);
            throw th;
        }
    }
}
