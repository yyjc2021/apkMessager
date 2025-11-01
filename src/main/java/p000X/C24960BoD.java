package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BoD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24960BoD extends C1H4 {
    public final MigColorScheme A00;
    public final Function0 A01;
    public final FbUserSession A02;
    public final boolean A03;

    public C24960BoD(FbUserSession fbUserSession, MigColorScheme migColorScheme, Function0 function0, boolean z) {
        AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, function0);
        this.A02 = fbUserSession;
        this.A03 = z;
        this.A00 = migColorScheme;
        this.A01 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2HE c2heA0c = AbstractC165637oT.A0c(c479229a);
        AbstractC165607oQ.A1S(c2heA0c, c479229a, 2132029008);
        c2heA0c.A2b();
        boolean z = this.A03;
        c2heA0c.A2n(z ? C29V.A0G : C29V.A05);
        MigColorScheme migColorScheme = this.A00;
        c2heA0c.A2p(migColorScheme);
        int iA05 = AbstractC165637oT.A05(c479229a, 108.0d);
        c2heA0c.A1Q(z ? AbstractC50172Iv.A03(iA05, migColorScheme.B7L(), migColorScheme.B7N()) : AbstractC50172Iv.A05(iA05, migColorScheme.Ak6()));
        c2heA0c.A0P();
        c2heA0c.A11(10.0f);
        c2heA0c.A2S();
        c2heA0c.A2M(z);
        AbstractC165617oR.A1S(c2heA0c, C29976E3r.A01(this, 11));
        return c2heA0c.A2N();
    }
}
