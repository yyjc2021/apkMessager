package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AL1 implements InterfaceC22206Ahh {
    public static final AL1 A00 = new AL1();

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AJk(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0H(c41681s6, 1, c1gb);
        AL5 al5 = (AL5) AbstractC272018e.A05(67615);
        C26u c26uA00 = C26D.A00(c41681s6);
        C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, c41681s6);
        Context context = c41681s6.A0C;
        int iA06 = C96K.A06(context, c26uA00, c41681s6, c2goA0e);
        C46131Lrl c46131LrlA05 = C46154LsP.A05(c41681s6);
        AbstractC165647oU.A1D(al5, c46131LrlA05, "GiftWrap", true);
        AbstractC165647oU.A0p(context, c26uA00, c46131LrlA05, iA06);
        return c26uA00.A00;
    }

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AKh(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0G(c1gb, 2);
        return new C24895BnA(c1gb);
    }

    @Override // p000X.InterfaceC22206Ahh
    public boolean ChK(Context context) {
        return false;
    }

    @Override // p000X.InterfaceC22206Ahh
    public void CwD(View view) {
    }
}
