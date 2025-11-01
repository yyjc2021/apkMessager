package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EvS */
/* loaded from: classes7.dex */
public final class C31901EvS extends C1H4 {
    public FbUserSession A00;
    public C41681s6 A01;
    public HNJ A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c2h4A00.A00);
        c22957AuUA05.A0K();
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Context context = this.A01.A0C;
        G2Q g2q = (G2Q) AbstractC165607oQ.A13(context, 98747);
        FbUserSession fbUserSession = this.A00;
        HNJ hnj = this.A02;
        C24750yX.A0H(fbUserSession, 0, hnj);
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        G2Q.A00(context, fbUserSession, g2q, hnj, builderA0x2, "AutomationTools", 2132026079);
        G2Q.A00(context, fbUserSession, g2q, hnj, builderA0x2, C18M.A00(274), 2132026084);
        G2Q.A00(context, fbUserSession, g2q, hnj, builderA0x2, C18M.A00(277), 2132019558);
        G2Q.A00(context, fbUserSession, g2q, hnj, builderA0x2, C18M.A00(269), 2132018118);
        builderA0x.addAll(C1C4.A01(builderA0x2));
        C22957AuU.A07(c22957AuUA05, builderA0x);
        c22957AuUA05.A0D();
        return AbstractC165617oR.A0H(c22957AuUA05.A01, c41681s6A0N, c2h4A00);
    }
}
