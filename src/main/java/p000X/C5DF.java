package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5DF */
/* loaded from: classes4.dex */
public final class C5DF implements InterfaceC163597ki {
    @Override // p000X.InterfaceC163597ki
    public /* bridge */ /* synthetic */ C1GB AKj(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162287iU interfaceC162287iU, C5CG c5cg) {
        C5DG c5dg = (C5DG) interfaceC162287iU;
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c5dg, 2);
        C24750yX.A0G(c5cg, 3);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A34(c5dg.A01);
        c2imA05.A2j(c5cg.A02);
        c2imA05.A2w(c5cg.A04);
        c2imA05.A2o(c5cg.A00);
        c2imA05.A2v(c5cg.A03);
        c2imA05.A2l(c5dg.A00);
        c2imA05.A2x(TextUtils.TruncateAt.END);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        c2imA05.A2y(AbstractC109225Ar.A00(context));
        return c2imA05.A2N();
    }

    @Override // p000X.InterfaceC163597ki
    public Class BH9() {
        return C5DG.class;
    }
}
