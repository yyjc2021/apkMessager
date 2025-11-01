package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bhy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24573Bhy extends C1H4 {
    public FbUserSession A00;
    public C22571Anq A01;
    public AbstractC27651CzM A02;
    public MigColorScheme A03;
    public Function0 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29160Do7.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29157Do4.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29158Do5.A00);
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29159Do6.A00, new Object[0]);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29161Do8.A00);
        MigColorScheme migColorScheme = this.A03;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C120995n2 c120995n2 = null;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), num, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = AbstractC93944aY.A00;
        DBA dbaA01 = DBA.A01(c2h4A0V, 2132018412);
        dbaA01.A02 = migColorScheme;
        DBA.A08(dbaA01, c2jgA002, this, 3);
        dbaA01.A05 = AbstractC165627oS.A1Y(c2jgA00);
        C93954aZ c93954aZA09 = dbaA01.A09();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, false);
        c93934aXA0f.A2c(false);
        c93934aXA0f.A2b(false);
        AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V, 2132018417);
        c93934aXA0f.A2V(new C28262DSi(this.A04, 2));
        AbstractC22359AkK.A1M(c2h4A0V, c93934aXA0f, c93954aZA09);
        FbUserSession fbUserSession = this.A00;
        String strA08 = AbstractC22352AkD.A0j(c2jgA003).length() == 0 ? AbstractC480029j.A08(c2h4A0V, 2132018416) : AbstractC22352AkD.A0q(c2jgA003);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
        c2heA0n.A0q(100.0f);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1C(c2heA0n, enumC45451zD);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c2heA0n, enumC45451zD, anonymousClass277);
        c2heA0n.A2q(strA08);
        c2heA0n.A2a();
        c2heA0n.A2D(true);
        c2heA0n.A2U();
        c2heA0n.A2Q();
        c2heA0n.A2R();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s62);
        AbstractC165617oR.A1J(c24073BZuA06, enumC45451zD, anonymousClass277);
        AbstractC93744aC.A1E(c24073BZuA06, EnumC45451zD.A07);
        AbstractC165617oR.A1G(c24073BZuA06, EnumC45451zD.A04);
        C24073BZu.A08(c24073BZuA06);
        C24073BZu.A0B(c24073BZuA06, new C22419AlJ(7, this, c2jgA003, c2jgA002, c2jgA00, c2h4A0V));
        c24073BZuA06.A2Z(AbstractC480029j.A08(c2h4A0V, 2132018415));
        c24073BZuA06.A1c(AbstractC165607oQ.A0b(new C29972E3n(42, c2h4A0V, c57162hE, this)));
        c24073BZuA06.A2B(AbstractC480029j.A08(c2h4A0V, 2132018415));
        c24073BZuA06.A2X(migColorScheme);
        c24073BZuA06.A1m(c57162hE);
        C24073BZu.A09(c24073BZuA06, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        c24073BZuA06.A2Q(15);
        c24073BZuA06.A2R(6);
        C24073BZu.A07(c2h4A0V, c24073BZuA06);
        if (this.A05) {
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132018498);
            C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
            AbstractC22358AkJ.A1P(c2heA0n2, strA082);
            c2heA0n2.A0F();
            c2heA0n2.A2g(1);
            AbstractC165617oR.A1I(c2heA0n2, enumC45451zD);
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
            AbstractC165617oR.A1G(c2heA0n2, enumC45451zD2);
            AbstractC93744aC.A1H(c2h4A0V, c2heA0n2);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator itA10 = AbstractC22353AkE.A10(this.A01.A00);
            int i2 = 0;
            while (itA10.hasNext()) {
                BSQ bsq = (BSQ) itA10.next();
                String str = bsq.A03;
                if (str != null) {
                    String strValueOf = String.valueOf(i2);
                    String str2 = bsq.A01;
                    if (str2 == null) {
                        str2 = "";
                    }
                    arrayListA0t.add(new C22795Arn(null, null, null, strValueOf, str, str2, null, null, new C22419AlJ(8, this, c57162hE, c41681s62, c2jgA0T, c2jgA003), E1L.A00, 0, 0));
                }
                i2++;
            }
            if (!arrayListA0t.isEmpty()) {
                C29X c29xA0I = AbstractC22363AkO.A0I(AbstractC165637oT.A0J(null, 35.0d, 0), enumC45451zD2, 0);
                C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(C18O.A05(enumC45451zD2)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)));
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z = anonymousClass050.A0Y;
                AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
                AnonymousClass655.A02(anonymousClass655A0Y, arrayListA0t, Dy1.A00, new C22608AoS(10, c2jgA0T, this, fbUserSession));
                c120995n2 = new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0I, null, AnonymousClass657.A08(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
            }
            c2h4A0V.A00(c120995n2);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Q);
    }
}
