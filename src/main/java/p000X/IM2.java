package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IM2 extends C1H4 {
    public C41780JnQ A00;
    public String A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        String str = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1Q;
        C41780JnQ c41780JnQ = this.A00;
        if (c41780JnQ != null) {
            str = c41780JnQ.A04;
        }
        int iA03 = AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx, str);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, AbstractC42038JuL.A05(c2h4A0V, EnumC40029Iyt.A0Z));
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(c29xA00, num, 0);
        long jA06 = AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A0w);
        Integer num2 = C0RG.A0A;
        C29X c29xA002 = C61682qx.A00(c29xA0P, num2, 0, jA06);
        C51762Ra c51762RaA05 = C2RZ.A05(c2h4A0V.A00);
        c51762RaA05.A2P(iA03);
        AbstractC49322Fi.A00(c51762RaA05, c29xA002);
        c2h4A0V.A00(c51762RaA05.A2N());
        String str2 = this.A01;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A1N;
        EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A1P;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0O;
        Function0 function0 = this.A02;
        C29X c29xA003 = new C29X(null, null).A00(AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A0G, 0, AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A11)), AbstractC165607oQ.A0s(num2, 0, AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A0v)), 0, AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A0u)));
        Integer numA0n = AbstractC36436HSr.A0n();
        return AbstractC165617oR.A0H(new C38563IQe(c29xA003, null, enumC40033Iyx2, enumC40033Iyx3, null, null, enumC40028Iys, str2, num, num, num, numA0n, numA0n, function0, true), c41681s6A0N, c2h4A0V);
    }
}
