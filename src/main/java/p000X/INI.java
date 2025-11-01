package p000X;

import android.view.View;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public final class INI extends C1H4 {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public View.OnClickListener A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0T;
        C24750yX.A0G(c479229a, 0);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_AROUND;
        C41681s6 c41681s6 = c479229a.A06;
        C1GB c1gbA0T2 = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A06) {
            I0O i0oA04 = AbstractC42040JuP.A04(c2h4A0V.A00);
            i0oA04.A0q(2132019469);
            ((I1C) i0oA04).A03 = EnumC39945IxS.A06;
            i0oA04.A0r(SY2.A4e);
            i0oA04.A0A = !this.A03;
            AbstractC42040JuP.A0H(i0oA04, new C43993Koo(0, this, c2h4A0V));
            i0oA04.A0l("bug-reporter-screencast-button");
            c1gbA0T = i0oA04.A0T(CallerContext.A08);
        } else {
            c1gbA0T = null;
        }
        c2h4A0V.A00(c1gbA0T);
        boolean z = this.A03;
        int i = this.A04 ? 2132019436 : 2132019439;
        C41681s6 c41681s62 = c2h4A0V.A00;
        I0O i0oA042 = AbstractC42040JuP.A04(c41681s62);
        i0oA042.A0t(AbstractC480029j.A08(c2h4A0V, i));
        EnumC39945IxS enumC39945IxS = EnumC39945IxS.A06;
        ((I1C) i0oA042).A03 = enumC39945IxS;
        i0oA042.A0r(SY2.AF6);
        boolean z2 = !z;
        i0oA042.A0A = z2;
        AbstractC42040JuP.A0H(i0oA042, new C43772Kku(49, this, c2h4A0V));
        CallerContext callerContext = CallerContext.A08;
        AbstractC42040JuP.A0C(callerContext, i0oA042, c2h4A0V);
        if (this.A05) {
            I0O i0oA043 = AbstractC42040JuP.A04(c41681s62);
            i0oA043.A0q(2132019468);
            ((I1C) i0oA043).A03 = enumC39945IxS;
            i0oA043.A0r(SY2.A2p);
            i0oA043.A0A = z2;
            AbstractC42040JuP.A0H(i0oA043, new C43993Koo(1, this, c2h4A0V));
            c1gbA0T2 = i0oA043.A0T(callerContext);
        }
        c2h4A0V.A00(c1gbA0T2);
        return C2H5.A0p(c41681s6, c2h4A0V, enumC49622Gn);
    }
}
