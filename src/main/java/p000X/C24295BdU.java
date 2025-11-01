package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BdU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24295BdU extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String strA08 = AbstractC480029j.A08(c479229a, 2132025915);
        String strA082 = AbstractC480029j.A08(c479229a, 2132025914);
        MigColorScheme migColorScheme = this.A02;
        CAZ cazA00 = CAZ.A00(COA.A0I, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2t;
        String strA083 = AbstractC480029j.A08(c479229a, 2132025912);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        return new C25014Bp5(null, CJ9.A03, new BW5(new BT7(this.A00, null, AbstractC480029j.A08(c479229a, 2132025911), null), cazA00, strA082, null, strA08, AbstractC22355AkG.A0w(BSR.A00(enumC34131dQ, c29v, c29t, strA083), BSR.A00(EnumC34131dQ.A28, c29v, c29t, AbstractC480029j.A08(c479229a, 2132025913))), true, true), null, migColorScheme, false);
    }
}
