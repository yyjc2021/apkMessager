package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BqH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25088BqH extends C1H4 {
    public final Function1 A00;
    public final Function1 A01;
    public final int A02;
    public final int A03;
    public final EnumC40033Iyx A04;
    public final EnumC40033Iyx A05;
    public final EnumC40028Iys A06;
    public final Function1 A07;
    public final Function1 A08;

    public C25088BqH(EnumC40033Iyx enumC40033Iyx, EnumC40033Iyx enumC40033Iyx2, EnumC40028Iys enumC40028Iys, Function1 function1, Function1 function12, Function1 function13, Function1 function14) {
        C24750yX.A0G(function1, 1);
        this.A07 = function1;
        this.A08 = function12;
        this.A00 = function13;
        this.A01 = function14;
        this.A05 = enumC40033Iyx;
        this.A06 = enumC40028Iys;
        this.A04 = enumC40033Iyx2;
        this.A02 = 2132026380;
        this.A03 = 2132026704;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String strA08 = AbstractC480029j.A08(c479229a, this.A02);
        String strA082 = AbstractC480029j.A08(c479229a, this.A03);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC22362AkN.A0P(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0)), 16.0d, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num2 = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61672qw.A00(null, num2, 1.0f, 1), num, new C22481AmL(strA08, this, 47));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A2N;
        Function1 function1 = this.A07;
        EnumC40033Iyx enumC40033Iyx = this.A05;
        EnumC40028Iys enumC40028Iys = this.A06;
        EnumC40033Iyx enumC40033Iyx2 = this.A04;
        C24750yX.A0G(function1, 3);
        AbstractC93764aE.A14(enumC40033Iyx, enumC40028Iys, enumC40033Iyx2);
        C24659BjM c24659BjM = new C24659BjM();
        c24659BjM.A00 = enumC40032Iyw;
        c24659BjM.A04 = strA08;
        c24659BjM.A05 = function1;
        c24659BjM.A02 = enumC40033Iyx;
        c24659BjM.A03 = enumC40028Iys;
        c24659BjM.A01 = enumC40033Iyx2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1H(c24659BjM, c41681s62, c2h4A0V2, c2h4A0V, c29xA0Y);
        Function1 function12 = this.A08;
        if (function12 != null) {
            C29X c29xA0Y2 = AbstractC165627oS.A0Y(AbstractC22362AkN.A0H(C61672qw.A00(null, num2, 1.0f, 1), 8.0d, 0), num, new C22481AmL(strA082, this, 48));
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            EnumC40032Iyw enumC40032Iyw2 = EnumC40032Iyw.A1p;
            C24750yX.A0G(enumC40033Iyx, 5);
            C24659BjM c24659BjM2 = new C24659BjM();
            c24659BjM2.A00 = enumC40032Iyw2;
            c24659BjM2.A04 = strA082;
            c24659BjM2.A05 = function12;
            c24659BjM2.A02 = enumC40033Iyx;
            c24659BjM2.A03 = enumC40028Iys;
            c24659BjM2.A01 = enumC40033Iyx2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1H(c24659BjM2, c41681s62, c2h4A0V3, c2h4A0V, c29xA0Y2);
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA0P);
    }
}
