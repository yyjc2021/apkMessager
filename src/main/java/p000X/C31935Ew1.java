package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ew1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31935Ew1 extends C1H4 {
    public AbstractC89334Eq A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public ImmutableList A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C93914aV c93914aVA2N = null;
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        String str = this.A05;
        if (str != null) {
            C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c2h4A00.A00, false);
            c93934aXA0X.A2X(str);
            c93934aXA0X.A2Q();
            c93934aXA0X.A2V(this.A03);
            c93934aXA0X.A2a(false);
            c93934aXA0X.A2T(this.A02);
            c93914aVA2N = c93934aXA0X.A2N();
        }
        c2h4A00.A00(c93914aVA2N);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c2h4A00.A00);
        AbstractC22353AkE.A1G(c22957AuUA05, this.A02);
        c22957AuUA05.A0J();
        c22957AuUA05.A2O(this.A04);
        c22957AuUA05.A01.A00 = this.A00;
        c22957AuUA05.A0D();
        return AbstractC165617oR.A0H(c22957AuUA05.A01, c41681s6A0N, c2h4A00);
    }
}
