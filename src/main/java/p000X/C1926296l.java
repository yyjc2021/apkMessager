package p000X;

import android.graphics.drawable.RippleDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.96l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1926296l extends C1H4 {
    public final FbUserSession A00;
    public final InterfaceC22305AjS A01;
    public final C181488gO A02;
    public final MigColorScheme A03;
    public static final long A07 = AbstractC165627oS.A0D();
    public static final long A06 = AbstractC165627oS.A0B();
    public static final long A05 = AbstractC165627oS.A0E();
    public static final int A04 = C09670Ly.A01(127.5f);

    public C1926296l(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, MigColorScheme migColorScheme) {
        this.A00 = fbUserSession;
        this.A03 = migColorScheme;
        this.A01 = interfaceC22305AjS;
        this.A02 = c181488gO;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C119085j7 c119085j7A0y;
        String strA15;
        C24750yX.A0G(c479229a, 0);
        C138736ef c138736efAyI = this.A01.AyI();
        if (c138736efAyI == null || (c119085j7A0y = c138736efAyI.A0y()) == null || (strA15 = AbstractC165607oQ.A15(c119085j7A0y)) == null) {
            return null;
        }
        C1075453g c1075453gA00 = C5EN.A00(c479229a, AYX.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, AYW.A00);
        C2JI.A00(c479229a, new C22377Akd(c1075453gA00, 6), new Object[]{C0Es.A00});
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(C61692qy.A01(null, num, c28u, 1), num, 100.0f, 0);
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, AbstractC165607oQ.A0f(migColorScheme.Abf()), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC272018e.A05(68358);
        int iA04 = AbstractC165607oQ.A04(c119085j7A0y);
        Integer numValueOf = Integer.valueOf(iA04);
        int iA05 = AbstractC165607oQ.A05(c119085j7A0y);
        float f = (Integer.valueOf(iA05) == null || numValueOf == null || iA04 == 0) ? 1.0f : iA05 / iA04;
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        C2GD c2gd = C2GD.RELATIVE;
        Integer num2 = C0RG.A0Y;
        C29X c29xA012 = C61692qy.A01(c29xA002, num2, c2gd, 1);
        Integer num3 = C0RG.A01;
        C29X c29xA013 = C61692qy.A01(c29xA012, num3, "android.widget.Button", 0);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132030592);
        Integer num4 = C0RG.A0N;
        C29X c29xA014 = C61692qy.A01(C61692qy.A01(C61692qy.A01(c29xA013, num4, strA08, 0), num3, true, 2), C0RG.A1G, new C22419AlJ(33, this, c2h4A0V, fbUserSession, c1075453gA002, c1075453gA00), 2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C84Z c84zA06 = C84Z.A06(fbUserSession, c41681s63, migColorScheme);
        C84Y c84y = c84zA06.A01;
        c84y.A09 = strA15;
        c84y.A00 = f;
        c2h4A0V2.A00(c84zA06.A2N());
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        RippleDrawable rippleDrawableA03 = AbstractC50172Iv.A03(AbstractC165617oR.A02(c2h4A0V2, A05), AbstractC165647oU.A05(migColorScheme, A04), migColorScheme.Abe());
        C29X c29xA015 = C61692qy.A01(AbstractC165647oU.A0Q(null, num, num3, 100.0f, 0), num2, C2GD.ABSOLUTE, 1);
        long jA04 = AbstractC165617oR.A04();
        Integer num5 = C0RG.A0C;
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(c29xA015, num5, 1, jA04), num4, 1, jA04);
        Integer num6 = C0RG.A0j;
        C29X c29xA016 = C61692qy.A01(c29xA003, num6, true, 2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA017 = C61692qy.A01(AbstractC165637oT.A0N(AbstractC165647oU.A0Q(null, num3, num5, 0.0f, 1), AbstractC165607oQ.A0s(C0RG.A08, 0, A06), num, rippleDrawableA03, 2), num6, true, 2);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        C2GG c2ggA05 = C2GF.A05(c2h4A0V4.A00);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A5m, c45761zkA0O);
        c2ggA05.A2P(migColorScheme.BOc());
        long j = A07;
        c2ggA05.A1J(AbstractC165617oR.A02(c2h4A0V4, j));
        c2ggA05.A19(AbstractC165617oR.A02(c2h4A0V4, j));
        c2ggA05.A0D();
        AbstractC165627oS.A1I(c2ggA05.A00, c41681s64, c2h4A0V4, c2h4A0V3, c29xA017);
        AbstractC165627oS.A1I(C2H5.A0B(c41681s63, c2h4A0V3, c29xA016), c41681s62, c2h4A0V2, c2h4A0V, c29xA014);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA01);
    }
}
