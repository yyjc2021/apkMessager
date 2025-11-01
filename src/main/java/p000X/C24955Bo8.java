package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bo8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24955Bo8 extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public C29X A02;
    public MigColorScheme A03;

    public C24955Bo8(FbUserSession fbUserSession, C89744Gn c89744Gn, C29X c29x, MigColorScheme migColorScheme) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A00 = fbUserSession;
        this.A03 = migColorScheme;
        this.A01 = c89744Gn;
        this.A02 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC34141dR enumC34141dR = EnumC34141dR.A2n;
        C2JK c2jk = C2JK.SIZE_36;
        MigColorScheme migColorScheme = this.A03;
        String strA08 = AbstractC480029j.A08(c479229a, 2132031403);
        return new C79043ls(enumC34141dR, c2jk, this.A01, null, this.A02, null, null, EnumC45781zm.A0J, EnumC79033lr.A02, null, migColorScheme, strA08, true);
    }
}
