package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IML extends C1H4 {
    public C36894Hf4 A00;
    public C36894Hf4 A01;
    public Function1 A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Object objA0M = c41681s6A0N.A0M(C41870Jqq.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0O();
        }
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A08;
        C29X c29xA01 = C61692qy.A01(null, num, "username_input", 2);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132035092);
        C36894Hf4 c36894Hf4 = this.A01;
        boolean z = this.A03;
        HUP hupA00 = HUP.A00(objA0M, this, 36);
        Integer num2 = C0RG.A0C;
        Integer num3 = C0RG.A01;
        KKP kkp = new KKP();
        kkp.A00 = num3;
        kkp.A02 = null;
        kkp.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(c36894Hf4, 2);
        C24750yX.A0G(num2, 4);
        IN5 in5 = new IN5();
        in5.A02 = strA08;
        in5.A00 = c36894Hf4;
        in5.A03 = num2;
        in5.A05 = z;
        in5.A01 = kkp;
        in5.A04 = hupA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22358AkJ.A1B(in5, c41681s6, c2h4A0V2, c2h4A0V, c29xA01);
        C29X c29xA012 = C61692qy.A01(AbstractC22362AkN.A0K(null, 12.0d, 0), num, "password_input", 2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        String strA082 = AbstractC480029j.A08(c2h4A0V3, 2132030088);
        C36894Hf4 c36894Hf42 = this.A00;
        KKO kko = new KKO();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        HUP hupA002 = HUP.A00(objA0M, this, 37);
        C24750yX.A0G(c36894Hf42, 2);
        C24750yX.A0G(num3, 4);
        IN5 in52 = new IN5();
        in52.A02 = strA082;
        in52.A00 = c36894Hf42;
        in52.A03 = num3;
        in52.A05 = z;
        in52.A01 = kko;
        in52.A04 = hupA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22358AkJ.A1B(in52, c41681s6, c2h4A0V3, c2h4A0V, c29xA012);
        return C2H5.A0M(c41681s6A0N, c2h4A0V, null, enumC49622Gn);
    }
}
