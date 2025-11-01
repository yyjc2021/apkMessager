package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bcc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24241Bcc extends C1H4 {
    public FbUserSession A00;
    public EnumC25962CLi A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C58H c58hA05 = C58G.A05(AbstractC22352AkD.A0N(c479229a));
        C27789D4g c27789D4g = new C27789D4g();
        EnumC25962CLi enumC25962CLi = this.A01;
        c27789D4g.A00 = enumC25962CLi.f1146id;
        C27789D4g.A00(c27789D4g, c479229a, enumC25962CLi.titleResId);
        c27789D4g.A07 = false;
        c27789D4g.A03 = this.A02;
        c58hA05.A2P(c27789D4g.A01());
        return c58hA05.A2N();
    }
}
