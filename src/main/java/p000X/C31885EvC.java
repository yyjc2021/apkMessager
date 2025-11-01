package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EvC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31885EvC extends C1H4 {
    public FbUserSession A00;
    public C5BY A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C5BY c5by = this.A01;
        C62O c62o = null;
        C22795Arn c22795Arn = new C22795Arn(c5by.A00, null, null, "", c5by.A04, "", null, null, C36241HKr.A00, E1L.A00, 0, 0);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = c5by.A02;
        return new Bs7(fbUserSession, c45761zkA0K, c62o, c22795Arn, AbstractC33312FnS.A00(C29T.A03, migColorScheme.B7P(), c5by.A05, !AnonymousClass001.A1O(r2.length())), migColorScheme, new C190528y9(this, 46), new C190528y9(this, 47), migColorScheme.BCk(), 0, migColorScheme.BCk(), 28, 4736);
    }
}
