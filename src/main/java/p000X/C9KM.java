package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9KM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KM extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(AbstractC93754aD.A0S(num, 100.0f, zA1b ? 1 : 0), num, C28u.CENTER, 1), C0RG.A0A, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A05));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (C194889Hd c194889Hd : this.A02) {
            FbUserSession fbUserSession = this.A00;
            EnumC34141dR enumC34141dR = (EnumC34141dR) c194889Hd.A04;
            int i = c194889Hd.A01;
            int i2 = c194889Hd.A00;
            View.OnClickListener onClickListener = (View.OnClickListener) c194889Hd.A03;
            MigColorScheme migColorScheme = this.A01;
            C24750yX.A0H(fbUserSession, 1, enumC34141dR);
            AbstractC93754aD.A1M(migColorScheme, onClickListener);
            C195819Lc c195819Lc = new C195819Lc();
            c195819Lc.A03 = fbUserSession;
            c195819Lc.A04 = enumC34141dR;
            c195819Lc.A01 = i;
            c195819Lc.A00 = i2;
            c195819Lc.A05 = migColorScheme;
            c195819Lc.A02 = onClickListener;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c195819Lc);
        }
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA00);
    }
}
