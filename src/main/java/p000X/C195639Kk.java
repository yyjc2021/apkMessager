package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195639Kk extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public C190438xx A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2H9 c2h9A2N;
        C24750yX.A0G(c479229a, 0);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(AbstractC165637oT.A0V(C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A01, 100.0f, 0), C0RG.A00, 100.0f, 0);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0K = AbstractC165637oT.A0K(c29xA00, AbstractC165607oQ.A0s(C0RG.A08, 0, jA0G), 0, AbstractC165617oR.A06());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A02.A0M;
        if (str == null) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
            c2heA0p.A2q(str);
            c2heA0p.A2L(str);
            c2heA0p.A2p(this.A01);
            c2heA0p.A2Y();
            c2heA0p.A2T();
            c2heA0p.A2O(Layout.Alignment.ALIGN_NORMAL);
            c2heA0p.A2g(3);
            c2heA0p.A2R();
            c2h9A2N = c2heA0p.A2N();
        }
        c2h4A0V.A00(c2h9A2N);
        return C2H5.A0N(c41681s6, c2h4A0V, c29xA0K, enumC49622Gn);
    }
}
