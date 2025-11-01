package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class DSM implements E8R {

    /* renamed from: $t */
    public final int f1313$t;
    public final Object A00;
    public final Object A01;

    public DSM(Object obj, Object obj2, int i) {
        this.f1313$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.E8R
    public final void onClick(View view) {
        if (this.f1313$t != 0) {
            F3O f3o = (F3O) this.A00;
            C46950MXr c46950MXr = f3o.A05;
            FbUserSession fbUserSession = f3o.A02;
            c46950MXr.A00(f3o.A00, f3o.A01, fbUserSession, (User) this.A01);
            return;
        }
        C24750yX.A0G(view, 0);
        C25216BsT c25216BsT = (C25216BsT) this.A01;
        C122265pH c122265pH = c25216BsT.A03;
        InterfaceC30144EAe interfaceC30144EAe = c25216BsT.A02;
        MigColorScheme migColorScheme = c25216BsT.A05;
        interfaceC30144EAe.Bzq(c122265pH, migColorScheme);
        AbstractC26408Ccz.A00(view, migColorScheme, C1CQ.CAN_REQUEST);
    }
}
