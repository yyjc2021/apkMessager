package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.94e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1922194e extends C1H4 {
    public static final long A05 = Double.doubleToRawLongBits(58.0d);
    public final MigColorScheme A00;
    public final Float A01;
    public final FbUserSession A02;
    public final InterfaceC22305AjS A03;
    public final C181488gO A04;

    static {
        C09670Ly.A01(127.5f);
    }

    public C1922194e(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, MigColorScheme migColorScheme, Float f) {
        this.A02 = fbUserSession;
        this.A00 = migColorScheme;
        this.A03 = interfaceC22305AjS;
        this.A01 = f;
        this.A04 = c181488gO;
    }

    private final C1GB A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q) {
        String strA0t;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C118275hO c118275hOAzx = this.A03.Azx();
        if (c118275hOAzx == null || (strA0t = c118275hOAzx.A0t(285928380)) == null || !C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36321155443213657L)) {
            return new C479929i();
        }
        C28u c28u = C28u.FLEX_END;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        long j = A05;
        Integer num2 = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(c29xA00, num2, 0, j), C0RG.A0Y, C2GD.ABSOLUTE, 1);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA002 = C61682qx.A00(c29xA01, num2, 1, jA04);
        Integer num3 = C0RG.A0j;
        C29X c29xA003 = C61682qx.A00(c29xA002, num3, 1, jA04);
        int iA05 = AbstractC165647oU.A05(this.A00, C09670Ly.A01(204.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{iA05, 0});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        C29X c29xA0R = AbstractC165637oT.A0R(C61692qy.A01(c29xA003, num, gradientDrawable, 2), num3, 2, true);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        long j2 = C33S.A04;
        C24750yX.A0G(fbUserSession, 1);
        C33S c33s = new C33S();
        c33s.A00 = fbUserSession;
        c33s.A02 = null;
        c33s.A01 = strA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c33s);
        return C2H5.A0m(c41681s6AgU, c2h4A0V, c29xA0R, c28u, enumC49622Gn);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C119085j7 c119085j7A0y;
        String strA15;
        Float fValueOf;
        float fFloatValue;
        EnumC34131dQ enumC34131dQ;
        String strA12;
        C24750yX.A0G(c479229a, 0);
        InterfaceC22305AjS interfaceC22305AjS = this.A03;
        C138736ef c138736efAyI = interfaceC22305AjS.AyI();
        if (c138736efAyI == null || (c119085j7A0y = c138736efAyI.A0y()) == null || (strA15 = AbstractC165607oQ.A15(c119085j7A0y)) == null) {
            return null;
        }
        int iA04 = AbstractC165607oQ.A04(c119085j7A0y);
        Integer numValueOf = Integer.valueOf(iA04);
        int iA05 = AbstractC165607oQ.A05(c119085j7A0y);
        Integer numValueOf2 = Integer.valueOf(iA05);
        C183058jS c183058jS = (C183058jS) AbstractC272018e.A05(67540);
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        boolean zA1W = C18O.A1W(c118275hOAzx != null ? c118275hOAzx.A0w() : null, EnumC183068jT.OVERLAY_PREVIEW);
        if (numValueOf == null || numValueOf2 == null) {
            fValueOf = null;
            fFloatValue = 1.0f;
        } else {
            float f = iA04;
            fFloatValue = iA05 / f;
            fValueOf = Float.valueOf(c183058jS.A02(interfaceC22305AjS, zA1W) / f);
        }
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0S(null, num, c28u), num, 100.0f, 0);
        MigColorScheme migColorScheme = this.A00;
        C29X c29xA0T = AbstractC165637oT.A0T(c29xA00, num, AbstractC165607oQ.A0f(migColorScheme.Abf()));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A02;
        boolean z = !C183058jS.A01(fbUserSession, c118275hOAzx);
        if (!zA1W) {
            enumC34131dQ = null;
            if (c118275hOAzx != null && (strA12 = c118275hOAzx.A12()) != null) {
                switch (strA12.hashCode()) {
                    case -1523187131:
                        if (strA12.equals("MESSENGER_ICON")) {
                            enumC34131dQ = EnumC34131dQ.A0R;
                            break;
                        }
                        break;
                    case -1146318996:
                        if (strA12.equals("MULTI_PHOTO")) {
                            enumC34131dQ = EnumC34131dQ.A5f;
                            break;
                        }
                        break;
                    case -792346362:
                        if (strA12.equals("INSTAGRAM_ICON")) {
                            enumC34131dQ = EnumC34131dQ.A0N;
                            break;
                        }
                        break;
                    case 81665115:
                        if (strA12.equals("VIDEO")) {
                            enumC34131dQ = EnumC34131dQ.A7p;
                            break;
                        }
                        break;
                    case 2097282943:
                        if (strA12.equals("REELS_ICON")) {
                            enumC34131dQ = EnumC34131dQ.A0P;
                            break;
                        }
                        break;
                }
            }
        } else {
            enumC34131dQ = null;
        }
        C1GB c1gbA05 = z ? A05(fbUserSession, c2h4A0V) : null;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0S(C61672qw.A00(null, num, 100.0f, 0), C0RG.A0Y, C2GD.RELATIVE), C0RG.A01, "android.widget.Button", 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C84Z c84zA06 = C84Z.A06(fbUserSession, c2h4A0V2.A00, migColorScheme);
        C84Y c84y = c84zA06.A01;
        c84y.A09 = strA15;
        Float f2 = this.A01;
        if (f2 != null) {
            fFloatValue = f2.floatValue();
        }
        c84y.A00 = fFloatValue;
        c84y.A04 = enumC34131dQ;
        c84y.A07 = fValueOf;
        c2h4A0V2.A00(c84zA06.A2N());
        AbstractC165627oS.A1I(c1gbA05, c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0T);
    }
}
