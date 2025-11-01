package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;

/* renamed from: X.3i5 */
/* loaded from: classes3.dex */
public final class C77133i5 extends C1H4 {
    public final FbUserSession A00;
    public final MigColorScheme A01;

    public C77133i5(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C49312Fh c49312FhA05 = C49302Fg.A05(c2h4.A00, 0);
        c49312FhA05.A17(2132031263);
        c49312FhA05.A0p(32.0f);
        c49312FhA05.A0a(32.0f);
        FbUserSession fbUserSession = this.A00;
        C272118f.A01(66946);
        C24750yX.A0G(fbUserSession, 0);
        c49312FhA05.A2S(c45761zk.A0B((((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339631655487765L) && ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622962058200287L)) == 2) ? EnumC34131dQ.A64 : EnumC34131dQ.A6X, EnumC45771zl.SIZE_32, this.A01.BCP()));
        c49312FhA05.A1a(new C49332Fj(new C4MC(this, 5)));
        c49312FhA05.A2A("qr_code_search_bar_button");
        c2h4.A00(c49312FhA05.A2N());
        return C2H5.A0H(c41681s6, c2h4, null, null, null, null, enumC49622Gn, null, false);
    }
}
