package p000X;

import android.graphics.Color;
import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class KZF implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSIcon$AbstractBuilder$createDrawable$lambda$5$$inlined$tracePoint$2";
    public final /* synthetic */ Drawable A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ IF6 A02;
    public final /* synthetic */ I13 A03;
    public final /* synthetic */ C40281J8b A04;
    public final /* synthetic */ C03G A05;

    public KZF(Drawable drawable, C41797Jnk c41797Jnk, IF6 if6, I13 i13, C40281J8b c40281J8b, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A05 = c03g;
        this.A02 = if6;
        this.A03 = i13;
        this.A00 = drawable;
        this.A04 = c40281J8b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_icon_drop_shadow_creation");
            C03G c03g = this.A05;
            IF6 if6 = this.A02;
            int iArgb = Color.argb((int) (if6.A03 * 255.0f), 0, 0, 0);
            float f = if6.A04;
            float f2 = if6.A02;
            float f3 = if6.A01;
            AbstractC36438HSt.A1K(c41797Jnk, new C37898Hzo(this.A00, Float.valueOf(f), Float.valueOf(f3), Float.valueOf(f2), this.A04, ((AbstractC37931I1b) this.A03).A04.A0E.A01(if6.A00), iArgb), "fds_icon_drop_shadow_creation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "fds_icon_drop_shadow_creation");
            throw th;
        }
    }
}
