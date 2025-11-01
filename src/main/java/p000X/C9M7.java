package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9M7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9M7 extends C1H4 {
    public EnumC142696ls A00;
    public FbUserSession A01;
    public C29X A02;
    public MigColorScheme A03;
    public EnumC188648up A04;
    public CharSequence A05;
    public String A06;
    public String A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1732286x c1732286xA05 = C1732186w.A05(c479229a.A06);
        c1732286xA05.A2P(this.A01);
        c1732286xA05.A2Q(this.A03);
        c1732286xA05.A2S(this.A06);
        c1732286xA05.A2R(this.A05);
        EnumC142696ls enumC142696ls = this.A00;
        C1732186w c1732186w = c1732286xA05.A01;
        c1732186w.A00 = enumC142696ls;
        c1732186w.A06 = this.A07;
        c1732186w.A03 = this.A04;
        c1732186w.A08 = false;
        c1732186w.A07 = false;
        AbstractC49322Fi.A00(c1732286xA05, this.A02);
        return c1732286xA05.A2N();
    }
}
