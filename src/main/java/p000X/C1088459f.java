package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.59f */
/* loaded from: classes4.dex */
public final class C1088459f implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1088359e c1088359e = (C1088359e) interfaceC163557ke;
        C24750yX.A0G(c1088359e, 2);
        MigColorScheme migColorScheme = c1088359e.A01;
        String str = c1088359e.A02;
        View.OnClickListener onClickListener = c1088359e.A00;
        C24750yX.A0G(migColorScheme, 1);
        C24236BcX c24236BcX = new C24236BcX();
        c24236BcX.A01 = migColorScheme;
        c24236BcX.A02 = str;
        c24236BcX.A00 = onClickListener;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24236BcX;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1088559g.class;
    }
}
