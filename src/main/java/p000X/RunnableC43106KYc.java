package p000X;

import android.graphics.Color;

/* renamed from: X.KYc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43106KYc implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$14";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ IF9 A01;
    public final /* synthetic */ I14 A02;
    public final /* synthetic */ C2IM A03;
    public final /* synthetic */ C03G A04;

    public RunnableC43106KYc(C41797Jnk c41797Jnk, IF9 if9, I14 i14, C2IM c2im, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A04 = c03g;
        this.A01 = if9;
        this.A03 = c2im;
        this.A02 = i14;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A00;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_apply_content_protection");
            C03G c03g = this.A04;
            IF9 if9 = this.A01;
            float f = if9.A03;
            if (f > 0.0f) {
                C2IM c2im = this.A03;
                c2im.A2n(Color.argb((int) (if9.A02 * 255.0f), 0, 0, 0));
                c2im.A01.A05 = AbstractC22352AkD.A01(c2im, 0.0f);
                c2im.A2d(0.0f);
                c2im.A2f(f);
            }
            if (if9.A01 > 0.0f) {
                C2IK c2ik = this.A03.A01;
                c2ik.A04 = AbstractC22352AkD.A01(r0, r1);
                c2ik.A0N = Color.argb((int) (if9.A00 * 255.0f), 0, 0, 0);
            }
            AbstractC36438HSt.A1K(c41797Jnk, null, "fds_text_apply_content_protection", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A00, "fds_text_apply_content_protection");
            throw th;
        }
    }
}
