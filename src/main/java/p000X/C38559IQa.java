package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQa */
/* loaded from: classes8.dex */
public final class C38559IQa extends C1H4 {
    public final int A00;
    public final NG9 A01;
    public final IFH A02;
    public final IFH A03;
    public final C1GB A04;
    public final C29W A05;
    public final Integer A06;
    public final Function1 A07;
    public final int A08;
    public final Integer A09;
    public final Integer A0A;
    public final Function0 A0B;
    public final Function0 A0C;
    public final boolean A0D;
    public final boolean A0E;

    public C38559IQa(NG9 ng9, IFH ifh, IFH ifh2, C1GB c1gb, C29W c29w, Integer num, Integer num2, Integer num3, Function0 function0, Function0 function02, Function1 function1, int i, int i2, boolean z, boolean z2) {
        C24750yX.A0G(ng9, 1);
        this.A01 = ng9;
        this.A00 = i;
        this.A06 = num;
        this.A05 = c29w;
        this.A02 = ifh;
        this.A03 = ifh2;
        this.A08 = i2;
        this.A0B = function0;
        this.A09 = num2;
        this.A0C = function02;
        this.A0A = num3;
        this.A0E = z;
        this.A0D = z2;
        this.A04 = c1gb;
        this.A07 = function1;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        String strA0O = c41681s6A0N.A0O();
        C27092Coj c27092Coj = new C27092Coj();
        c27092Coj.A00 = strA0O;
        c27092Coj.A01 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CTA ctaA00 = C27092Coj.A00(c27092Coj, 0);
        CTA ctaA002 = C27092Coj.A00(c27092Coj, 1);
        CTA ctaA003 = C27092Coj.A00(c27092Coj, 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C44012KpA c44012KpA = C44012KpA.A00;
        long jA04 = AbstractC165617oR.A04();
        C29Y c29y = C29X.A02;
        long jA08 = AbstractC22358AkJ.A08();
        C29X c29xA0T = AbstractC22360AkL.A0T(null, 0, jA08);
        Integer num = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(c29xA0T, num, ctaA00, 0);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C1GB c1gb = this.A04;
        c2h4A0V2.A00(c1gb);
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, AbstractC22352AkD.A05(c1gb == null ? 24 : 0)), 0, jA08);
        long jA05 = AbstractC22357AkI.A05();
        Integer num2 = C0RG.A04;
        C29X c29xA00 = C61682qx.A00(c29xA0K, num2, 1, jA05);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        NG9 ng9 = this.A01;
        int i = this.A00;
        IFH ifh = this.A02;
        C29W c29w = this.A05;
        IFH ifh2 = this.A03;
        int iA0A = AbstractC165627oS.A0A(ng9, c29w, 1);
        C38458IMd c38458IMd = new C38458IMd();
        c38458IMd.A01 = ng9;
        c38458IMd.A00 = i;
        c38458IMd.A04 = c29w;
        c38458IMd.A02 = ifh;
        c38458IMd.A03 = ifh2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V3.A00(c38458IMd);
        Integer num3 = this.A06;
        if (num3 != null) {
            int iIntValue = num3.intValue();
            C24750yX.A0G(ng9, 1);
            IKR ikr = new IKR();
            ikr.A01 = ng9;
            ikr.A00 = iIntValue;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V3.A00(ikr);
        }
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V3, c2h4A0V2, c29xA00);
        C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(num2, 1, AbstractC165617oR.A05()), num, ctaA002, 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        this.A07.invoke(c2h4A0V4);
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V4, c2h4A0V2, c29xA0N);
        c2h4A0V.A00(new C22828AsM(C2H5.A0F(c41681s6, c2h4A0V2, c29xA01), null, null, null, c44012KpA, null, jA04, jA04, false, false, false, false, true, false));
        C29X c29xA012 = C61692qy.A01(AbstractC22363AkO.A0P(null, C0RG.A01, 0.0f), num, ctaA003, 0);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s6);
        int i2 = this.A08;
        Function0 function0 = this.A0B;
        Integer num4 = this.A09;
        Function0 function02 = this.A0C;
        Integer num5 = this.A0A;
        boolean z = this.A0D;
        C24750yX.A0G(function0, iA0A);
        INF inf = new INF();
        inf.A01 = ng9;
        inf.A00 = i2;
        inf.A04 = function0;
        inf.A02 = num4;
        inf.A05 = function02;
        inf.A03 = num5;
        inf.A06 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V5.A00(inf);
        if (this.A0E) {
            C38399IJw c38399IJw = new C38399IJw();
            c38399IJw.A00 = ng9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V5.A00(c38399IJw);
        }
        AbstractC22354AkF.A1J(c41681s6, c2h4A0V5, c2h4A0V, c29xA012);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
