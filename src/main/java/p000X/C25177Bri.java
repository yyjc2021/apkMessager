package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bri, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25177Bri extends C1H4 {
    public static final CallerContext A07 = CallerContext.A0B("UgcVoiceSelectionComponent");
    public FbUserSession A00;
    public C23960BSx A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public Function0 A05;
    public Function1 A06;

    private final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC165637oT.A0S(AbstractC93754aD.A0S(num, 100.0f, 0), num, C28u.CENTER);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C24064BZl c24064BZlA05 = C25372BvY.A05(c2h4A0V.A00);
        LightColorScheme.A00();
        C24064BZl.A06(c2h4A0V, c24064BZlA05, this.A02);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA0S);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29163DoA.A00);
        C45441zC c45441zCA0J = AbstractC22355AkG.A0J(c479229a, 100.0f);
        C45441zC c45441zCA0J2 = AbstractC22355AkG.A0J(c479229a, 110.0f);
        C45441zC c45441zCA00 = AbstractC120625mK.A00(c479229a, c45441zCA0J, Dy3.A00);
        C45441zC c45441zCA002 = AbstractC120625mK.A00(c479229a, c45441zCA0J2, Dy2.A00);
        Object objA00 = C2J4.A00(c479229a, new C22534AnD(4, c45441zCA0J2, c45441zCA0J, c2jgA00, c45441zCA00, c45441zCA002), new Object[0]);
        C23960BSx c23960BSx = this.A01;
        C2JI.A00(c479229a, new C22532AnB(48, objA00, this), new Object[]{c23960BSx});
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2), num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0M, num2, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, false);
        c93934aXA0f.A2X(this.A04);
        c93934aXA0f.A2Z(false);
        C28261DSh.A01(c2h4A0V, c93934aXA0f, this, 9);
        String str = this.A03;
        Uri uriA04 = str != null ? C0C4.A04(str) : null;
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        InterfaceC162197iL interfaceC162197iLA01 = uriA04 != null ? C5LL.A01(uriA04, null) : AbstractC22360AkL.A0M(migColorScheme.B7V());
        C29X c29xA0O = AbstractC22363AkO.A0O(C61692qy.A01(null, num, C28u.CENTER, 1), num, 120.0d, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0I = AbstractC22363AkO.A0I(c29xA0O, enumC45451zD, 0);
        C45441zC c45441zC = c45441zCA002;
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            c45441zC = c45441zCA00;
        }
        Integer num3 = C0RG.A1G;
        C29X c29xA0O2 = AbstractC22359AkK.A0O(c45441zC, c29xA0I, num3);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            c45441zCA002 = c45441zCA00;
        }
        C29X c29xA0O3 = AbstractC22359AkK.A0O(c45441zCA002, c29xA0O2, C0RG.A1O);
        C53F c53fA0E = AbstractC22363AkO.A0E(interfaceC84623wX);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C53E c53eA0L = AbstractC22360AkL.A0L(c53fA0E, interfaceC162197iLA01, c2h4A0V2);
        c53eA0L.A0V(1.0f);
        c53eA0L.A2T(A07);
        c53eA0L.A0b(100.0f);
        AbstractC22358AkJ.A1D(AbstractC22352AkD.A0F(c53eA0L), c41681s62, c2h4A0V2, c2h4A0V, c29xA0O3);
        C29X c29xA0Q = AbstractC165647oU.A0Q(AbstractC165637oT.A0Q(null, num, migColorScheme.BHB(), 2), num, num2, 100.0f, 0);
        long jA04 = AbstractC165617oR.A04();
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        for (BTR btr : c23960BSx.A06) {
            String str2 = btr.A01;
            C41681s6 c41681s65 = c2h4A0V5.A00;
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s65);
            C2HE c2heA0h = AbstractC22359AkK.A0h(c2h4A0V6.A00, migColorScheme, str2, 0);
            c2heA0h.A2d();
            c2heA0h.A2V();
            c2heA0h.A2g(2);
            c2heA0h.A2R();
            AbstractC22362AkN.A1N(c2heA0h, EnumC45451zD.A06, enumC45451zD);
            AbstractC165617oR.A1H(c2heA0h, enumC45451zD);
            AbstractC22359AkK.A1H(c2heA0h.A2N(), c41681s65, c2h4A0V6, c2h4A0V5);
            Iterator itA10 = AbstractC22353AkE.A10(btr.A00);
            while (itA10.hasNext()) {
                BSQ bsq = (BSQ) itA10.next();
                c2h4A0V5.A00(A05(c2h4A0V5));
                BSQ bsq2 = c23960BSx.A01;
                String str3 = bsq2 != null ? bsq2.A04 : null;
                String str4 = bsq.A04;
                boolean zAreEqual = C24750yX.areEqual(str3, str4);
                C22532AnB c22532AnB = new C22532AnB(49, bsq, this);
                C57C c57cA02 = AbstractC27822D5y.A02(bsq.equals(c23960BSx.A00) ? EnumC34131dQ.A5U : EnumC34131dQ.A5m, migColorScheme, AbstractC480029j.A08(c2h4A0V5, 2132034763), 0);
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add((Object) AbstractC156247Uk.A00(DFG.A00(c22532AnB, 9), migColorScheme, AbstractC480029j.A08(c2h4A0V5, 2132034764), zAreEqual));
                AbstractC272018e.A05(82137);
                C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0R(null, num2, 2, true), num3, C29967E3i.A00(c22532AnB, 15), 2);
                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s65);
                FbUserSession fbUserSession = this.A00;
                C41681s6 c41681s66 = c2h4A0V7.A00;
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                c1083656wA0c.A03 = c57cA02;
                c1083656wA0c.A08(str4);
                c1083656wA0c.A07(AbstractC10760Rg.A0b(bsq.A01, AbstractC480029j.A08(c2h4A0V7, 2132035338), ' '));
                AbstractC165627oS.A1H(AbstractC22364AkP.A0W(fbUserSession, c41681s66, c1083656wA0c, migColorScheme, builder), c41681s65, c2h4A0V7, c2h4A0V5, c29xA01);
            }
            c2h4A0V5.A00(A05(c2h4A0V5));
        }
        AbstractC165627oS.A1G(C2H5.A03(c41681s64, c2h4A0V5), c41681s63, c2h4A0V4, c2h4A0V3);
        return AbstractC165607oQ.A0Y(new C22828AsM(C2H5.A03(c41681s62, c2h4A0V3), c29xA0Q, null, null, null, null, jA04, jA04, false, false, false, false, true, true), c41681s6, c2h4A0V, c29xA00);
    }
}
