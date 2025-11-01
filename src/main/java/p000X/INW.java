package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class INW extends C1H4 {
    public Integer A00;
    public Function0 A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A06) {
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A2W;
            int iA03 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A1T, null);
            String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026839);
            C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
            Integer num2 = C0RG.A0C;
            c2h4A0V.A00(new IQN(AbstractC22362AkN.A0Q(AbstractC36441HSw.A06(C61672qw.A00(c29xA00, num2, 0.0f, 1), num, num2, 0), 8.0d, 0), enumC40032Iyw, null, null, Integer.valueOf(iA03), strA08, AbstractC36435HSq.A1N(this, 16), 12, true));
        }
        Integer num3 = this.A00;
        if (num3 != num) {
            Integer num4 = C0RG.A01;
            EnumC40032Iyw enumC40032Iyw2 = num3 == num4 ? EnumC40032Iyw.A03 : EnumC40032Iyw.A02;
            int iA032 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A1T, null);
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132026365);
            C29X c29xA002 = C61672qw.A00(null, num4, 0.0f, 1);
            Integer num5 = C0RG.A0C;
            c2h4A0V.A00(new IQN(AbstractC22362AkN.A0Q(AbstractC36441HSw.A06(C61672qw.A00(c29xA002, num5, 0.0f, 1), num, num5, 0), 8.0d, 0), enumC40032Iyw2, null, null, Integer.valueOf(iA032), strA082, AbstractC36435HSq.A1N(this, 13), 12, true));
        }
        if (this.A05) {
            EnumC40032Iyw enumC40032Iyw3 = EnumC40032Iyw.A0N;
            int iA033 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A1T, null);
            String strA083 = AbstractC480029j.A08(c2h4A0V, 2132026801);
            C29X c29xA003 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
            Integer num6 = C0RG.A0C;
            c2h4A0V.A00(new IQN(AbstractC22362AkN.A0Q(AbstractC36441HSw.A06(C61672qw.A00(c29xA003, num6, 0.0f, 1), num, num6, 0), 8.0d, 0), enumC40032Iyw3, null, null, Integer.valueOf(iA033), strA083, AbstractC36435HSq.A1N(this, 15), 12, true));
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA0d);
    }
}
