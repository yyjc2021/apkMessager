package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.BnT */
/* loaded from: classes6.dex */
public final class C24914BnT extends C1H4 {
    public final E87 A00;
    public final MigColorScheme A01;
    public final List A02;

    public C24914BnT(E87 e87, MigColorScheme migColorScheme, List list) {
        C18P.A1J(migColorScheme, e87);
        this.A01 = migColorScheme;
        this.A02 = list;
        this.A00 = e87;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, zA1b ? 1 : 0, Double.doubleToRawLongBits(42.0d));
        long jA05 = AbstractC165617oR.A05();
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A1O, zA1b ? 1 : 0, jA05);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(jA05), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)));
        int i = 0;
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        List list = this.A02;
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C34323GIe c34323GIe = (C34323GIe) obj;
            int iHashCode = c34323GIe.hashCode();
            MigColorScheme migColorScheme = this.A01;
            String str = c34323GIe.A01;
            Integer num = c34323GIe.A00;
            Integer num2 = C0RG.A0N;
            EnumC34131dQ enumC34131dQ = (num == num2 || num == C0RG.A0Y || num == C0RG.A0j || num == C0RG.A0u) ? !c34323GIe.A02 ? null : EnumC34131dQ.A2J : EnumC34131dQ.A1r;
            boolean z2 = c34323GIe.A02;
            c120905mt.A02(new C25081BqA(null, enumC34131dQ, null, migColorScheme, AbstractC22354AkF.A0t(z2 ? 1 : 0), C0RG.A00, str, new C22500Ame(i, 9, c34323GIe, this), Integer.MAX_VALUE), Integer.valueOf(iHashCode));
            if (num == num2 && z2) {
                int iHashCode2 = c34323GIe.hashCode() + 1;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C51762Ra c51762RaA05 = C2RZ.A05(c2h4A0V.A00);
                c51762RaA05.A2P(migColorScheme.Aw9());
                c51762RaA05.A0p(1.0f);
                c51762RaA05.A0L();
                c51762RaA05.A1o(C28u.STRETCH);
                c120905mt.A02(AbstractC22355AkG.A0K(c51762RaA05.A2N(), c41681s6, c2h4A0V), Integer.valueOf(iHashCode2));
            }
            AbstractC22352AkD.A1X(arrayListA1S);
            i = i2;
        }
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA002, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b);
    }
}
