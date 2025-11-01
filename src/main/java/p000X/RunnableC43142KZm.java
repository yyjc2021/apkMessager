package p000X;

import android.graphics.Typeface;

/* renamed from: X.KZm */
/* loaded from: classes8.dex */
public final class RunnableC43142KZm implements Runnable {
    public static final String __redex_internal_original_name = "FDSTextCache$applyCapHeightBaselineSpacingToComponent$$inlined$traceRender$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ Typeface A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ AbstractC88894Cm A05;
    public final /* synthetic */ C03G A06;

    public RunnableC43142KZm(Typeface typeface, C41797Jnk c41797Jnk, AbstractC88894Cm abstractC88894Cm, C03G c03g, int i, int i2, int i3) {
        this.A04 = c41797Jnk;
        this.A06 = c03g;
        this.A01 = i;
        this.A03 = typeface;
        this.A02 = i2;
        this.A00 = i3;
        this.A05 = abstractC88894Cm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A04;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "fds_text_apply_cap_height_baseline_spacing");
            c41797Jnk.A00();
            C03G c03g = this.A06;
            int[] iArrA01 = AbstractC41836JqG.A01(this.A03, c41797Jnk, this.A01);
            int i2 = iArrA01[2];
            int i3 = this.A02 - iArrA01[1];
            int i4 = this.A00 - i2;
            AbstractC88894Cm abstractC88894Cm = this.A05;
            abstractC88894Cm.A1y(AnonymousClass277.TOP, i3);
            abstractC88894Cm.A1y(AnonymousClass277.BOTTOM, i4);
            c03g.element = abstractC88894Cm;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A04);
            throw th;
        }
    }
}
