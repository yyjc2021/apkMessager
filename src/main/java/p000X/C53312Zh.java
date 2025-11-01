package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.2Zh */
/* loaded from: classes2.dex */
public final class C53312Zh extends C1H4 {
    public final FbUserSession A00;
    public final C29X A01;
    public final C53292Zf A02;
    public final EnumC53302Zg A03;
    public final EnumC53302Zg A04;
    public final MigColorScheme A05;
    public final InterfaceC78183kB A06;
    public final CharSequence A07;
    public final String A08;
    public final String A09;

    public C53312Zh(FbUserSession fbUserSession, C29X c29x, C53292Zf c53292Zf, EnumC53302Zg enumC53302Zg, EnumC53302Zg enumC53302Zg2, MigColorScheme migColorScheme, InterfaceC78183kB interfaceC78183kB, CharSequence charSequence, String str, String str2) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c53292Zf, 2);
        C24750yX.A0G(migColorScheme, 4);
        this.A00 = fbUserSession;
        this.A02 = c53292Zf;
        this.A06 = interfaceC78183kB;
        this.A05 = migColorScheme;
        this.A09 = str;
        this.A08 = str2;
        this.A04 = enumC53302Zg;
        this.A03 = enumC53302Zg2;
        this.A01 = c29x;
        this.A07 = charSequence;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C53332Zj c53332ZjA05 = C53322Zi.A05(c479229a.A06);
        c53332ZjA05.A2P(this.A00);
        c53332ZjA05.A2Q(this.A02);
        c53332ZjA05.A2S(this.A06);
        c53332ZjA05.A2R(this.A05);
        C53322Zi c53322Zi = c53332ZjA05.A01;
        c53322Zi.A04 = null;
        c53322Zi.A00 = 0;
        c53322Zi.A0C = this.A09;
        c53322Zi.A02 = null;
        c53322Zi.A0B = this.A08;
        c53322Zi.A03 = null;
        c53322Zi.A07 = this.A04;
        c53322Zi.A06 = this.A03;
        c53322Zi.A0A = this.A07;
        c53322Zi.A0D = false;
        AbstractC49322Fi.A00(c53332ZjA05, this.A01);
        return c53332ZjA05.A2N();
    }
}
