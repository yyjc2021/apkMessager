package p000X;

/* loaded from: classes11.dex */
public final class Tu4 implements Runnable {
    public static final String __redex_internal_original_name = "GiftBoxOverlayView$onCompleteDetachRunnable$1";
    public final /* synthetic */ C56358S3b A00;

    public Tu4(C56358S3b c56358S3b) {
        this.A00 = c56358S3b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C56358S3b c56358S3b = this.A00;
        c56358S3b.removeCallbacks(c56358S3b.A04);
        c56358S3b.removeCallbacks(c56358S3b.A03);
        c56358S3b.A06 = true;
        C56353S2i c56353S2i = c56358S3b.A01;
        if (c56353S2i != null) {
            C62D c62d = c56353S2i.A0F;
            if (c62d != null) {
                c62d.A02();
            }
            c56353S2i.A0F = null;
        }
    }
}
