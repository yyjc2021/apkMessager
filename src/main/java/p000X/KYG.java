package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class KYG implements Runnable {
    public static final String __redex_internal_original_name = "FDSButton$AbstractBuilder$onBuild$$inlined$tracePoint$3";
    public final /* synthetic */ int A00;
    public final /* synthetic */ I1C A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C03G A04;

    public KYG(I1C i1c, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C03G c03g, int i) {
        this.A03 = c41797Jnk;
        this.A04 = c03g;
        this.A02 = c41797Jnk2;
        this.A01 = i1c;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "render_left_add_on");
            C03G c03g = this.A04;
            C41797Jnk c41797Jnk2 = this.A02;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            I1C i1c = this.A01;
            Drawable drawable = (Drawable) AbstractC36435HSq.A1H(new KW3(i1c, c41797Jnk2, c03gA0x), "render_left_icon_drawable", c03gA0x);
            C03G c03gA0x2 = AbstractC22352AkD.A0x();
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC36436HSr.A0i(new KYJ(drawable, i1c, c41797Jnk2, c03gA0x2, this.A00), "render_left_image_builder", c03gA0x2), "render_left_add_on", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "render_left_add_on");
            throw th;
        }
    }
}
