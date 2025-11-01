package p000X;

import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IQQ extends C1H4 {
    public final CallerContext A00;
    public final I1L A01;
    public final InterfaceC44235KtH A02;
    public final InterfaceC44236KtI A03;
    public final JW1 A04;
    public final JWT A05;
    public final Integer A06;
    public final Integer A07;
    public final Integer A08;
    public final Function1 A09;
    public final boolean A0A;

    public IQQ(CallerContext callerContext, I1L i1l, InterfaceC44235KtH interfaceC44235KtH, InterfaceC44236KtI interfaceC44236KtI, JW1 jw1, JWT jwt, Integer num, Integer num2, Integer num3, Function1 function1, boolean z) {
        AbstractC22361AkM.A0y(3, num, num2, num3);
        C24750yX.A0G(callerContext, 11);
        this.A05 = jwt;
        this.A04 = jw1;
        this.A07 = num;
        this.A06 = num2;
        this.A08 = num3;
        this.A0A = z;
        this.A09 = function1;
        this.A03 = interfaceC44236KtI;
        this.A02 = interfaceC44235KtH;
        this.A00 = callerContext;
        this.A01 = i1l;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC39864Iw9 enumC39864Iw9;
        EnumC39939IxM enumC39939IxM;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C37928I0y c37928I0y = new C37928I0y(c41681s6A0N);
        JWT jwt = this.A05;
        if (jwt != null) {
            c37928I0y.A05 = new C37938I1i(jwt.A00());
        }
        JW1 jw1 = this.A04;
        if (jw1 != null) {
            c37928I0y.A04 = new C37937I1h(jw1.A00());
        }
        int iIntValue = this.A07.intValue();
        if (iIntValue == 0) {
            enumC39864Iw9 = EnumC39864Iw9.A02;
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            enumC39864Iw9 = EnumC39864Iw9.A03;
        }
        c37928I0y.A01 = enumC39864Iw9;
        int iIntValue2 = this.A06.intValue();
        if (iIntValue2 == 0) {
            enumC39939IxM = EnumC39939IxM.A06;
        } else if (iIntValue2 == 1) {
            enumC39939IxM = EnumC39939IxM.A03;
        } else if (iIntValue2 == 2) {
            enumC39939IxM = EnumC39939IxM.A02;
        } else if (iIntValue2 == 3) {
            enumC39939IxM = EnumC39939IxM.A05;
        } else {
            if (iIntValue2 != 4) {
                throw C18N.A16();
            }
            enumC39939IxM = EnumC39939IxM.A04;
        }
        c37928I0y.A00 = enumC39939IxM;
        c37928I0y.A07 = this.A0A;
        Function1 function1 = this.A09;
        c37928I0y.A06 = function1 == null ? null : AbstractC165607oQ.A0b(function1);
        InterfaceC44236KtI interfaceC44236KtI = this.A03;
        c37928I0y.A03 = interfaceC44236KtI != null ? interfaceC44236KtI.AIA(c41681s6A0N) : null;
        InterfaceC44235KtH interfaceC44235KtH = this.A02;
        c37928I0y.A02 = interfaceC44235KtH != null ? interfaceC44235KtH.AI9(c41681s6A0N) : null;
        I1L i1l = this.A01;
        c37928I0y.A0c(i1l != null ? i1l.A01 : null);
        C1GB c1gbA0T = c37928I0y.A0T(this.A00);
        int iIntValue3 = this.A08.intValue();
        if (iIntValue3 == 0) {
            return c1gbA0T;
        }
        if (iIntValue3 != 1) {
            throw C18N.A16();
        }
        C29Y c29y = C29X.A02;
        return C2H5.A0F(c41681s6A0N, AbstractC22360AkL.A0O(c1gbA0T, c41681s6A0N), AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC41930Jrv.A03(EnumC40031Iyv.A0v, c41681s6A0N)), 0, AbstractC165627oS.A0B()));
    }
}
