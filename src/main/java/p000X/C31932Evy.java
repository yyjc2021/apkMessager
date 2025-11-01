package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Evy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31932Evy extends C1H4 {
    public Layout.Alignment A00;
    public FbUserSession A01;
    public EnumC34131dQ A02;
    public MigColorScheme A03;
    public String A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA00;
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C2GF c2gfA0C = null;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, Double.doubleToRawLongBits(20.0d)), 0, AbstractC165627oS.A0B());
        boolean z = this.A05;
        if (z) {
            iA00 = 0;
        } else {
            MigColorScheme migColorScheme = this.A03;
            iA00 = AbstractC53852aZ.A00(migColorScheme, migColorScheme.Ab7());
        }
        C29X c29xA0T = AbstractC165637oT.A0T(c29xA0L, C0RG.A00, new C480229l(iA00));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        EnumC34131dQ enumC34131dQ = this.A02;
        if (enumC34131dQ != null) {
            MigColorScheme migColorScheme2 = this.A03;
            C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
            C2GG c2ggA05 = C2GF.A05(c2h4A00.A00);
            c2ggA05.A2T(AbstractC22356AkH.A09(enumC34131dQ, c45761zk, migColorScheme2));
            c2ggA05.A0p(20.0f);
            c2ggA05.A0a(20.0f);
            c2ggA05.A1s(AnonymousClass277.RIGHT, 4.0f);
            if (z) {
                c2ggA05.A2P(AbstractC53852aZ.A00(migColorScheme2, migColorScheme2.BCT()));
            }
            c2gfA0C = AbstractC165617oR.A0C(c2ggA05);
        }
        c2h4A00.A00(c2gfA0C);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c2h4A00.A00, false);
        c2heA0o.A2q(this.A04);
        c2heA0o.A0Y(1.0f);
        c2heA0o.A2O(this.A00);
        c2heA0o.A2W();
        c2heA0o.A2n(z ? C29V.A0B : C29V.A09);
        c2heA0o.A0s(1.0f);
        AbstractC22358AkJ.A1H(c2h4A00, this.A03, c2heA0o);
        return C2H5.A0Y(c41681s6, c2h4A00, c29xA0T);
    }
}
