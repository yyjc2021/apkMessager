package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.ArrayList;

/* renamed from: X.8eN */
/* loaded from: classes5.dex */
public final class C180538eN extends C1H4 {
    public final FbUserSession A00;
    public final C29X A01;
    public final MigColorScheme A02;
    public final ThreadThemeInfo A03;
    public final CharSequence A04;

    public C180538eN(FbUserSession fbUserSession, C29X c29x, MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo, CharSequence charSequence) {
        C24750yX.A0G(migColorScheme, 3);
        this.A00 = fbUserSession;
        this.A04 = charSequence;
        this.A02 = migColorScheme;
        this.A03 = threadThemeInfo;
        this.A01 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iCsG;
        C24750yX.A0G(c479229a, 0);
        CharSequence charSequence = this.A04;
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        C272118f.A01(16710);
        AbstractC272018e.A05(67372);
        ThreadThemeInfo threadThemeInfo = this.A03;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(migColorScheme, 1);
        if (threadThemeInfo == null || (iCsG = threadThemeInfo.A0N) == 0) {
            iCsG = migColorScheme.CsG(C29V.A0B);
        }
        C29Y c29y = C29X.A02;
        C29X c29xA00 = new C29X(null, new C61672qw(C0RG.A0C, 1.0f, 1)).A00(this.A01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C2HE c2heA05 = C2H9.A05(c2h4.A00, 0);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2o(C29T.A04);
        c2heA05.A2n(new C2O6(iCsG, iCsG));
        c2heA05.A2g(1);
        c2heA05.A2q(charSequence);
        c2heA05.A2v(true);
        c2h4.A00(c2heA05.A2N());
        return C2H5.A0g(c41681s6, c2h4, c29xA00, null, null, null, null, null, false);
    }
}
