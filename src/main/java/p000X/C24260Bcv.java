package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bcv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24260Bcv extends C1H4 {
    public FbUserSession A00;
    public C27238CrC A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C27238CrC c27238CrC = this.A01;
        View.OnClickListener onClickListener = (View.OnClickListener) C2J4.A00(c479229a, new C22590Ao9(this, 40), new Object[]{c27238CrC});
        View.OnClickListener onClickListener2 = (View.OnClickListener) C2J4.A00(c479229a, new C22590Ao9(this, 41), new Object[]{c27238CrC});
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        CAZ cazA00 = CAZ.A00(COA.A0E, null);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132019945);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(onClickListener, onClickListener2, AbstractC480029j.A08(c2h4A0V, 2132019942), AbstractC480029j.A08(c2h4A0V, 2132019943), true), cazA00, AbstractC480029j.A08(c2h4A0V, 2132019944), null, strA08, null, true, true), null, migColorScheme, false), c41681s6, c2h4A0V, c29xA0d);
    }
}
