package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;

/* renamed from: X.Bex, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24386Bex extends C1H4 {
    public FbUserSession A00;
    public UBW A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A02;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        String strA0P = c41681s6.A0P(2132031416);
        UBW ubw = this.A01;
        C24750yX.A0G(ubw, 0);
        boolean z = this.A03;
        DBB.A06(dbbA00, ubw, "", strA0P, !z);
        int i = D9Y.A00;
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        String strA0w = AbstractC22353AkE.A0w(c41681s6, z ? 2132031414 : 2132031415);
        C24750yX.A0G(migColorScheme, 0);
        DBB.A08(dbbA00, D9Y.A02(migColorScheme, strA0w, i2, i, i2));
        return dbbA00.A0A();
    }
}
