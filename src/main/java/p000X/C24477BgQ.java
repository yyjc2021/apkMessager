package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BgQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24477BgQ extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public C27268Crg A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
        boolean z = false;
        String strA02 = C56642gE.A02(this.A00, 0);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        Drawable drawableAld = interfaceC77103i2A0x.Ald(AbstractC22353AkE.A08(context), strA02, context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190015));
        if (drawableAld == null) {
            return null;
        }
        int i = this.A02;
        if (i != -1 && this.A01 != i) {
            z = true;
        }
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableAld, c41681s6, 0);
        c49312FhA0g.A1K(C01882._name_removed__res_0x7f190015);
        c49312FhA0g.A1A(C01882._name_removed__res_0x7f190015);
        c49312FhA0g.A2L(strA02);
        c49312FhA0g.A0U(z ? 0.3f : 1.0f);
        AbstractC165617oR.A1L(c49312FhA0g, new C29971E3m(8, c479229a, this));
        return c49312FhA0g.A2N();
    }
}
