package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196539Nw extends C1H4 {
    public static final long A0M = Double.doubleToRawLongBits(74.0d);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public Typeface A0D;
    public Typeface A0E;
    public Typeface A0F;
    public Drawable A0G;
    public FbUserSession A0H;
    public C7JN A0I;
    public C1GB A0J;
    public C89744Gn A0K;
    public AnonymousClass154 A0L;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C7JN c7jn;
        ?? r4;
        C1GB c1gbA0Y;
        String host;
        Uri uriA01;
        C24750yX.A0G(c479229a, 0);
        long j = this.A06;
        long j2 = A0M;
        if (AnonymousClass001.A1O((j > j2 ? 1 : (j == j2 ? 0 : -1)))) {
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(AbstractC165647oU.A0P(null, C0RG.A00, 0, j2), C0RG.A0Y, 0, j2);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            CallerContext callerContext = C9NM.A05;
            FbUserSession fbUserSession = this.A0H;
            int i = this.A03;
            c7jn = this.A0I;
            Uri uri = c7jn.A00;
            int iA02 = AbstractC165617oR.A02(c2h4A0V, j2);
            int iA022 = AbstractC165617oR.A02(c2h4A0V, j2);
            r4 = 1;
            C24750yX.A0G(fbUserSession, 1);
            C9NM c9nm = new C9NM();
            c9nm.A04 = fbUserSession;
            c9nm.A02 = i;
            c9nm.A03 = uri;
            c9nm.A00 = iA02;
            c9nm.A01 = iA022;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0Y = AbstractC165607oQ.A0Y(c9nm, c41681s6, c2h4A0V, c29xA00);
        } else {
            FbUserSession fbUserSession2 = this.A0H;
            int i2 = this.A03;
            c7jn = this.A0I;
            Uri uri2 = c7jn.A00;
            CallerContext callerContext2 = C9NM.A05;
            r4 = 1;
            C24750yX.A0G(fbUserSession2, 1);
            C9NM c9nm2 = new C9NM();
            c9nm2.A04 = fbUserSession2;
            c9nm2.A02 = i2;
            c9nm2.A03 = uri2;
            c9nm2.A00 = 287;
            c9nm2.A01 = 200;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0Y = c9nm2;
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A00, this.A0G, 2);
        long j3 = this.A09;
        long j4 = this.A08;
        long j5 = this.A07;
        C29X c29xA002 = C61682qx.A00(AbstractC165637oT.A0M(C61682qx.A00(c29xA01, C0RG.A09, 0, j5), AbstractC165607oQ.A0s(C0RG.A0A, 0, j3), 0, j5), C0RG.A0D, 0, j4);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(c1gbA0Y);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        Integer num = C0RG.A1G;
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num, 0, j3), C0RG.A02, 0, j3), C0RG.A04, 0, j3), C0RG.A05, 0, j3);
        Integer num2 = C0RG.A0C;
        C29X c29xA004 = C61672qw.A00(C61672qw.A00(c29xA003, num2, 1.0f, r4), num2, this.A00, 0);
        Integer num3 = C0RG.A0u;
        Boolean boolValueOf = Boolean.valueOf((boolean) r4);
        C29X c29xA012 = C61692qy.A01(C61692qy.A01(c29xA004, num3, boolValueOf, 2), num, new C22405Al5(this, r4), 2);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        String str = c7jn.A0M;
        int i3 = this.A04;
        long j6 = this.A0C;
        Typeface typeface = this.A0F;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s64, str, 0, i3);
        AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y, 0, j6);
        AbstractC165647oU.A0r(typeface, c2h4A0V3, c2imA0Y, jA04);
        AbstractC165637oT.A1G(c2imA0Y, null, false);
        c2imA0Y.A2l(r4);
        c2imA0Y.A33(null);
        AbstractC165637oT.A1E(c2h4A0V3, c2imA0Y, jA04);
        AbstractC165637oT.A1J(c2imA0Y, r4, false);
        AbstractC165627oS.A1K(c2h4A0V3, c2imA0Y);
        long j7 = this.A0B;
        Integer num4 = C0RG.A1O;
        C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(num4, 0, j7), num3, boolValueOf, 2);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        String str2 = c7jn.A0K;
        int i4 = this.A02;
        long j8 = this.A0A;
        Typeface typeface2 = this.A0E;
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c2h4A0V4.A00, str2, 0, i4);
        AbstractC165637oT.A1D(c2h4A0V4, c2imA0Y2, 0, j8);
        AbstractC165647oU.A0r(typeface2, c2h4A0V4, c2imA0Y2, jA04);
        AbstractC165637oT.A1G(c2imA0Y2, null, false);
        c2imA0Y2.A2l(r4);
        c2imA0Y2.A33(null);
        AbstractC165637oT.A1E(c2h4A0V4, c2imA0Y2, jA04);
        AbstractC165637oT.A1J(c2imA0Y2, r4, false);
        AbstractC165627oS.A1K(c2h4A0V4, c2imA0Y2);
        c2h4A0V3.A00(C2H5.A09(c41681s64, c2h4A0V4, c29xA0N));
        C29X c29xA0N2 = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(num4, 0, j7), num3, boolValueOf, 2);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        String str3 = c7jn.A0B;
        if (str3 == null || (uriA01 = C0C4.A01(this.A0L, str3)) == null || (host = uriA01.getHost()) == null) {
            host = null;
        } else if (C24750yX.A0W("www.", r4, host)) {
            host = AbstractC93734aB.A18(host, 4);
        }
        int i5 = this.A01;
        long j9 = this.A05;
        Typeface typeface3 = this.A0D;
        C2IM c2imA0Y3 = AbstractC165637oT.A0Y(c2h4A0V5.A00, host, 0, i5);
        AbstractC165637oT.A1D(c2h4A0V5, c2imA0Y3, 0, j9);
        AbstractC165647oU.A0r(typeface3, c2h4A0V5, c2imA0Y3, jA04);
        AbstractC165637oT.A1G(c2imA0Y3, null, false);
        c2imA0Y3.A2l(r4);
        c2imA0Y3.A33(null);
        AbstractC165637oT.A1E(c2h4A0V5, c2imA0Y3, jA04);
        AbstractC165637oT.A1J(c2imA0Y3, r4, false);
        AbstractC165627oS.A1K(c2h4A0V5, c2imA0Y3);
        c2h4A0V3.A00(C2H5.A09(c41681s64, c2h4A0V5, c29xA0N2));
        c2h4A0V2.A00(C2H5.A09(c41681s63, c2h4A0V3, c29xA012));
        C29X c29xA005 = C61672qw.A00(null, C0RG.A01, 1.0f, r4);
        C28u c28u = C28u.FLEX_END;
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V6.A00(this.A0J);
        return AbstractC165617oR.A0J(C2H5.A0K(c41681s63, c2h4A0V6, c29xA005, c28u, null, enumC49622Gn), c41681s62, c2h4A0V2, c29xA002);
    }
}
