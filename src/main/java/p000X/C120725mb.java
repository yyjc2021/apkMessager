package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.List;

/* renamed from: X.5mb */
/* loaded from: classes4.dex */
public final class C120725mb extends C1H4 {
    public final int A00;
    public final C57162hE A01;
    public final C29X A02;
    public final EnumC44251wz A03;
    public final C120595mH A04;
    public final MigColorScheme A05;
    public final EnumC120715ma A06;
    public final E8T A07;
    public final List A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;

    public C120725mb(C57162hE c57162hE, C29X c29x, EnumC44251wz enumC44251wz, C120595mH c120595mH, MigColorScheme migColorScheme, EnumC120715ma enumC120715ma, E8T e8t, List list, int i, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(list, 1);
        C24750yX.A0G(migColorScheme, 2);
        this.A08 = list;
        this.A05 = migColorScheme;
        this.A00 = i;
        this.A06 = enumC120715ma;
        this.A03 = enumC44251wz;
        this.A09 = z;
        this.A01 = c57162hE;
        this.A07 = e8t;
        this.A02 = c29x;
        this.A04 = c120595mH;
        this.A0A = z2;
        this.A0B = z3;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C272118f.A01(67722);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324814755092390L)) {
            List list = this.A08;
            MigColorScheme migColorScheme = this.A05;
            int i = this.A00;
            EnumC120715ma enumC120715ma = this.A06;
            boolean z = this.A09;
            return new C120745md(this.A02, this.A03, this.A04, migColorScheme, enumC120715ma, this.A07, list, i, z, this.A0A, this.A0B);
        }
        BZY bzyA05 = C25498Bxa.A05(c479229a.A06);
        bzyA05.A2Q(this.A08);
        bzyA05.A2M(this.A09);
        bzyA05.A1m(this.A01);
        EnumC44251wz enumC44251wz = this.A03;
        C25498Bxa c25498Bxa = bzyA05.A01;
        c25498Bxa.A02 = enumC44251wz;
        c25498Bxa.A05 = this.A07;
        bzyA05.A2P(this.A05);
        c25498Bxa.A00 = this.A00;
        c25498Bxa.A04 = this.A06;
        AbstractC49322Fi.A00(bzyA05, this.A02);
        C25498Bxa c25498BxaA2N = bzyA05.A2N();
        C24750yX.A0C(c25498BxaA2N);
        return c25498BxaA2N;
    }
}
