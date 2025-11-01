package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GG1 {
    public static final void A00(Context context, Intent intent, FbUserSession fbUserSession, C061704y c061704y) throws FQH {
        C24750yX.A0I(c061704y, fbUserSession);
        AbstractC272018e.A05(100745);
        if (!c061704y.A04(context, intent, null)) {
            C18960nH.A0F("StellaTrustedCallerHelper", "Caller app is not trusted");
            FN3 fn3 = FN3.A0N;
            FQH fqh = new FQH("Caller app is not trusted");
            fqh.errorResult = fn3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw fqh;
        }
        if (((FbUserSessionImpl) fbUserSession).A04) {
            FN3 fn32 = FN3.A04;
            FQH fqh2 = new FQH("App is not logged in");
            fqh2.errorResult = fn32;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw fqh2;
        }
        if (C18N.A1X(C1CO.A08(), 2342156128772758077L)) {
            return;
        }
        C18960nH.A03(C33386Fof.class, "User does not pass the Stella GK");
        C18960nH.A0F("StellaTrustedCallerHelper", "User is not allowed to IPC");
        FN3 fn33 = FN3.A0L;
        FQH fqh3 = new FQH("User is not allowed to IPC");
        fqh3.errorResult = fn33;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        throw fqh3;
    }
}
