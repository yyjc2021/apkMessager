package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IQ5 extends C1H4 {
    public C29X A00;
    public KKQ A01;
    public InterfaceC44387Kvq A02;
    public InterfaceC44387Kvq A03;
    public CharSequence A04;
    public CharSequence A05;
    public String A06;
    public Function0 A07;

    public static final C26T A05(InterfaceC881248q interfaceC881248q, C29X c29x, InterfaceC44387Kvq interfaceC44387Kvq, Integer num) {
        EnumC49622Gn enumC49622Gn;
        if (interfaceC44387Kvq == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            enumC49622Gn = EnumC49622Gn.FLEX_START;
        } else if (iIntValue == 1) {
            enumC49622Gn = EnumC49622Gn.CENTER;
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            enumC49622Gn = EnumC49622Gn.FLEX_END;
        }
        C29X c29xA00 = C61672qw.A00(c29x, C0RG.A0C, 0.0f, 1);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        c2h4A0V.A00(interfaceC44387Kvq.BOe());
        return C2H5.A0M(c41681s6AgU, c2h4A0V, c29xA00, enumC49622Gn);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IQW iqw;
        C1GB c1gbA0J;
        C24750yX.A0G(c479229a, 0);
        C40356JAz c40356JAz = (C40356JAz) AbstractC41986JtH.A04(c479229a, this.A01);
        CharSequence charSequence = this.A04;
        IQW iqw2 = null;
        if (charSequence != null) {
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(this.A05 != null ? c40356JAz.A06 : 0.0d);
            Integer num = c40356JAz.A0J;
            Integer num2 = c40356JAz.A0I;
            AbstractC40098J0m abstractC40098J0mA00 = (num == null || num2 == null) ? C39408IoY.A00 : C39409IoZ.A00(num, num2);
            InterfaceC44798L6c interfaceC44798L6c = c40356JAz.A0D;
            C29Y c29y = C29X.A02;
            iqw2 = new IQW(null, C61682qx.A00(null, C0RG.A0D, 0, jDoubleToRawLongBits), EnumC65342xb.TEXT_START, null, EnumC36706Hbu.TOP, interfaceC44798L6c, abstractC40098J0mA00, charSequence, null, null, 0, 0, false);
        }
        CharSequence charSequence2 = this.A05;
        if (charSequence2 != null) {
            Integer num3 = c40356JAz.A0L;
            Integer num4 = c40356JAz.A0K;
            iqw = new IQW(null, null, EnumC65342xb.TEXT_START, null, EnumC36706Hbu.TOP, c40356JAz.A0E, (num3 == null || num4 == null) ? C39408IoY.A00 : C39409IoZ.A00(num3, num4), charSequence2, null, null, 0, 0, false);
        } else {
            iqw = null;
        }
        InterfaceC44387Kvq interfaceC44387Kvq = this.A03;
        Integer num5 = c40356JAz.A0M;
        C29Y c29y2 = C29X.A02;
        C26T c26tA05 = A05(c479229a, C61682qx.A00(null, C0RG.A0B, 0, AbstractC22352AkD.A05(c40356JAz.A08)), interfaceC44387Kvq, num5);
        C26T c26tA052 = A05(c479229a, AbstractC22362AkN.A0H(null, c40356JAz.A03, 0), this.A02, c40356JAz.A0H);
        Function0 function0 = this.A07;
        boolean zA1S = AnonymousClass001.A1S(function0);
        if (c26tA05 == null && c26tA052 == null) {
            c1gbA0J = AbstractC41128Jcd.A00(iqw2, iqw, c479229a, AbstractC41128Jcd.A01(this.A00, c40356JAz, this.A06, zA1S), c40356JAz);
        } else {
            C29X c29xA01 = AbstractC41128Jcd.A01(this.A00, c40356JAz, this.A06, zA1S);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0O = AbstractC22360AkL.A0O(c26tA05, c41681s6);
            c2h4A0O.A00(AbstractC41128Jcd.A00(iqw2, iqw, c479229a, C61672qw.A00(null, C0RG.A01, 1.0f, 1), c40356JAz));
            c1gbA0J = AbstractC165617oR.A0J(c26tA052, c41681s6, c2h4A0O, c29xA01);
        }
        if (function0 != null) {
            return AbstractC36435HSq.A16(c1gbA0J, C29X.A02, c40356JAz.A0B, function0, null);
        }
        return c1gbA0J;
    }
}
