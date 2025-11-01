package p000X;

import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public final class KYH implements Runnable {
    public static final String __redex_internal_original_name = "FDSButton$AbstractBuilder$onBuild$$inlined$tracePoint$6";
    public final /* synthetic */ int A00;
    public final /* synthetic */ CallerContext A01;
    public final /* synthetic */ I1C A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C03G A04;

    public KYH(CallerContext callerContext, I1C i1c, C41797Jnk c41797Jnk, C03G c03g, int i) {
        this.A03 = c41797Jnk;
        this.A04 = c03g;
        this.A02 = i1c;
        this.A01 = callerContext;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1GB c1gbA0T;
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "render_button_text");
            C03G c03g = this.A04;
            I1C i1c = this.A02;
            CallerContext callerContext = this.A01;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i1c).A04;
            String str = i1c.A08;
            EnumC39935IxI enumC39935IxI = i1c.A02;
            int i = this.A00;
            if (str == null || str.length() == 0) {
                c1gbA0T = null;
            } else {
                I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
                i14A08.A06 = str;
                EnumC40022Iym enumC40022Iym = enumC39935IxI.textStyle;
                if (enumC40022Iym == null) {
                    ((AbstractC42040JuP) i14A08).A00 = true;
                }
                C41921Jrm c41921JrmA09 = AbstractC42040JuP.A09(i14A08, enumC40022Iym);
                c41921JrmA09.A01 = 1;
                c41921JrmA09.A04(i);
                c41921JrmA09.A0F = i1c.A09;
                AbstractC42040JuP.A0O(i14A08, c41921JrmA09);
                AbstractC37931I1b.A02(i14A08).A2C(null);
                c1gbA0T = i14A08.A0T(callerContext);
            }
            AbstractC36438HSt.A1K(c41797Jnk, c1gbA0T, "render_button_text", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "render_button_text");
            throw th;
        }
    }
}
