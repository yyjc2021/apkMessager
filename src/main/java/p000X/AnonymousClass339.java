package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.339, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass339 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61672qw(C0RG.A01, 1.0f, 1));
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29x, num, 0.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(C61682qx.A00(c29xA00, num, 0, Double.doubleToRawLongBits(C18N.A0F(c41681s6.A0C).getConfiguration().screenHeightDp * 0.8f)), C0RG.A06, 0, C18O.A05(EnumC45451zD.A08)), C0RG.A07, 0, C18O.A05(EnumC45451zD.A05));
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2q(AbstractC480029j.A08(c2h4A00, 2132030476));
        c2heA05.A2d();
        c2heA05.A2V();
        c2heA05.A2S();
        MigColorScheme migColorScheme = this.A01;
        c2heA05.A2p(migColorScheme);
        c2heA05.A0r(r8.A00());
        c2h4A00.A00(c2heA05.A2N());
        C2HE c2heA052 = C2H9.A05(c41681s62, 0);
        c2heA052.A2q(AbstractC480029j.A08(c2h4A00, 2132030475));
        c2heA052.A2Z();
        c2heA052.A2V();
        c2heA052.A2S();
        c2heA052.A2p(migColorScheme);
        c2h4A00.A00(c2heA052.A2N());
        return C2H5.A0B(c41681s6, c2h4A00, c29xA002);
    }
}
