package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IOc */
/* loaded from: classes8.dex */
public final class C38509IOc extends C1H4 {
    public Function1 A00;
    public Function1 A01;

    public C38509IOc() {
        C43960KoD c43960KoD = C43960KoD.A00;
        C43961KoE c43961KoE = C43961KoE.A00;
        C18P.A1I(c43960KoD, c43961KoE);
        this.A01 = c43960KoD;
        this.A00 = c43961KoE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, AbstractC22357AkI.A06());
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(c29xA00, num, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132031153);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132031154);
        Integer num2 = C0RG.A01;
        long jA0D = AbstractC165627oS.A0D();
        C29X c29x = new C29X(null, null);
        Integer num3 = C0RG.A0A;
        C29X c29xA002 = c29x.A00(C61682qx.A00(null, num3, 0, jA0D));
        C43369KeH c43369KeH = new C43369KeH(strA08, this, 7);
        Integer numA0n = AbstractC36436HSr.A0n();
        c2h4A0V.A00(new C38563IQe(c29xA002, null, null, null, null, null, null, strA08, num2, num, num, numA0n, numA0n, c43369KeH, true));
        Integer num4 = C0RG.A0C;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2D;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A0V;
        long jA0B = AbstractC165627oS.A0B();
        return AbstractC165607oQ.A0Y(new C38563IQe(new C29X(null, null).A00(AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(num3, 0, jA0B), 0, jA0B)), null, enumC40033Iyx, enumC40033Iyx2, null, null, null, strA082, num2, num4, num, numA0n, numA0n, new C43369KeH(strA082, this, 8), true), c41681s6, c2h4A0V, c29xA0P);
    }
}
