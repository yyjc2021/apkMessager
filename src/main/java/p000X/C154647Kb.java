package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.7Kb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154647Kb extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A01;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(new C29X(null, new C61692qy(num, new C480229l(iBHB), 2)), C0RG.A01, 100.0f, zA1b ? 1 : 0), num, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        c2h4A00.A00(new C24936Bnp(null, EnumC45781zm.A02, migColorScheme, null));
        return C2H5.A0B(c41681s6, c2h4A00, c29xA00);
    }
}
