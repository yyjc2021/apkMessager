package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DDG implements DialogInterface.OnDismissListener {

    /* renamed from: $t */
    public final int f1160$t;
    public final Object A00;
    public final Object A01;

    public DDG(Object obj, Object obj2, int i) {
        this.f1160$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f1160$t) {
            case 0:
                FbUserSession fbUserSession = C19p.A07;
                C200659fR c200659fR = (C200659fR) this.A01;
                C91K c91k = (C91K) AbstractC165617oR.A0m((C1Ae) this.A00, C273418w.A04(c200659fR.A07), 66492);
                c91k.A01 = false;
                c91k.A02 = false;
                InterfaceC22165Agt interfaceC22165Agt = c200659fR.A01;
                C24750yX.A0G(interfaceC22165Agt, 0);
                c91k.A04.remove(interfaceC22165Agt);
                return;
            case 1:
                AbstractC22359AkK.A1A((View) this.A01, AbstractC22361AkM.A07((Context) this.A00));
                return;
            case 2:
                C23377B5y c23377B5y = (C23377B5y) this.A01;
                C273418w.A0G(c23377B5y.A09);
                if (c23377B5y.A00 != null) {
                    if (C18N.A1X(C1CO.A03(), 72341349642804033L)) {
                        C23377B5y.A01((C23931BRi) this.A00, c23377B5y);
                        return;
                    }
                    return;
                }
                break;
            case 3:
                B44 b44 = (B44) this.A01;
                C273418w.A0G(b44.A03);
                if (b44.A00 != null) {
                    if (C18N.A1X(C1CO.A03(), 72341349642804033L)) {
                        B44.A01((C23931BRi) this.A00, b44);
                        return;
                    }
                    return;
                }
                break;
            default:
                ((InterfaceC22289Aj9) AbstractC22353AkE.A0u(this.A00, 68165)).Cov(((C21059A0m) this.A01).A02);
                return;
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }
}
