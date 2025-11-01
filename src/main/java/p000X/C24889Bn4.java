package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bn4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24889Bn4 extends C1H4 {
    public MigColorScheme A00;
    public String A01;

    public C24889Bn4(MigColorScheme migColorScheme, String str) {
        this.A00 = migColorScheme;
        this.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        MigColorScheme migColorScheme = this.A00;
        int iCsG = migColorScheme.CsG(C29V.A0G);
        int iB7L = migColorScheme.B7L();
        String str = this.A01;
        C24750yX.A0G(str, 3);
        C9KL c9kl = new C9KL();
        c9kl.A01 = iCsG;
        c9kl.A00 = iB7L;
        c9kl.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9kl;
    }
}
