package p000X;

/* loaded from: classes10.dex */
public final class ROU implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceVideoInputImpl$generateOesTextureBuffer$2$1";
    public final /* synthetic */ C51861P6u A00;

    public ROU(C51861P6u c51861P6u) {
        this.A00 = c51861P6u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51861P6u c51861P6u = this.A00;
        c51861P6u.A08 = false;
        if (c51861P6u.A07) {
            c51861P6u.A07 = true;
            if (!c51861P6u.A0B || c51861P6u.A08) {
                return;
            }
            c51861P6u.A05.A04.A05(c51861P6u, false);
        }
    }
}
