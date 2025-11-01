package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class KYV implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSIcon$AbstractBuilder$getDrawable$lambda$2$$inlined$tracePoint$1";
    public final /* synthetic */ Resources A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C40281J8b A03;
    public final /* synthetic */ C03G A04;

    public KYV(Resources resources, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C40281J8b c40281J8b, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A04 = c03g;
        this.A03 = c40281J8b;
        this.A00 = resources;
        this.A01 = c41797Jnk2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_icon_cache_lookup");
            C03G c03g = this.A04;
            C17340kF c17340kF = AbstractC41831JpM.A00;
            C40281J8b c40281J8b = this.A03;
            Resources resources = this.A00;
            Drawable.ConstantState constantState = (Drawable.ConstantState) c17340kF.A03(c40281J8b);
            Drawable drawableNewDrawable = constantState != null ? constantState.newDrawable(resources) : null;
            this.A01.A05("cache_hit", String.valueOf(AnonymousClass001.A1S(drawableNewDrawable)));
            AbstractC36438HSt.A1K(c41797Jnk, drawableNewDrawable, "fds_icon_cache_lookup", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "fds_icon_cache_lookup");
            throw th;
        }
    }
}
