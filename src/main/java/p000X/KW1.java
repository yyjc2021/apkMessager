package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class KW1 implements Runnable {
    public static final String __redex_internal_original_name = "FBIconImpl$getCachedDrawable$lambda$9$$inlined$tracePoint$2";
    public final /* synthetic */ Drawable A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C03G A02;

    public KW1(Drawable drawable, C41797Jnk c41797Jnk, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A02 = c03g;
        this.A00 = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "fbicon_unwrap_drawable");
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC125515vV.A01(this.A00), "fbicon_unwrap_drawable", this.A02);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "fbicon_unwrap_drawable");
            throw th;
        }
    }
}
