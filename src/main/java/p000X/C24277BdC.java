package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BdC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24277BdC extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iA00 = C0CS.A00(AbstractC480329m.A00(c479229a), 12.0f);
        C94074al c94074alA05 = C94064ak.A05(c479229a.A06);
        c94074alA05.A2Y(this.A00);
        c94074alA05.A01.A00 = iA00;
        c94074alA05.A2R(20.0f);
        AbstractC22355AkG.A1R(c94074alA05, EnumC45451zD.A07);
        c94074alA05.A2b(this.A02);
        AbstractC22356AkH.A1G(c94074alA05, C2IH.A04);
        c94074alA05.A2d(false);
        c94074alA05.A2W(AbstractC22362AkN.A02(c94074alA05, this.A01, iA00));
        return c94074alA05.A2N();
    }
}
