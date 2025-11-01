package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Kt */
/* loaded from: classes5.dex */
public final class C195729Kt extends C1H4 {
    public FbUserSession A00;
    public C27288Cs2 A01;
    public MigColorScheme A02;
    public List A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        for (C21054A0g c21054A0g : this.A03) {
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A02;
            C27288Cs2 c27288Cs2 = this.A01;
            C18Q.A0J(1, fbUserSession, c21054A0g, migColorScheme, c27288Cs2);
            C195719Ks c195719Ks = new C195719Ks();
            c195719Ks.A00 = fbUserSession;
            c195719Ks.A01 = c21054A0g;
            c195719Ks.A03 = migColorScheme;
            c195719Ks.A02 = c27288Cs2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c195719Ks);
        }
        return C2H5.A03(c41681s6A0I, c2h4A0V);
    }
}
