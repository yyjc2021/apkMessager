package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KZB implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$content$$inlined$tracePoint$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ I1A A04;
    public final /* synthetic */ C03G A05;

    public KZB(C40334JAd c40334JAd, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I1A i1a, C03G c03g, float f) {
        this.A03 = c41797Jnk;
        this.A05 = c03g;
        this.A04 = i1a;
        this.A00 = f;
        this.A02 = c41797Jnk2;
        this.A01 = c40334JAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "render_content_text_layout");
            C03G c03g = this.A05;
            I1A i1a = this.A04;
            i1a.A89(C28u.CENTER);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            float f = this.A00;
            i1a.A0e(anonymousClass277, f);
            i1a.A0e(AnonymousClass277.BOTTOM, f);
            i1a.A0V(1.0f);
            i1a.AUx(1.0f);
            i1a.A0J.A2V();
            C41797Jnk c41797Jnk2 = this.A02;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            C40334JAd c40334JAd = this.A01;
            AbstractC88894Cm abstractC88894CmA0i = AbstractC36436HSr.A0i(new KW4(c40334JAd, c41797Jnk2, c03gA0x), "render_content_bottom_addon", c03gA0x);
            List listA0t = i1a.A0C;
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
                i1a.A0C = listA0t;
            }
            listA0t.add(abstractC88894CmA0i);
            C03G c03gA0x2 = AbstractC22352AkD.A0x();
            AbstractC88894Cm abstractC88894CmA0i2 = AbstractC36436HSr.A0i(new KW5(c40334JAd, c41797Jnk2, c03gA0x2), "render_content_additional_bottom_addon", c03gA0x2);
            List listA0t2 = i1a.A0C;
            if (listA0t2 == null) {
                listA0t2 = AnonymousClass001.A0t();
                i1a.A0C = listA0t2;
            }
            listA0t2.add(abstractC88894CmA0i2);
            AbstractC36438HSt.A1K(c41797Jnk, i1a.ACd(c40334JAd), "render_content_text_layout", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "render_content_text_layout");
            throw th;
        }
    }
}
