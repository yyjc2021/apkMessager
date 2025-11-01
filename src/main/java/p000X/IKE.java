package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IKE extends C1H4 {
    public Function0 A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A0C;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(num, true));
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(null, num2, 100.0f, zA1b ? 1 : 0);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0X = AbstractC22362AkN.A0X(AbstractC22362AkN.A0I(c29xA002, 16.0d, zA1b ? 1 : 0), AbstractC22353AkE.A0l(zA1b ? 1 : 0, jA0G), zA1b ? 1 : 0, jA0G);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s62, zA1b ? 1 : 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c1287564uA0K.A07(anonymousClass277, 1.0f);
        AbstractC42038JuL.A0D(c1287564uA0K, c2h4A0V, anonymousClass277, EnumC40033Iyx.A2d, null);
        C29X c29xA01 = C61692qy.A01(c29xA0X, C0RG.A01, c1287564uA0K.A01(), 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u = C28u.CENTER;
        C29X c29xA003 = C61672qw.A00(C61672qw.A00(null, num2, 100.0f, zA1b ? 1 : 0), num, 0.0f, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        Function0 function0 = this.A00;
        C29X c29xA004 = C61672qw.A00(AbstractC22362AkN.A0P(null, 8.0d, zA1b ? 1 : 0), num, 0.0f, 1);
        C24750yX.A0G(function0, 2);
        ILE ile = new ILE();
        ile.A01 = function0;
        ile.A00 = c29xA004;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V3.A00(ile);
        AbstractC165627oS.A1I(C2H5.A0l(c41681s63, c2h4A0V3, c29xA003, c28u, enumC49622Gn), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
    }
}
