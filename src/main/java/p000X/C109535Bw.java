package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Bw */
/* loaded from: classes4.dex */
public final class C109535Bw implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C109545Bx c109545Bx = (C109545Bx) interfaceC162277iT;
        C24750yX.A0G(c109545Bx, 2);
        MigColorScheme migColorScheme = c109545Bx.A01;
        View.OnClickListener onClickListener = c109545Bx.A00;
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(onClickListener, 2);
        C9K0 c9k0 = new C9K0();
        c9k0.A01 = migColorScheme;
        c9k0.A00 = onClickListener;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9k0;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C109545Bx.class;
    }
}
