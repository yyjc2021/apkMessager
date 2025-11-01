package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* renamed from: X.JXj */
/* loaded from: classes8.dex */
public final class C40906JXj {
    public final /* synthetic */ C37780HxL A00;

    public C40906JXj(C37780HxL c37780HxL) {
        this.A00 = c37780HxL;
    }

    public void A00(C36798HdS c36798HdS) {
        C41681s6 c41681s6;
        C36800HdU c36800HdUA0w;
        C36801HdV c36801HdVA0w;
        C36802HdW c36802HdWA0w;
        String strA0t;
        C24750yX.A0G(c36798HdS, 0);
        C37780HxL c37780HxL = this.A00;
        if (!((NPR) C273418w.A0D(c37780HxL.A0B)).A07() || (c41681s6 = c37780HxL.A02) == null) {
            return;
        }
        AbstractC272018e.A05(147505);
        LithoView lithoView = c37780HxL.A03;
        if (lithoView != null) {
            FbUserSession fbUserSession = c37780HxL.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            AbstractC93744aC.A05(c37780HxL).getConfiguration();
            C36799HdT c36799HdTA0w = c36798HdS.A0w();
            lithoView.A10((c36799HdTA0w == null || (c36800HdUA0w = c36799HdTA0w.A0w()) == null || (c36801HdVA0w = c36800HdUA0w.A0w()) == null || (c36802HdWA0w = c36801HdVA0w.A0w()) == null || (strA0t = c36802HdWA0w.A0t(1502950793)) == null) ? C26D.A00(c41681s6).A00 : new HXW(null, fbUserSession, null, strA0t, null));
        }
    }

    public void A01(I6M i6m) {
        C24750yX.A0G(i6m, 0);
        C37780HxL c37780HxL = this.A00;
        c37780HxL.A0C.addAll(AbstractC22354AkF.A0q(i6m, I6K.class, -1451644407));
        C37780HxL.A01(c37780HxL, false);
    }
}
