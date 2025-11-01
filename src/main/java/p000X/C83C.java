package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.83C */
/* loaded from: classes5.dex */
public final class C83C extends C1H4 {
    public final View.OnClickListener A00;
    public final FbUserSession A01;
    public final EnumC34141dR A02;
    public final C2JK A03;
    public final C29X A04;
    public final MigColorScheme A05;
    public final CharSequence A06;

    public C83C(View.OnClickListener onClickListener, FbUserSession fbUserSession, EnumC34141dR enumC34141dR, C2JK c2jk, C29X c29x, MigColorScheme migColorScheme, CharSequence charSequence) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(onClickListener, 6);
        this.A01 = fbUserSession;
        this.A05 = migColorScheme;
        this.A02 = enumC34141dR;
        this.A03 = c2jk;
        this.A06 = charSequence;
        this.A00 = onClickListener;
        this.A04 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A05;
        EnumC34141dR enumC34141dR = this.A02;
        C2JK c2jk = this.A03;
        CharSequence charSequence = this.A06;
        C29X c29x = this.A04;
        return new C79043ls(enumC34141dR, c2jk, new C49332Fj(new C186668qQ(31, c479229a, this)), null, c29x, null, null, EnumC45781zm.A0J, EnumC79033lr.A02, null, migColorScheme, charSequence, true);
    }
}
