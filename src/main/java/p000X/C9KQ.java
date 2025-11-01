package p000X;

import android.graphics.Typeface;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9KQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KQ extends C1H4 {
    public C207429sv A00;
    public MigColorScheme A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, AYC.A00);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C28u c28u = C28u.FLEX_END;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 100.0f, 0));
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A02) {
            C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
            long jA01 = AbstractC480029j.A01(c2h4A0V);
            C29X c29xA003 = C61682qx.A00(AbstractC165637oT.A0M(c29xA002, AbstractC165607oQ.A0s(C0RG.A09, 0, jA01), 0, AbstractC480029j.A01(c2h4A0V)), C0RG.A0D, 0, C2H6.A01(1.0f / 2.1f, C2H6.A03(AbstractC480029j.A05(c2h4A0V, 2132344848), 3)));
            EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.SPACE_EVENLY;
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C29X c29xA0L = AbstractC165637oT.A0L(AbstractC165637oT.A0T(null, num, new C64X(C0CS.A00(AbstractC480329m.A00(c2h4A0V2), 35.0f), this.A01.BIn())), AbstractC165607oQ.A0r(0, AbstractC165617oR.A03()), 0, AbstractC165627oS.A0G());
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C29X c29xA004 = C61672qw.A00(null, num, 70.0f, 0);
            String str = (String) c2jgA00.A00();
            C41681s6 c41681s64 = c2h4A0V3.A00;
            int iA01 = C41601rw.A02.A01(c41681s64.A0C);
            long jA0A = AbstractC165637oT.A0A(32.5f);
            Typeface typefaceCreate = Typeface.create("roboto", 0);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.START;
            long jA04 = AbstractC165617oR.A04();
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s64, str, 0, iA01);
            AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y, 0, jA0A);
            AbstractC165647oU.A0r(typefaceCreate, c2h4A0V3, c2imA0Y, jA04);
            c2imA0Y.A2Q();
            c2imA0Y.A2k(0);
            c2imA0Y.A2X();
            c2imA0Y.A2h(0.8f);
            c2imA0Y.A37(false);
            c2imA0Y.A2m(0);
            c2imA0Y.A2l(1);
            c2imA0Y.A33(null);
            AbstractC165637oT.A1E(c2h4A0V3, c2imA0Y, jA04);
            c2imA0Y.A39(true);
            c2imA0Y.A35(false);
            c2imA0Y.A38(false);
            c2imA0Y.A36(true);
            c2imA0Y.A2x(truncateAt);
            c2imA0Y.A1m(null);
            AbstractC165637oT.A14(null, c2h4A0V3, c29xA004, c2imA0Y);
            C29707Dx0 c29707Dx0 = new C29707Dx0(41, c2jgA00, this);
            C196069Mb c196069Mb = new C196069Mb();
            c196069Mb.A00 = c29707Dx0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(AbstractC165607oQ.A0Z(c196069Mb, c41681s63, c2h4A0V3, c29xA0L));
            c2h4A0V.A00(C2H5.A0M(c41681s62, c2h4A0V2, c29xA003, enumC49622Gn2));
        }
        return C2H5.A0m(c41681s6, c2h4A0V, c29xA00, c28u, enumC49622Gn);
    }
}
