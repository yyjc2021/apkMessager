package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5DP */
/* loaded from: classes4.dex */
public final class C5DP implements InterfaceC163597ki {
    @Override // p000X.InterfaceC163597ki
    public /* bridge */ /* synthetic */ C1GB AKj(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162287iU interfaceC162287iU, C5CG c5cg) {
        C5DQ c5dq = (C5DQ) interfaceC162287iU;
        int iA04 = AbstractC93754aD.A04(c41681s6, c5dq, 1);
        Context context = c41681s6.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66205);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2q(c5dq.A00);
        c2heA05.A2c();
        c2heA05.A2n(C29V.A06);
        c2heA05.A2p(migColorSchemeA0Z);
        c2heA05.A2g(iA04);
        c2heA05.A2R();
        c2heA05.A01.A0E = AbstractC109225Ar.A00(context);
        return c2heA05.A2N();
    }

    @Override // p000X.InterfaceC163597ki
    public Class BH9() {
        return C5DQ.class;
    }
}
