package com.facebook.messaging.messengerprefs.notif;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62132rj;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C19p;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C40351pV;
import p000X.CBP;
import p000X.ENV;

/* loaded from: classes2.dex */
public final class NotifSettingsUpdateHandler {
    public final C273418w A04 = C273518x.A00(16398);
    public final C273418w A00 = C273318u.A00(101360);
    public final C273418w A03 = C273318u.A00(101362);
    public final C273418w A01 = C273318u.A00(98526);
    public final C273418w A02 = C273318u.A00(101361);

    public static final void A00(FbUserSession fbUserSession, NotifSettingsUpdateHandler notifSettingsUpdateHandler) {
        try {
            C24750yX.A0F(((CBP) AbstractC29061Hl.A06(fbUserSession, 82437)).A00(new ENV(1, fbUserSession, AbstractC29061Hl.A06(fbUserSession, 101359), notifSettingsUpdateHandler, AbstractC29061Hl.A06(fbUserSession, 99076), AbstractC29061Hl.A06(fbUserSession, 101367))));
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            String message = e.getMessage();
            C18960nH.A0Q("NotifSettingsUpdateHandler", e, message != null ? message : "");
        }
    }

    public final boolean A01() {
        C40351pV c40351pV = (C40351pV) C272118f.A01(68117);
        AbstractC272018e.A05(68004);
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        C24750yX.A0G(fbUserSessionA02, 0);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324161919997275L)) {
            if (!C18N.A1V(AbstractC62132rj.A04(AbstractC62132rj.A02()), C1CO.A08(), 36318024411788585L) && !C40351pV.A00(fbUserSessionA02) && !c40351pV.A05(fbUserSessionA02) && !C40351pV.A01(fbUserSessionA02)) {
                return false;
            }
        }
        return true;
    }
}
