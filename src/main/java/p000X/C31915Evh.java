package p000X;

import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Evh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31915Evh extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public S2B A02;
    public MigColorScheme A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String strA08 = AbstractC480029j.A08(c479229a, 2132032792);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C80U.A00(AbstractC165607oQ.A0d(null, new C61672qw(C0RG.A0C, 0.0f, 1)), C0RG.A1O, C18O.A05(EnumC45451zD.A04)), C0RG.A05, ViewOutlineProvider.BOUNDS, 2);
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA0Q = AbstractC165637oT.A0Q(c29xA01, C0RG.A00, migColorScheme.BHB(), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        boolean z = this.A04;
        return AbstractC165607oQ.A0Y(new C25098BqR(null, C29V.A0B, this.A02, EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A00, this.A00), null, null, strA08, z), c41681s6, c2h4A00, c29xA0Q);
    }
}
