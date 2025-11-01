package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bfr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24442Bfr extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public String A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1b = AbstractC93754aD.A1b(C2Y9.A00(C53582a8.class), new C53582a8(3286609771391238L));
        C29Y c29y = C29X.A02;
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA0G), 0, jA0G);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0f = AbstractC22362AkN.A0f(c29xA0K, C0RG.A00, migColorScheme.Az7());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C22765ArH c22765ArHA05 = C22766ArI.A05(c2h4A0V.A00);
        c22765ArHA05.A2T(this.A03);
        c22765ArHA05.A2R(migColorScheme);
        c22765ArHA05.A2Q(this.A00);
        c22765ArHA05.A0J();
        return AbstractC22352AkD.A0V(AbstractC165617oR.A0J(c22765ArHA05.A2N(), c41681s6, c2h4A0V, c29xA0f), null, c03rArrA1b);
    }
}
