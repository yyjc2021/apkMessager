package p000X;

import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9LZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LZ extends C1H4 {
    public FbUserSession A00;
    public S2B A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB())));
        long jA05 = C18O.A05(EnumC45451zD.A04);
        ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BOUNDS;
        C24750yX.A0D(viewOutlineProvider);
        C29X c29xA0d2 = AbstractC165607oQ.A0d(c29xA0d, new KA0(viewOutlineProvider, -16777216, -16777216, jA05));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A04;
        String str2 = this.A03;
        boolean z = this.A05;
        return AbstractC165607oQ.A0Y(new C25098BqR(null, C29V.A0B, this.A01, EnumC94054aj.A02, migColorScheme, str, "", null, str2, z), c41681s6, c2h4A0V, c29xA0d2);
    }
}
