package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bgw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24509Bgw extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public UBW A02;
    public MigColorScheme A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, this.A03);
        String strA08 = AbstractC480029j.A08(c479229a, 2132034424);
        UBW ubw = this.A02;
        C24750yX.A0G(ubw, 0);
        DBB.A06(dbbA00, ubw, "", strA08, this.A04);
        Context contextA00 = C41681s6.A00(c41681s6);
        EFW efwA0p = AbstractC165627oS.A0p();
        AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA00, this.A00, this.A03, efwA0p);
        C0DK c0dkA0H = AbstractC165637oT.A0H(contextA00);
        c0dkA0H.A02(2132034260);
        dbbA00.A0L(AbstractC22359AkK.A0D(c0dkA0H, abstractC30254EFdA0h, "%1$s", C18N.A0t(contextA00, 2132034277)));
        return dbbA00.A0A();
    }
}
