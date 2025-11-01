package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class Gv8 implements InterfaceC22004Ae1 {

    /* renamed from: $t */
    public final int f1929$t;
    public final Object A00;
    public final Object A01;

    public Gv8(Object obj, Object obj2, int i) {
        this.f1929$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC22004Ae1
    public void CDU(View view) {
        switch (this.f1929$t) {
            case 0:
                EVg.A02((EVg) this.A00, ((C4LD) this.A01).A04);
                return;
            case 1:
                C24750yX.A0G(view, 0);
                C33757FvB c33757FvB = (C33757FvB) this.A00;
                User user = (User) this.A01;
                G7Y g7y = (G7Y) C28231Dh.A01(AbstractC93734aB.A0B(view), 99564);
                F0B f0b = c33757FvB.A00;
                if (f0b.A01 != null) {
                    g7y.A01(C2w4.NONE, null, ECF.A1H(user), "contact_manager_long_click");
                    MigColorScheme migColorScheme = f0b.A0E;
                    Fh4 fh4 = f0b.A0C;
                    if (fh4 == null) {
                        return;
                    }
                    Context contextRequireContext = f0b.requireContext();
                    C0X0 parentFragmentManager = f0b.getParentFragmentManager();
                    FfE ffE = fh4.A03;
                    if (ffE.A02 == null) {
                        AbstractC272018e.A05(98600);
                        ffE.A02 = C34244GEn.A00(contextRequireContext, parentFragmentManager, ffE.A03);
                    }
                    Fh4 fh42 = f0b.A0C;
                    if (fh42 == null) {
                        return;
                    }
                    String str = f0b.A0K;
                    FbUserSession fbUserSession = f0b.A01;
                    if (fbUserSession != null) {
                        fh42.A00(view, fbUserSession, migColorScheme, user, str);
                        return;
                    }
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            default:
                C24750yX.A0G(view, 0);
                return;
        }
    }
}
