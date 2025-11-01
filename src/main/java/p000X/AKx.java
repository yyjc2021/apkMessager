package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AKx implements InterfaceC22206Ahh {
    public FbUserSession A00;
    public AbstractC90674Kz A01;
    public String A02;

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AJk(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0H(c41681s6, 1, c1gb);
        AbstractC90674Kz abstractC90674Kz = this.A01;
        Context contextA00 = C41681s6.A00(c41681s6);
        C136246a6 c136246a6 = (C136246a6) AbstractC93744aC.A0e(abstractC90674Kz, 67614);
        C26u c26uA00 = C26D.A00(c41681s6);
        int iA06 = C96K.A06(contextA00, c26uA00, c41681s6, AbstractC165607oQ.A0e(c1gb, c41681s6));
        C46131Lrl c46131LrlA05 = C46154LsP.A05(c41681s6);
        AbstractC165647oU.A1D(c136246a6, c46131LrlA05, this.A02, false);
        AbstractC165647oU.A0p(contextA00, c26uA00, c46131LrlA05, iA06);
        return c26uA00.A00;
    }

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AKh(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0G(c1gb, 2);
        return c1gb;
    }

    @Override // p000X.InterfaceC22206Ahh
    public boolean ChK(Context context) {
        C24750yX.A0G(context, 0);
        C136246a6 c136246a6 = (C136246a6) AbstractC93744aC.A0e(this.A01, 67614);
        String str = this.A02;
        if (c136246a6.BRf(str)) {
            return false;
        }
        c136246a6.Chf(str);
        return true;
    }

    @Override // p000X.InterfaceC22206Ahh
    public void CwD(View view) {
        C24750yX.A0G(view, 1);
        AbstractC90674Kz abstractC90674Kz = this.A01;
        C24750yX.A0C(view.getContext());
        ((C136246a6) AbstractC93744aC.A0e(abstractC90674Kz, 67614)).A01(view);
    }
}
