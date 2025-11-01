package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.8tZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8tZ extends C1H4 {
    public final C4H5 A00;
    public final InterfaceC164647mX A01;
    public final FbUserSession A02;
    public final MigColorScheme A03;

    public C8tZ(FbUserSession fbUserSession, MigColorScheme migColorScheme, C4H5 c4h5, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 3);
        this.A02 = fbUserSession;
        this.A00 = c4h5;
        this.A01 = interfaceC164647mX;
        this.A03 = migColorScheme;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        View.OnClickListener onClickListener = (View.OnClickListener) C2J4.A00(c479229a, new C187108rC(this, 1), new Object[]{this.A00, this.A01});
        FbUserSession fbUserSession = this.A02;
        EnumC34141dR enumC34141dR = EnumC34141dR.A2L;
        C2JK c2jk = C2JK.SIZE_36;
        MigColorScheme migColorScheme = this.A03;
        C29Y c29y = C29X.A02;
        return new C83C(onClickListener, fbUserSession, enumC34141dR, c2jk, C61682qx.A00(C61672qw.A00(AbstractC165637oT.A0U(null, "", 0), C0RG.A0C, 0.0f, 1), C0RG.A0D, 0, 9221401712017801224L), migColorScheme, "");
    }
}
