package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5Dp */
/* loaded from: classes4.dex */
public final class C109985Dp implements InterfaceC163607kj {
    @Override // p000X.InterfaceC163607kj
    public /* bridge */ /* synthetic */ C1GB AKk(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162297iV interfaceC162297iV, C5CH c5ch) {
        C24053BZa c24053BZaA05 = C25476BxE.A05(c41681s6);
        c24053BZaA05.A2S(fbUserSession);
        c24053BZaA05.A2T(((C109995Dq) interfaceC162297iV).A00);
        c24053BZaA05.A2P(c5ch.A01);
        c24053BZaA05.A2Q(c5ch.A00);
        c24053BZaA05.A2R(c5ch.A02);
        C25476BxE c25476BxE = c24053BZaA05.A01;
        c25476BxE.A00 = 3;
        c25476BxE.A04 = TextUtils.TruncateAt.END;
        return c24053BZaA05.A2N();
    }

    @Override // p000X.InterfaceC163607kj
    public Class BH9() {
        return C109995Dq.class;
    }
}
