package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.96q */
/* loaded from: classes5.dex */
public final class C1926796q extends C1H4 {
    public final C89744Gn A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;

    public C1926796q(FbUserSession fbUserSession, C89744Gn c89744Gn, MigColorScheme migColorScheme) {
        this.A01 = fbUserSession;
        this.A02 = migColorScheme;
        this.A00 = c89744Gn;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String strA08 = AbstractC480029j.A08(c479229a, 2132033016);
        FbUserSession fbUserSession = this.A01;
        EnumC34141dR enumC34141dR = EnumC34141dR.A3U;
        C2JK c2jk = C2JK.SIZE_32;
        MigColorScheme migColorScheme = this.A02;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(AbstractC120875mq.A00(AbstractC165637oT.A0U(null, AbstractC480029j.A08(c479229a, 2132033016), 0), 1.0f), C0RG.A08, 0, AbstractC165617oR.A03());
        long jA0G = AbstractC165627oS.A0G();
        Integer num = C0RG.A1G;
        return new C83C(C8V6.A00, fbUserSession, enumC34141dR, c2jk, AbstractC165637oT.A0T(C80U.A00(c29xA00, num, jA0G), num, new C22404Al4(this, 47)), migColorScheme, strA08);
    }
}
