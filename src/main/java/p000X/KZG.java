package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class KZG implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$Companion$maybeAddRing$lambda$6$$inlined$tracePoint$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Drawable A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ AbstractC88894Cm A03;
    public final /* synthetic */ C41681s6 A04;
    public final /* synthetic */ C03G A05;

    public KZG(Drawable drawable, C41797Jnk c41797Jnk, AbstractC88894Cm abstractC88894Cm, C41681s6 c41681s6, C03G c03g, int i) {
        this.A02 = c41797Jnk;
        this.A05 = c03g;
        this.A04 = c41681s6;
        this.A03 = abstractC88894Cm;
        this.A01 = drawable;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_ring_column_creation");
            C03G c03g = this.A05;
            C26u c26uA00 = C26D.A00(this.A04);
            c26uA00.A2V();
            c26uA00.A2U();
            c26uA00.A2O(this.A03);
            c26uA00.A1Q(this.A01);
            float f = this.A00;
            c26uA00.A0p(f);
            c26uA00.A0a(f);
            AbstractC36438HSt.A1K(c41797Jnk, c26uA00, "profile_photo_ring_column_creation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "profile_photo_ring_column_creation");
            throw th;
        }
    }
}
