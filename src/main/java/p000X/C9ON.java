package p000X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9ON, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9ON extends C1H4 {
    public float A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public Integer A03;
    public Integer A04;
    public Long A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public static final CallerContext A0B = CallerContext.A0B("CommunityHighlightsModuleGalleryItemImageFillContentsComponent");
    public static final int A0A = C09670Ly.A01(204.0f);

    private final boolean A05() {
        String str;
        return (this.A03 == C0RG.A00 || (str = this.A09) == null || !(AbstractC18130li.A0Q(str) ^ true)) ? false : true;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0O;
        String str;
        AnonymousClass271 anonymousClass271A0Y;
        float f;
        AnonymousClass271 anonymousClass271A0Y2;
        String str2;
        C9LF c9lf;
        AnonymousClass271 anonymousClass271A0Y3;
        Long l;
        Long l2;
        Long l3;
        float f2;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C26T c26tA06 = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, zA1b ? 1 : 0);
        C2GD c2gd = C2GD.RELATIVE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0S(c29xA00, num3, c2gd), num2, AbstractC165607oQ.A0f(this.A02.Aoq()), 2);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str3 = this.A08;
        if (str3 == null || str3.length() == 0) {
            anonymousClass271A0O = null;
        } else {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C53E c53eA06 = C53C.A06(c41681s62);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str3);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c53eA06.A2P(uriA04);
            C53G c53gA0P = AbstractC165627oS.A0P();
            AbstractC165607oQ.A1J(c53gA0P, AbstractC165637oT.A05(c2h4A0V, this.A00));
            c53gA0P.A03(this.A02.Aoq());
            c53gA0P.A0M = true;
            AbstractC165617oR.A18(c53eA06, c53gA0P);
            c53eA06.A2T(A0B);
            c53eA06.A0q(100.0f);
            c53eA06.A0b(100.0f);
            c53eA06.A2H(zA1b);
            anonymousClass271A0O = AbstractC165647oU.A0O(AbstractC165617oR.A0E(c53eA06), c41681s62, AbstractC165647oU.A0Q(null, num, num2, 100.0f, zA1b ? 1 : 0), AbstractC165607oQ.A0t(num3, C2GD.ABSOLUTE, 1));
        }
        c2h4A0V.A00(anonymousClass271A0O);
        if ((this.A06 == null || !(!AbstractC18130li.A0Q(r0))) && ((str = this.A07) == null || !(!AbstractC18130li.A0Q(str)))) {
            anonymousClass271A0Y = null;
        } else {
            int iIntValue = this.A03.intValue();
            if (iIntValue == 2) {
                f2 = 28.0f;
            } else if (iIntValue == 1) {
                f2 = 33.0f;
            } else {
                if (iIntValue != zA1b) {
                    throw C18N.A16();
                }
                f2 = 45.0f;
            }
            C29X c29xA002 = C61672qw.A00(C61672qw.A00(null, num, f2, zA1b ? 1 : 0), num2, 100.0f, zA1b ? 1 : 0);
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            int iA05 = AbstractC165647oU.A05(this.A02, A0A);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColors(new int[]{iA05, 0});
            gradientDrawable.setOrientation(orientation);
            C29X c29xA012 = C61692qy.A01(C61692qy.A01(c29xA002, num2, gradientDrawable, 2), num3, C2GD.ABSOLUTE, 1);
            long jA04 = AbstractC165617oR.A04();
            C29X c29xA003 = C61682qx.A00(C61682qx.A00(c29xA012, C0RG.A0C, 1, jA04), C0RG.A0N, 1, jA04);
            C41681s6 c41681s63 = c2h4A0V.A00;
            anonymousClass271A0Y = C2H5.A0Y(c41681s63, AbstractC165627oS.A0V(c41681s63), c29xA003);
        }
        c2h4A0V.A00(anonymousClass271A0Y);
        if (A05() || this.A04 != null || ((l3 = this.A05) != null && l3.longValue() > 0)) {
            boolean zA05 = A05();
            int iIntValue2 = this.A03.intValue();
            if (zA05) {
                if (iIntValue2 == 2) {
                    f = 40.0f;
                } else if (iIntValue2 == 1) {
                    f = 42.0f;
                } else {
                    if (iIntValue2 != zA1b) {
                        throw C18N.A16();
                    }
                    f = 50.0f;
                }
            } else if (iIntValue2 == 2) {
                f = 22.0f;
            } else if (iIntValue2 == 1) {
                f = 30.0f;
            } else {
                if (iIntValue2 != zA1b) {
                    throw C18N.A16();
                }
                f = 36.0f;
            }
            C29X c29xA004 = C61672qw.A00(C61672qw.A00(null, num, f, zA1b ? 1 : 0), num2, 100.0f, zA1b ? 1 : 0);
            GradientDrawable.Orientation orientation2 = GradientDrawable.Orientation.BOTTOM_TOP;
            int iA052 = AbstractC165647oU.A05(this.A02, A0A);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColors(new int[]{iA052, 0});
            gradientDrawable2.setOrientation(orientation2);
            C29X c29xA013 = C61692qy.A01(C61692qy.A01(c29xA004, num2, gradientDrawable2, 2), num3, C2GD.ABSOLUTE, 1);
            long jA042 = AbstractC165617oR.A04();
            C29X c29xA005 = C61682qx.A00(C61682qx.A00(c29xA013, C0RG.A0C, 1, jA042), C0RG.A0j, 1, jA042);
            C41681s6 c41681s64 = c2h4A0V.A00;
            anonymousClass271A0Y2 = C2H5.A0Y(c41681s64, AbstractC165627oS.A0V(c41681s64), c29xA005);
        } else {
            anonymousClass271A0Y2 = null;
        }
        c2h4A0V.A00(anonymousClass271A0Y2);
        FbUserSession fbUserSession = this.A01;
        if ((this.A06 == null || !(!AbstractC18130li.A0Q(r0))) && ((str2 = this.A07) == null || !(!AbstractC18130li.A0Q(str2)))) {
            c9lf = null;
        } else {
            MigColorScheme migColorScheme = this.A02;
            String str4 = this.A07;
            String str5 = this.A06;
            C24750yX.A0G(fbUserSession, 1);
            C24750yX.A0G(migColorScheme, 2);
            c9lf = new C9LF();
            c9lf.A00 = fbUserSession;
            c9lf.A01 = migColorScheme;
            c9lf.A03 = str4;
            c9lf.A02 = str5;
            c9lf.A04 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA006 = C61672qw.A00(C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, jA0G), num2, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s65 = c2h4A0V.A00;
        AbstractC165627oS.A1H(c9lf, c41681s65, AbstractC165627oS.A0V(c41681s65), c2h4A0V, c29xA006);
        if (A05() || this.A04 != null || ((l2 = this.A05) != null && l2.longValue() > 0)) {
            if (A05()) {
                C29X c29xA007 = C61682qx.A00(null, C0RG.A03, zA1b ? 1 : 0, AbstractC165627oS.A0F());
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s65);
                C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, zA1b ? 1 : 0);
                c2heA0p.A2p(this.A02);
                c2heA0p.A2q(this.A09);
                c2heA0p.A2T();
                c2heA0p.A2Z();
                c2heA0p.A2g(this.A03 == C0RG.A0C ? 2 : 1);
                AbstractC93744aC.A1H(c2h4A0V2, c2heA0p);
                anonymousClass271A0Y3 = C2H5.A0Y(c41681s65, c2h4A0V2, c29xA007);
            } else {
                anonymousClass271A0Y3 = null;
            }
            Integer num4 = this.A04;
            C24990Boh c24990Boh = (num4 != null || ((l = this.A05) != null && l.longValue() > 0)) ? new C24990Boh(fbUserSession, this.A02, num4, this.A05, true) : null;
            C29X c29xA008 = C61672qw.A00(AbstractC165637oT.A0K(null, AbstractC165607oQ.A0r(zA1b ? 1 : 0, jA0G), zA1b ? 1 : 0, AbstractC165627oS.A0B()), num2, 100.0f, zA1b ? 1 : 0);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s65);
            c2h4A0V3.A00(anonymousClass271A0Y3);
            c2h4A0V3.A00(c24990Boh);
            c26tA06 = C2H5.A06(c41681s65, c2h4A0V3, c29xA008);
        }
        c2h4A0V.A00(c26tA06);
        return C2H5.A0N(c41681s6, c2h4A0V, c29xA01, enumC49622Gn);
    }
}
