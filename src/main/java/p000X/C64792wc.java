package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;

/* renamed from: X.2wc */
/* loaded from: classes2.dex */
public final class C64792wc extends C1H4 {
    public final int A00;
    public final FbUserSession A01;
    public final C29X A02;
    public final C53292Zf A03;
    public final EnumC53302Zg A04;
    public final EnumC53342Zk A05;
    public final EnumC53342Zk A06;
    public final EnumC53392Zp A07;
    public final MigColorScheme A08;
    public final UserKey A09;
    public final InterfaceC76023eN A0A;

    public C64792wc(FbUserSession fbUserSession, C29X c29x, C53292Zf c53292Zf, EnumC53302Zg enumC53302Zg, EnumC53342Zk enumC53342Zk, EnumC53342Zk enumC53342Zk2, EnumC53392Zp enumC53392Zp, MigColorScheme migColorScheme, UserKey userKey, InterfaceC76023eN interfaceC76023eN, int i) {
        C24750yX.A0G(userKey, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(c53292Zf, 5);
        this.A09 = userKey;
        this.A08 = migColorScheme;
        this.A01 = fbUserSession;
        this.A03 = c53292Zf;
        this.A05 = enumC53342Zk;
        this.A07 = enumC53392Zp;
        this.A00 = i;
        this.A04 = enumC53302Zg;
        this.A0A = interfaceC76023eN;
        this.A06 = enumC53342Zk2;
        this.A02 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C53402Zq c53402ZqA05 = C53382Zo.A05(c479229a.A06);
        c53402ZqA05.A2P(this.A01);
        c53402ZqA05.A2S(this.A09);
        c53402ZqA05.A2R(this.A08);
        C53382Zo c53382Zo = c53402ZqA05.A01;
        c53382Zo.A0G = null;
        c53402ZqA05.A2Q(this.A03);
        c53382Zo.A07 = this.A05;
        c53382Zo.A09 = this.A07;
        c53382Zo.A00 = this.A00;
        c53382Zo.A06 = this.A04;
        c53382Zo.A04 = null;
        c53382Zo.A0F = null;
        c53382Zo.A0D = this.A0A;
        c53382Zo.A03 = null;
        c53382Zo.A02 = null;
        c53382Zo.A0C = null;
        c53382Zo.A08 = this.A06;
        c53382Zo.A0I = false;
        c53382Zo.A0H = false;
        AbstractC49322Fi.A00(c53402ZqA05, this.A02);
        return c53402ZqA05.A2N();
    }
}
