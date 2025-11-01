package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IQd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38562IQd extends C1H4 {
    public C29X A00;
    public Function0 A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public static final IR5 A05(InterfaceC881248q interfaceC881248q, C29X c29x, EnumC40032Iyw enumC40032Iyw, String str, Function1 function1, long j, boolean z) {
        C29X c29x2 = c29x;
        long jA05 = AbstractC42038JuL.A05(interfaceC881248q, EnumC40029Iyt.A0w);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA05);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3h;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3g;
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(num, 0, j);
        if (c29x2 == c29y) {
            c29x2 = null;
        }
        return new IR5(c29xA002, C61682qx.A00(AbstractC165607oQ.A0d(c29x2, c61682qxA0s), num2, 0, j), enumC40032Iyw, enumC40033Iyx, enumC40033Iyx2, num2, null, null, str, C43661Kj5.A00, function1, AbstractC165627oS.A0F(), z);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        AbstractC41084Jbt.A01(c479229a, "android.permission.WRITE_EXTERNAL_STORAGE", null);
        C29X c29x = this.A00;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        long jA0G = AbstractC165627oS.A0G();
        long jA05 = AbstractC165617oR.A05();
        C29X c29xA0Z = AbstractC22362AkN.A0Z(null, AbstractC22353AkE.A0n(0, jA05), 0, jA0G);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A2B;
        boolean z = this.A09;
        Integer num = C0RG.A0B;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
        C43986Kod c43986KodA00 = C43986Kod.A00(this, 21);
        long jA07 = AbstractC22358AkJ.A07();
        c2h4A0V3.A00(A05(c2h4A0V3, c29xA00, enumC40032Iyw, null, c43986KodA00, jA07, z));
        if (this.A0D) {
            c2h4A0V3.A00(A05(c2h4A0V3, C61682qx.A00(null, num, 0, jA05), EnumC40032Iyw.A1l, null, C43986Kod.A00(this, 22), jA07, this.A08));
        }
        if (this.A0E) {
            c2h4A0V3.A00(A05(c2h4A0V3, C61682qx.A00(null, num, 0, jA05), EnumC40032Iyw.A1n, null, C43986Kod.A00(this, 23), jA07, true));
        }
        c2h4A0V2.A00(C2H5.A0p(c41681s63, c2h4A0V3, enumC49622Gn));
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_END;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        if (this.A0B) {
            c2h4A0V4.A00(A05(c2h4A0V4, C61682qx.A00(null, num, 0, jA05), this.A0A ? EnumC40032Iyw.A02 : EnumC40032Iyw.A03, null, C43986Kod.A00(this, 24), jA07, true));
        }
        c2h4A0V4.A00(A05(c2h4A0V4, c29y, EnumC40032Iyw.A27, "meta_ai_report_button", C43987Koe.A00(c2h4A0V4, this, 28), jA07, this.A0C));
        c2h4A0V2.A00(C2H5.A0p(c41681s63, c2h4A0V4, enumC49622Gn2));
        c2h4A0V.A00(C2H5.A0b(c41681s62, c2h4A0V2, c29xA0Z));
        return C2H5.A0G(c41681s6, c2h4A0V, c29x);
    }
}
