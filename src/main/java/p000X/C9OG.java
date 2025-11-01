package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.9OG */
/* loaded from: classes5.dex */
public final class C9OG extends C1H4 {
    public final FbUserSession A00;
    public final EnumC190538yA A01;
    public final String A02;
    public final String A03;
    public final List A04;
    public final MigColorScheme A05;
    public final boolean A06;

    public C9OG(FbUserSession fbUserSession, MigColorScheme migColorScheme, EnumC190538yA enumC190538yA, String str, String str2, List list, boolean z) {
        C18Q.A0J(1, fbUserSession, migColorScheme, list, str);
        this.A00 = fbUserSession;
        this.A05 = migColorScheme;
        this.A04 = list;
        this.A02 = str;
        this.A01 = enumC190538yA;
        this.A06 = z;
        this.A03 = str2;
    }

    private final C190438xx A05(InterfaceC881248q interfaceC881248q, String str, String str2, String str3, boolean z) {
        C1287664v c1287664vA01;
        List listA1F = AbstractC16250gj.A1F(C18P.A0Y().A06());
        EnumC190538yA enumC190538yA = this.A01;
        if (enumC190538yA.hasDefaultBorder && (str2 == null || str2.length() == 0)) {
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            C24750yX.A0G(c41681s6AgU, 0);
            C1287564u c1287564u = new C1287564u(c41681s6AgU);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
            c1287564u.A08(anonymousClass277, this.A05.Ap4());
            c1287564u.A07(anonymousClass277, 1.0f);
            c1287564u.A0C(new float[]{10.0f, 10.0f});
            c1287564u.A02(6.0f);
            c1287664vA01 = c1287564u.A01();
        } else {
            c1287664vA01 = null;
        }
        int iAeB = z ? this.A05.AeB() : enumC190538yA.hasDefaultBorder ? this.A05.Ap2() : 0;
        return new C190438xx(c1287664vA01, null, null, null, null, null, EnumC190568yD.A03, C28u.CENTER, z ? EnumC49622Gn.SPACE_EVENLY : EnumC49622Gn.SPACE_BETWEEN, false, Integer.valueOf(iAeB), null, null, str, str2, str3, null, interfaceC881248q.AgU().A0P(2132017799), null, "", listA1F, C17700kr.A00, null, 15.0f, 3, 0, AnonymousClass001.A1S(str3), this.A06, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0033  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A05;
        C273418w c273418wA01 = C273318u.A01(AbstractC480329m.A00(c479229a), 68195);
        EnumC190538yA enumC190538yA = this.A01;
        int i = 0;
        if (enumC190538yA == EnumC190538yA.A02) {
            AbstractC165617oR.A19(c273418wA01, fbUserSession, 0);
            z = C18N.A1X(C1CO.A08(), 2342163821059261286L);
        }
        int i2 = enumC190538yA.maxCard;
        int i3 = i2;
        if (z) {
            i3 = i2 - 1;
        }
        C09H c09h = new C09H(i2);
        if (z) {
            c09h.add(A05(c479229a, AbstractC10760Rg.A0Z(this.A02, "_0"), null, this.A03, true));
        }
        for (Object obj : AbstractC12100Xa.A0p(this.A04, i3)) {
            int i4 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            c09h.add(A05(c479229a, AbstractC10760Rg.A0P(this.A02, '_', i), obj.toString(), null, false));
            i = i4;
        }
        return new C8y0(fbUserSession, new BTI(enumC190538yA, AbstractC16950jO.A1P(c09h)), migColorScheme, new C21376AKc(), null, null, null, null, null, null, null, null, null, C190578yE.A00, null, false, false);
    }
}
