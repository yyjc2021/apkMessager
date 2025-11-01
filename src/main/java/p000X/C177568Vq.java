package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;

/* renamed from: X.8Vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177568Vq extends C1H4 {
    public static final C53292Zf A04 = new C53292Zf(0.0f, 0.0f, 4.0f, 16.0f, 0.0f, 0, 16, 11, 11, 16);
    public final FbUserSession A00;
    public final C29X A01;
    public final InterfaceC187048r6 A02;
    public final UserKey A03;

    public C177568Vq(FbUserSession fbUserSession, C29X c29x, InterfaceC187048r6 interfaceC187048r6, UserKey userKey) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(userKey, 3);
        C24750yX.A0G(interfaceC187048r6, 4);
        this.A00 = fbUserSession;
        this.A01 = c29x;
        this.A03 = userKey;
        this.A02 = interfaceC187048r6;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C53402Zq c53402ZqA05 = C53382Zo.A05(c479229a.A06);
        c53402ZqA05.A2P(this.A00);
        AbstractC49322Fi.A00(c53402ZqA05, this.A01);
        c53402ZqA05.A0Z(1.0f);
        c53402ZqA05.A2S(this.A03);
        c53402ZqA05.A2Q(A04);
        c53402ZqA05.A01.A07 = EnumC53342Zk.A0G;
        c53402ZqA05.A2R(this.A02.B0P());
        return c53402ZqA05.A2N();
    }
}
