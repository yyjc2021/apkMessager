package p000X;

/* loaded from: classes10.dex */
public final class ROV implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceVideoInputImpl$generateOesTextureBuffer$2";
    public final /* synthetic */ C51861P6u A00;

    public ROV(C51861P6u c51861P6u) {
        this.A00 = c51861P6u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51861P6u c51861P6u = this.A00;
        c51861P6u.A05.A04.A01().post(new ROU(c51861P6u));
    }
}
