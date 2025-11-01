package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bnn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24934Bnn extends C1H4 {
    public FbUserSession A00;
    public List A01;
    public Function1 A02;
    public static final long A05 = Float.floatToRawIntBits(17.0f) | 9221683186994511872L;
    public static final long A03 = AbstractC22363AkO.A04(13.0f);
    public static final long A04 = AbstractC22358AkJ.A08();
    public static final long A06 = AbstractC165617oR.A05();
    public static final long A07 = AbstractC165617oR.A06();
    public static final long A08 = AbstractC165627oS.A0B();

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
        C28u c28u = C28u.FLEX_START;
        C28u c28u2 = C28u.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        Iterable iterable = this.A01;
        if (iterable == null) {
            iterable = C17700kr.A00;
        }
        AnonymousClass655.A02(anonymousClass655A0Y, iterable, C29912E1f.A00, new C22449Alp(16, migColorSchemeA0d, this));
        c2h4A0V.A00(new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A05(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, A08);
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(C61672qw.A00(c29xA00, num, 1.0f, 1), C0RG.A0C, 0.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132034365);
        long j = A03;
        int iBCT = migColorSchemeA0d.BCT();
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0r(0, A07), num, 1.0f, 1);
        C29W c29w = C29W.A05;
        Typeface typeface = Typeface.DEFAULT;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, strA08, 0, iBCT);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, j);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        AbstractC165637oT.A1G(c2imA0Y, c29w, false);
        c2imA0Y.A2T();
        c2imA0Y.A33(null);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, false);
        AbstractC165637oT.A14(null, c2h4A0V2, c29xA0M, c2imA0Y);
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0J(c41681s6, c2h4A0V, null, c28u, c28u2);
    }
}
