package p000X;

/* loaded from: classes10.dex */
public final class RUK implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceVideoInputImpl$notifySourceSizeChanged$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C51861P6u A02;

    public RUK(C51861P6u c51861P6u, int i, int i2) {
        this.A02 = c51861P6u;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51861P6u c51861P6u = this.A02;
        c51861P6u.A02 = this.A01;
        c51861P6u.A01 = this.A00;
    }
}
