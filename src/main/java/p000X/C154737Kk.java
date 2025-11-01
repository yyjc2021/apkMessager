package p000X;

import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.7Kk */
/* loaded from: classes4.dex */
public final class C154737Kk extends C1H4 {
    public FbUserSession A00;
    public C33946Fyf A01;
    public MigColorScheme A02;
    public String A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(new C29X(C61682qx.A00(C61682qx.A00(AbstractC93754aD.A0S(num, 100.0f, zA1b ? 1 : 0), C0RG.A06, zA1b ? 1 : 0, Double.doubleToRawLongBits(24.0d)), C0RG.A07, zA1b ? 1 : 0, Double.doubleToRawLongBits(18.0d)), new C80U(C0RG.A1O, C18O.A05(EnumC45451zD.A04))), C0RG.A05, ViewOutlineProvider.BOUNDS, 2);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA012 = C61692qy.A01(c29xA01, num, new C480229l(migColorScheme.AeB()), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA05.A2v(zA1b);
        boolean z = this.A04;
        int i = z ? 2132019074 : 2132019292;
        String str = this.A03;
        c2heA05.A2q(AbstractC480029j.A09(c2h4A00, str, i));
        c2heA05.A2b();
        c2heA05.A2V();
        c2heA05.A2Q();
        c2heA05.A2p(migColorScheme);
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA052.A2v(zA1b);
        c2heA052.A2q(AbstractC480029j.A09(c2h4A00, str, z ? 2132019073 : 2132019291));
        c2heA052.A2W();
        c2heA052.A2V();
        c2heA052.A2Q();
        c2heA052.A2p(migColorScheme);
        AbstractC93744aC.A1H(c2h4A00, c2heA052);
        C24068BZp c24068BZpA05 = C25458Bww.A05(c41681s62);
        c24068BZpA05.A2Q(this.A00);
        c24068BZpA05.A0q(100.0f);
        c24068BZpA05.A2T(AbstractC480029j.A08(c2h4A00, z ? 2132019075 : 2132019293));
        AbstractC93744aC.A1E(c24068BZpA05, EnumC45451zD.A05);
        c24068BZpA05.A1a(new C49332Fj(new ED7(12, c2h4A00, this)));
        c24068BZpA05.A2R(migColorScheme);
        c2h4A00.A00(c24068BZpA05.A2N());
        return C2H5.A0E(c41681s6, c2h4A00, c29xA012);
    }
}
