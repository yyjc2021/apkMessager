package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5DR */
/* loaded from: classes4.dex */
public final class C5DR implements InterfaceC163597ki {
    @Override // p000X.InterfaceC163597ki
    public /* bridge */ /* synthetic */ C1GB AKj(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162287iU interfaceC162287iU, C5CG c5cg) {
        int iA02 = C0CS.A02(c41681s6.A0C, c5cg.A02);
        C24053BZa c24053BZaA05 = C25476BxE.A05(c41681s6);
        c24053BZaA05.A2S(fbUserSession);
        c24053BZaA05.A2T(((C5DS) interfaceC162287iU).A00);
        C25476BxE c25476BxE = c24053BZaA05.A01;
        c25476BxE.A02 = iA02;
        c24053BZaA05.A02.set(3);
        c24053BZaA05.A2Q(c5cg.A00);
        c24053BZaA05.A2R(c5cg.A03);
        c25476BxE.A00 = 1;
        c25476BxE.A04 = TextUtils.TruncateAt.END;
        return c24053BZaA05.A2N();
    }

    @Override // p000X.InterfaceC163597ki
    public Class BH9() {
        return C5DS.class;
    }
}
