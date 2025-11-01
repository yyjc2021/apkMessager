package p000X;

/* renamed from: X.Okg */
/* loaded from: classes10.dex */
public final class RunnableC51132Okg implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayer$FbHeroPlayerListener$onDrawnToSurface$1";
    public final /* synthetic */ C51065OjS A00;
    public final /* synthetic */ C51063OjQ A01;

    public RunnableC51132Okg(C51065OjS c51065OjS, C51063OjQ c51063OjQ) {
        this.A00 = c51065OjS;
        this.A01 = c51063OjQ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C02M.A05("FbHeroPlayer.mVideoPlayerListener.onDrawnToSurface", -2089467821);
        try {
            C51073Oja c51073Oja = this.A00.A01;
            if (c51073Oja != null) {
                this.A01.A0R.BoZ(c51073Oja.A0o);
            }
            C02M.A00(-1078931914);
        } catch (Throwable th) {
            C02M.A00(1872930183);
            throw th;
        }
    }
}
