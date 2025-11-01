package p000X;

import android.graphics.Color;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9NK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NK extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("MemoryMediaComponent");
    public float A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165637oT.A12(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A01;
        int iAz7 = migColorScheme.Az7();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iAz7), 2));
        Integer num2 = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61672qw.A00(c29xA0d, num2, 1.0f, 1), num, C187118rD.A00(this, 48));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(this.A02);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        float f = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        AbstractC165617oR.A18(c53eA06, AbstractC165627oS.A0P());
        C26T c26tA0N = null;
        c53eA06.A2S(C5LL.A01(uriA04, null));
        c53eA06.A0q(100.0f);
        c53eA06.A2T(A05);
        if (f == 0.0f) {
            f = 0.5625f;
        }
        c53eA06.A2O(f);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c53eA06.A0D();
        c2h4A0V2.A00(c53eA06.A00);
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.SPACE_BETWEEN;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA0O = AbstractC165637oT.A0O(C61692qy.A01(null, num3, c2gd, 1), num2, 0.0d, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C190758yW c190758yWA06 = C190758yW.A06(c41681s64);
        c190758yWA06.A0b(20.0f);
        C190758yW.A07(c190758yWA06, c2h4A0V3, Color.argb(StringTreeSet.OFFSET_BASE_ENCODING, 0, 0, 0), 0);
        C190758yW c190758yWA062 = C190758yW.A06(c41681s64);
        c190758yWA062.A0b(20.0f);
        C190758yW.A07(c190758yWA062, c2h4A0V3, 0, Color.argb(StringTreeSet.OFFSET_BASE_ENCODING, 0, 0, 0));
        c2h4A0V2.A00(C2H5.A0A(c41681s63, c2h4A0V3, c29xA0O));
        if (this.A03 != null) {
            C28u c28u = C28u.FLEX_START;
            C29X c29xA0Q = AbstractC165647oU.A0Q(C61692qy.A01(null, num3, c2gd, 1), num, num2, 100.0f, 0);
            long jA05 = C18O.A05(EnumC45451zD.A03);
            C29X c29xA0L = AbstractC165637oT.A0L(c29xA0Q, AbstractC165607oQ.A0r(0, jA05), 0, C18O.A05(EnumC45451zD.A04));
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
            C41681s6 c41681s65 = c2h4A0V4.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
            c2h4A0V5.A00(new C78673l8(null, EnumC78663l7.A0o, C0RG.A0C, C0RG.A0T));
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V5, 0);
            C18O.A13(c2heA0p, EnumC45451zD.A05, AnonymousClass277.START);
            c2heA0p.A0q(100.0f);
            AbstractC165607oQ.A1S(c2heA0p, c2h4A0V5, 2132035614);
            c2heA0p.A2g(1);
            c2heA0p.A2Y();
            c2heA0p.A2D(true);
            c2heA0p.A2I(true);
            c2heA0p.A2T();
            c2heA0p.A1o(c28u);
            C29W c29w = C29W.A08;
            c2heA0p.A2l(c29w);
            MigColorScheme migColorScheme2 = this.A01;
            c2heA0p.A2p(migColorScheme2);
            AbstractC93744aC.A1H(c2h4A0V5, c2heA0p);
            c2h4A0V4.A00(C2H5.A0W(c41681s65, c2h4A0V5, c29xA00));
            C2HE c2heA05 = C2H9.A05(c41681s65, 0);
            c2heA05.A0q(100.0f);
            c2heA05.A2q(this.A03);
            c2heA05.A2g(1);
            c2heA05.A2Y();
            c2heA05.A2T();
            c2heA05.A1o(c28u);
            c2heA05.A2l(c29w);
            c2heA05.A2p(migColorScheme2);
            AbstractC93744aC.A1H(c2h4A0V4, c2heA05);
            c26tA0N = C2H5.A0N(c41681s63, c2h4A0V4, c29xA0L, enumC49622Gn2);
        }
        c2h4A0V2.A00(c26tA0N);
        c2h4A0V.A00(C2H5.A0M(c41681s62, c2h4A0V2, null, enumC49622Gn));
        return AbstractC165607oQ.A0Y(C2H5.A0Q(c41681s62, AbstractC165637oT.A0Q(AbstractC165647oU.A0Q(C61692qy.A01(null, num3, c2gd, 1), num2, num, 100.0f, 0), num, migColorScheme.CsG(new C2O6(83886080, 352321535)), 2)), c41681s6, c2h4A0V, c29xA0Y);
    }
}
