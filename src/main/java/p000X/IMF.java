package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public final class IMF extends C1H4 {
    public FbUserSession A00;
    public UBW A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        DBB dbbA00 = ((C27464CvY) AbstractC272018e.A05(82246)).A00(c479229a.A06, this.A02);
        String strA08 = AbstractC480029j.A08(c479229a, 2132034276);
        String strA082 = AbstractC480029j.A08(c479229a, 2132034275);
        UBW ubw = this.A01;
        C24750yX.A0G(ubw, 0);
        DBB.A06(dbbA00, ubw, strA082, strA08, this.A03);
        return dbbA00.A0A();
    }
}
