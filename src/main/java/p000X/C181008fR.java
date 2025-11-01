package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;

/* renamed from: X.8fR */
/* loaded from: classes5.dex */
public final class C181008fR implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final InterfaceC164467mE A02;
    public final InterfaceC163717ku A03;

    public C181008fR(FbUserSession fbUserSession, InterfaceC164467mE interfaceC164467mE, InterfaceC163717ku interfaceC163717ku) {
        C24750yX.A0G(interfaceC164467mE, 1);
        C24750yX.A0G(interfaceC163717ku, 3);
        this.A02 = interfaceC164467mE;
        this.A00 = fbUserSession;
        this.A03 = interfaceC163717ku;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67841);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        View viewFindViewById;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            throw C18P.A0c(str);
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        InterfaceC164467mE interfaceC164467mE = this.A02;
        Activity activityAXY = interfaceC164467mE.AXY();
        if (activityAXY == null || (viewFindViewById = activityAXY.findViewById(R.id._name_removed__res_0x7f0b0d28)) == null) {
            return;
        }
        ThreadKey threadKey = onThreadOpened.A01;
        if (ThreadKey.A0q(threadKey)) {
            C272118f.A01(68133);
            if (C51682Qq.A00(String.valueOf(threadKey.A0w()))) {
                return;
            }
            FbUserSession fbUserSession = this.A00;
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322624322489524L)) {
                try {
                    ((C119775kl) this.A01.A00.get()).A01();
                } catch (Exception e) {
                    C18960nH.A0H("BusinessChatDisclosureThreadEventHandler", "Failed to fetch UCD status during thread open", e);
                }
            }
            Context context = interfaceC164467mE.getContext();
            ((C2BR) C273318u.A05(context, 66826)).A00(context, fbUserSession, UserKey.A00(Long.valueOf(threadKey.A02))).A02(new C94A(viewFindViewById, this, 0));
        }
    }
}
