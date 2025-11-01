package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bdy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24325Bdy extends C1H4 {
    public FbUserSession A00;
    public UBW A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        DBB dbbA00 = AbstractC22361AkM.A0T(c479229a, 0).A00(c479229a.A06, this.A02);
        String strA08 = AbstractC480029j.A08(c479229a, 2132034450);
        boolean z = this.A03;
        UBW ubw = this.A01;
        C24750yX.A0G(ubw, 0);
        DBB.A06(dbbA00, ubw, "", strA08, z);
        return dbbA00.A0A();
    }
}
