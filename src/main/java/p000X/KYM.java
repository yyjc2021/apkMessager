package p000X;

import android.graphics.drawable.GradientDrawable;

/* loaded from: classes8.dex */
public final class KYM implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$listCellLayout$$inlined$tracePoint$5";
    public final /* synthetic */ I1F A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C03G A03;
    public final /* synthetic */ C03G A04;

    public KYM(I1F i1f, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C03G c03g, C03G c03g2) {
        this.A02 = c41797Jnk;
        this.A03 = c03g;
        this.A00 = i1f;
        this.A01 = c40334JAd;
        this.A04 = c03g2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iA01;
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "render_inset_drawable");
            C03G c03g = this.A03;
            GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
            I1F i1f = this.A00;
            C41673JlX c41673JlX = i1f.A06;
            if (c41673JlX == null) {
                C40334JAd c40334JAd = this.A01;
                iA01 = c40334JAd.A01(c40334JAd.A01);
            } else {
                iA01 = this.A01.A01(c41673JlX);
            }
            gradientDrawableA0c.setColor(iA01);
            C41966Jsb c41966Jsb = C41922Jrn.A05;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i1f).A04;
            AbstractC36440HSv.A0t(gradientDrawableA0c, c41966Jsb.A03(c41681s6), EnumC40026Iyq.A0E, c41681s6);
            C03G c03g2 = this.A04;
            AnonymousClass273 anonymousClass273 = (AnonymousClass273) c03g2.element;
            anonymousClass273.A1Q(gradientDrawableA0c);
            c03g2.element = anonymousClass273;
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "render_inset_drawable", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "render_inset_drawable");
            throw th;
        }
    }
}
