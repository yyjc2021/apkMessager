package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.7Kn */
/* loaded from: classes4.dex */
public final class C154767Kn extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public Cn9 A03;
    public MigColorScheme A04;
    public ImmutableList A05;
    public CharSequence A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C93994ad c93994adA05 = C93974ab.A05(c41681s6);
        c93994adA05.A2P(this.A02);
        c93994adA05.A01.A0G = false;
        c93994adA05.A2E(true);
        MigColorScheme migColorScheme = this.A04;
        c93994adA05.A2R(migColorScheme);
        c93994adA05.A2W(this.A07);
        CharSequence charSequence = this.A06;
        int i = this.A00;
        int i2 = this.A01;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2v(false);
        c2heA05.A2c();
        c2heA05.A2U();
        c2heA05.A2q(charSequence);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2g(1);
        c2heA05.A2R();
        c2heA05.A1a(new C49332Fj(new C22538AnI(32, c2h4A00, this)));
        c2heA05.A0u(EnumC45451zD.A04.A00());
        c2heA05.A0s(-1.0f);
        c2heA05.A0J();
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s62, 0);
        c2heA052.A2v(false);
        int i3 = i + 1;
        if (i2 == 0) {
            i3 = 0;
        }
        c2heA052.A2q(AbstractC10760Rg.A0A('/', i3, i2));
        c2heA052.A2c();
        c2heA052.A2V();
        c2heA052.A2L(AbstractC480029j.A0A(c2h4A00, AnonymousClass001.A1a(Integer.valueOf(i3), i2), 2132026047));
        c2heA052.A2I(true);
        c2heA052.A2p(migColorScheme);
        c2heA052.A0L();
        c2heA052.A0t(EnumC45451zD.A05.A00());
        AbstractC93744aC.A1H(c2h4A00, c2heA052);
        c93994adA05.A2Q(C2H5.A0V(c41681s6, c2h4A00));
        c93994adA05.A2S(EnumC34121dP.A02);
        c93994adA05.A2T(new C28260DSg(this, 37));
        c93994adA05.A2V(this.A05);
        return c93994adA05.A2N();
    }
}
