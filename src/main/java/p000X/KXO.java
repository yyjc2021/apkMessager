package p000X;

import android.content.Context;

/* loaded from: classes8.dex */
public final class KXO implements Runnable {
    public static final String __redex_internal_original_name = "FBIconImpl$getCachedDrawable$lambda$9$$inlined$tracePoint$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C03G A03;

    public KXO(Context context, C41797Jnk c41797Jnk, C03G c03g, int i) {
        this.A02 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = context;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "fbicon_context_compat_get_drawable");
            AbstractC36438HSt.A1K(c41797Jnk, this.A01.getDrawable(this.A00), "fbicon_context_compat_get_drawable", this.A03);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "fbicon_context_compat_get_drawable");
            throw th;
        }
    }
}
