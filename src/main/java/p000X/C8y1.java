package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.8y1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8y1 extends C1H4 {
    public final C190438xx A00;
    public final EnumC190538yA A01;
    public final C190468y2 A02;
    public final MigColorScheme A03;
    public final InterfaceC22044Aeg A04;
    public final InterfaceC22180Ah9 A05;
    public final InterfaceC22045Aeh A06;
    public final InterfaceC90084Ig A07;
    public final InterfaceC22189AhI A08;
    public final C1727985d A09;
    public final InterfaceC22192AhL A0A;
    public final Long A0B;
    public final String A0C;
    public final String A0D;
    public final C08Q A0E;
    public final boolean A0F;
    public final boolean A0G;

    public C8y1(C190468y2 c190468y2, MigColorScheme migColorScheme, InterfaceC22044Aeg interfaceC22044Aeg, InterfaceC22180Ah9 interfaceC22180Ah9, InterfaceC22045Aeh interfaceC22045Aeh, InterfaceC90084Ig interfaceC90084Ig, InterfaceC22189AhI interfaceC22189AhI, C190438xx c190438xx, EnumC190538yA enumC190538yA, C1727985d c1727985d, InterfaceC22192AhL interfaceC22192AhL, Long l, String str, String str2, C08Q c08q, boolean z, boolean z2) {
        C18O.A1Q(migColorScheme, 1, interfaceC22044Aeg);
        this.A03 = migColorScheme;
        this.A0C = str;
        this.A0D = str2;
        this.A00 = c190438xx;
        this.A02 = c190468y2;
        this.A0F = z;
        this.A01 = enumC190538yA;
        this.A07 = interfaceC90084Ig;
        this.A04 = interfaceC22044Aeg;
        this.A0E = c08q;
        this.A08 = interfaceC22189AhI;
        this.A0G = z2;
        this.A05 = interfaceC22180Ah9;
        this.A06 = interfaceC22045Aeh;
        this.A09 = c1727985d;
        this.A0A = interfaceC22192AhL;
        this.A0B = l;
    }

    private final C26T A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q) {
        C1GB c1gb;
        C1GB c479929i;
        C190438xx c190438xx = this.A00;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(c190438xx.A0S ? 4 : 0);
        int iOrdinal = c190438xx.A09.ordinal();
        if (iOrdinal == 2) {
            MigColorScheme migColorScheme = this.A03;
            C24750yX.A0G(migColorScheme, 1);
            C196199Mo c196199Mo = new C196199Mo();
            c196199Mo.A00 = migColorScheme;
            c196199Mo.A01 = c190438xx;
            c1gb = c196199Mo;
        } else {
            if (iOrdinal != 1) {
                c479929i = new C479929i();
                C29Y c29y = C29X.A02;
                EnumC190538yA enumC190538yA = this.A01;
                C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0J(C61682qx.A00(null, C0RG.A00, 0, Double.doubleToRawLongBits(enumC190538yA.cardWidthDp)), enumC190538yA.cardHeightDp, 0), C0RG.A0N, 1, jDoubleToRawLongBits);
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                return AbstractC165607oQ.A0Y(c479929i, c41681s6AgU, AbstractC165627oS.A0V(c41681s6AgU), c29xA00);
            }
            MigColorScheme migColorScheme2 = this.A03;
            C18O.A1L(migColorScheme2, 1, fbUserSession);
            C195639Kk c195639Kk = new C195639Kk();
            c195639Kk.A01 = migColorScheme2;
            c195639Kk.A02 = c190438xx;
            c195639Kk.A00 = fbUserSession;
            c1gb = c195639Kk;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c479929i = c1gb;
        C29Y c29y2 = C29X.A02;
        EnumC190538yA enumC190538yA2 = this.A01;
        C29X c29xA002 = C61682qx.A00(AbstractC165637oT.A0J(C61682qx.A00(null, C0RG.A00, 0, Double.doubleToRawLongBits(enumC190538yA2.cardWidthDp)), enumC190538yA2.cardHeightDp, 0), C0RG.A0N, 1, jDoubleToRawLongBits);
        C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
        return AbstractC165607oQ.A0Y(c479929i, c41681s6AgU2, AbstractC165627oS.A0V(c41681s6AgU2), c29xA002);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        int i2;
        int iA02;
        C24750yX.A0G(c479229a, 0);
        C190438xx c190438xx = this.A00;
        boolean z = c190438xx.A0S;
        EnumC190538yA enumC190538yA = this.A01;
        if (z) {
            i = enumC190538yA.cardWithShadowWidthDp;
            i2 = enumC190538yA.cardWithShadowHeightDp;
        } else {
            i = enumC190538yA.cardWidthDp;
            i2 = enumC190538yA.cardHeightDp;
        }
        C190468y2 c190468y2 = this.A02;
        float f = ((enumC190538yA.stackWidthDp - i) / 2.0f) + c190468y2.A01;
        float f2 = c190468y2.A02;
        if (z) {
            f2 -= 4.0f;
        }
        int iA022 = 0;
        Object objA01 = C188018sx.A01(c479229a, this, new Object[]{c190438xx.A0D, Boolean.valueOf(z)}, 47);
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(i);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(i2);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits2);
        float f3 = c190468y2.A00;
        Integer num3 = C0RG.A01;
        C29X c29xA003 = C61682qx.A00(AbstractC165637oT.A0O(AbstractC165637oT.A0N(c29xA002, AbstractC165607oQ.A0q(num3, f3, 2), num, objA01, 2), num2, f, 1), C0RG.A0N, 1, Double.doubleToRawLongBits(f2));
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num4 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(c29xA003, num4, c2gd, 1), C0RG.A1G, C187128rE.A00(this, c479229a, 40), 2);
        C1287664v c1287664vA01 = c190438xx.A03;
        if (c1287664vA01 == null) {
            c1287664vA01 = new C1287564u(c479229a.A06).A01();
        }
        C29X c29xA012 = C61692qy.A01(C61692qy.A01(c29xA01, num3, c1287664vA01, 1), C0RG.A0D, "shared_stack_card_component", 2);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = c190438xx.A0I;
        if (str != null) {
            String str2 = this.A0C;
            String str3 = this.A0D;
            if (this.A0F) {
                iA02 = AbstractC165617oR.A02(c2h4A0V, jDoubleToRawLongBits);
                iA022 = AbstractC165617oR.A02(c2h4A0V, jDoubleToRawLongBits2);
            } else {
                iA02 = 0;
            }
            InterfaceC90084Ig interfaceC90084Ig = this.A07;
            c2h4A0V.A00(new C190478y3(this.A04, this.A05, this.A06, interfaceC90084Ig, this.A08, c190438xx, enumC190538yA, this.A09, this.A0A, this.A0B, str, str2, str3, c190438xx.A0P, this.A0E, iA02, iA022, this.A0G));
        }
        List list = c190438xx.A0O;
        if (!list.isEmpty()) {
            C29X c29xA0O = AbstractC165637oT.A0O(AbstractC165637oT.A0O(null, num, enumC190538yA.cardWidthDp, 0), num2, enumC190538yA.cardHeightDp, 0);
            C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, AbstractC12100Xa.A18(list));
            c62o.setCornerRadius(AbstractC165637oT.A05(c2h4A0V, enumC190538yA.cornerRadiusDp));
            c2h4A0V.A00(C2H5.A0Q(c2h4A0V.A00, AbstractC165637oT.A0N(c29xA0O, AbstractC165607oQ.A0t(num, c62o, 2), num4, c2gd, 1)));
        }
        if (c190438xx.A0R) {
            c2h4A0V.A00(A05(fbUserSessionA0G, c2h4A0V));
        }
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA012);
    }
}
