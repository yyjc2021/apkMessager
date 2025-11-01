package p000X;

/* loaded from: classes10.dex */
public final class RSL implements Runnable {
    public static final String __redex_internal_original_name = "DashMediaSource$2";
    public final /* synthetic */ C7ZD A00;
    public final /* synthetic */ C51450OtX A01;

    public RSL(C7ZD c7zd, C51450OtX c51450OtX) {
        this.A01 = c51450OtX;
        this.A00 = c7zd;
    }

    @Override // java.lang.Runnable
    public void run() throws C52138Pcm {
        boolean z = this.A00.A10;
        C51450OtX c51450OtX = this.A01;
        if (z) {
            C51450OtX.A08(c51450OtX, false);
        } else {
            C51450OtX.A07(c51450OtX, false);
        }
    }
}
