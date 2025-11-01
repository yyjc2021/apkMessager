package p000X;

/* renamed from: X.ROe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54812ROe implements Runnable {
    public static final String __redex_internal_original_name = "WifiScanOperation$2";
    public final /* synthetic */ C51717Oym A00;

    public RunnableC54812ROe(C51717Oym c51717Oym) {
        this.A00 = c51717Oym;
    }

    @Override // java.lang.Runnable
    public void run() {
        C51717Oym c51717Oym = this.A00;
        synchronized (c51717Oym) {
            if (c51717Oym.A0A) {
                C52308PkN c52308PkN = new C52308PkN(PeV.TIMEOUT);
                C51717Oym.A00(c51717Oym);
                c51717Oym.A04(c52308PkN);
            }
        }
    }
}
