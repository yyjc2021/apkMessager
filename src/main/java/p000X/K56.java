package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* loaded from: classes8.dex */
public final class K56 implements InterfaceC162087iA {
    public final C273418w A00 = C273318u.A00(100770);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        C201629hV c201629hVA00 = ((C41733Jme) C273418w.A0D(this.A00)).A00();
        FbUserSession fbUserSessionA00 = c51k.A00();
        C24750yX.A0C(fbUserSessionA00);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA00, 114751);
        C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSessionA00, 66833);
        Context contextA00 = FbInjector.A00();
        AbstractC272018e.A05(69264);
        C197209Qt c197209Qt = new C197209Qt(fbUserSessionA00, contextA00);
        ((AbstractC36548HYb) c197209Qt).A00 = new C37828HyN(c273418wA02, c273418wA022, this);
        c197209Qt.A0A(c201629hVA00);
        return true;
    }
}
