package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8y0 */
/* loaded from: classes5.dex */
public final class C8y0 extends C1H4 {
    public final BTI A00;
    public final MigColorScheme A01;
    public final InterfaceC22044Aeg A02;
    public final InterfaceC22180Ah9 A03;
    public final InterfaceC22045Aeh A04;
    public final InterfaceC90084Ig A05;
    public final InterfaceC22189AhI A06;
    public final C1727985d A07;
    public final InterfaceC22192AhL A08;
    public final Long A09;
    public final String A0A;
    public final String A0B;
    public final Function0 A0C;
    public final C08Q A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final FbUserSession A0G;

    public C8y0(FbUserSession fbUserSession, BTI bti, MigColorScheme migColorScheme, InterfaceC22044Aeg interfaceC22044Aeg, InterfaceC22180Ah9 interfaceC22180Ah9, InterfaceC22045Aeh interfaceC22045Aeh, InterfaceC90084Ig interfaceC90084Ig, InterfaceC22189AhI interfaceC22189AhI, C1727985d c1727985d, InterfaceC22192AhL interfaceC22192AhL, Long l, String str, String str2, Function0 function0, C08Q c08q, boolean z, boolean z2) {
        C18P.A1I(fbUserSession, migColorScheme);
        C24750yX.A0G(interfaceC22044Aeg, 8);
        this.A0G = fbUserSession;
        this.A01 = migColorScheme;
        this.A00 = bti;
        this.A0A = str;
        this.A0B = str2;
        this.A0E = z;
        this.A05 = interfaceC90084Ig;
        this.A02 = interfaceC22044Aeg;
        this.A06 = interfaceC22189AhI;
        this.A0F = z2;
        this.A0D = c08q;
        this.A03 = interfaceC22180Ah9;
        this.A04 = interfaceC22045Aeh;
        this.A0C = function0;
        this.A07 = c1727985d;
        this.A08 = interfaceC22192AhL;
        this.A09 = l;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float[] fArr;
        EnumC190538yA enumC190538yA;
        C24750yX.A0G(c479229a, 0);
        BTI bti = this.A00;
        List list = (List) bti.A00;
        if (list.isEmpty()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (list.size() > 4) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        float[] fArr2 = {0.0f, -22.0f, 22.0f, 2.0f};
        ArrayList arrayListA0u = AnonymousClass001.A0u(4);
        int i = 0;
        do {
            arrayListA0u.add(Float.valueOf(fArr2[i] * ((EnumC190538yA) bti.A01).offsetPercentage));
            i++;
        } while (i < 4);
        int size = list.size();
        if (size == 1) {
            fArr = new float[]{6.0f};
        } else if (size == 2) {
            fArr = new float[]{16.0f, 6.0f};
        } else if (size == 3) {
            fArr = new float[]{28.0f, 18.0f, 6.0f};
        } else {
            if (size != 4) {
                throw AnonymousClass001.A0P("Invalid stack size");
            }
            fArr = new float[]{36.0f, 26.0f, 14.0f, 6.0f};
        }
        int length = fArr.length;
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(length);
        int i2 = 0;
        do {
            float f = fArr[i2];
            enumC190538yA = (EnumC190538yA) bti.A01;
            arrayListA0u2.add(Float.valueOf(f * enumC190538yA.offsetPercentage));
            i2++;
        } while (i2 < length);
        float f2 = enumC190538yA.cardHeightDp;
        Float fA0L = AbstractC12100Xa.A0L(arrayListA0u2);
        if (fA0L == null) {
            throw AnonymousClass001.A0O();
        }
        float fFloatValue = f2 + fA0L.floatValue();
        float f3 = enumC190538yA.cardRotationDeg;
        float f4 = -f3;
        float[] fArr3 = {0.0f, f4, f3, f4};
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(enumC190538yA.stackWidthDp);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(fFloatValue);
        Integer num2 = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(AbstractC165627oS.A0Y(C61682qx.A00(C61682qx.A00(C61692qy.A01(C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits2), num, C28u.CENTER, 1), C0RG.A0A, 0, AbstractC165617oR.A03()), C0RG.A0D, 0, Double.doubleToRawLongBits(enumC190538yA.xmaBottomMarginDp)), num2, new C36872Heh(this, 5)), C0RG.A0j, Integer.valueOf(EnumC49692Gu.A04.asInt), 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (int iMin = Math.min(AnonymousClass001.A05(list), 3); -1 < iMin; iMin--) {
            C190438xx c190438xx = (C190438xx) list.get(iMin);
            String str = c190438xx.A0K;
            C190468y2 c190468y2 = new C190468y2(fArr3[iMin], ((Number) arrayListA0u.get(iMin)).floatValue(), ((Number) arrayListA0u2.get(iMin)).floatValue(), 2);
            MigColorScheme migColorScheme = this.A01;
            String str2 = this.A0A;
            String str3 = this.A0B;
            boolean z = this.A0E;
            C8y1 c8y1 = new C8y1(c190468y2, migColorScheme, this.A02, this.A03, this.A04, this.A05, this.A06, c190438xx, enumC190538yA, this.A07, this.A08, this.A09, str2, str3, this.A0D, z, this.A0F);
            AbstractC138016dJ.A01(c8y1, str);
            c2h4A0V.A00(c8y1);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
