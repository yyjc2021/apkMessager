package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5BO */
/* loaded from: classes4.dex */
public final class C5BO implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5BP c5bp = (C5BP) interfaceC162277iT;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(c41681s6, c5bp);
        C24055BZc c24055BZcA05 = C25417BwH.A05(c41681s6);
        c24055BZcA05.A2P(fbUserSession);
        c24055BZcA05.A2R(c5bp.A03);
        c24055BZcA05.A2Q(c5bp.A01);
        View.OnClickListener onClickListener = c5bp.A00;
        c24055BZcA05.A01.A00 = onClickListener;
        c24055BZcA05.A2L(c5bp.A02);
        c24055BZcA05.A1B(0);
        c24055BZcA05.A01.A04 = AnonymousClass001.A1S(onClickListener);
        C25417BwH c25417BwHA2N = c24055BZcA05.A2N();
        C24750yX.A0C(c25417BwHA2N);
        return c25417BwHA2N;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5BP.class;
    }
}
