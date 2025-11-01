package p000X;

/* renamed from: X.Oke, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC51130Oke implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayer$FbHeroPlayerListener$onVideoSizeChanged$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C51063OjQ A02;

    public RunnableC51130Oke(C51063OjQ c51063OjQ, int i, int i2) {
        this.A02 = c51063OjQ;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C02M.A05("FbHeroPlayer.onVideoSizeChanged", -51797887);
        try {
            C51063OjQ c51063OjQ = this.A02;
            int i = this.A01;
            int i2 = this.A00;
            c51063OjQ.A0R.Cdt(i, i2);
            C188798v6 c188798v6 = c51063OjQ.A03;
            if (c188798v6 != null) {
                c188798v6.A01 = i;
                c188798v6.A00 = i2;
            }
            C02M.A00(-1488213223);
        } catch (Throwable th) {
            C02M.A00(2135712434);
            throw th;
        }
    }
}
