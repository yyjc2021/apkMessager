package com.facebook.messaging.notify.backgroundaccount.manager;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.messengerprefs.OrcaNotificationPreferenceActivity;
import com.facebook.messaging.notify.backgroundaccount.graphql.BackgroundAccountNotifNuxQueryHelper;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C22380Akg;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28061Ce;
import p000X.C28081Cg;
import p000X.C29006Dkw;
import p000X.InterfaceC09350Kg;

/* loaded from: classes4.dex */
public final class BackgroundAccountNotificationManager {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C28061Ce A07;
    public final C28061Ce A08;

    public BackgroundAccountNotificationManager(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = C273518x.A00(65663);
        this.A01 = C273518x.A00(98432);
        this.A05 = C273518x.A00(3);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 81924);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A06 = C273318u.A01(contextA00, 67053);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C28081Cg c28081Cg = C28061Ce.A01;
        C28061Ce c28061Ce = C1DM.A5N;
        this.A08 = c28081Cg.A03(c28061Ce.A06("setting"), str);
        this.A07 = c28081Cg.A03(c28061Ce.A06("nux_displayed"), str);
        this.A02 = C273518x.A00(131160);
    }

    public static final void A00(Context context, BackgroundAccountNotificationManager backgroundAccountNotificationManager) {
        AbstractC42681u7.A02(null, new C0166xb9bd86a3(CoroutineExceptionHandler.Key), new C22380Akg(context, backgroundAccountNotificationManager, (InterfaceC09350Kg) null, 36), AbstractC93754aD.A10(), 2);
        C28061Ce c28061CeA0N = AbstractC93744aC.A0N(C28061Ce.A01, C1DM.A5N, "nux_server_sync_timestamp", ((FbUserSessionImpl) backgroundAccountNotificationManager.A00).A00);
        C18P.A13(backgroundAccountNotificationManager.A02.A00, C273418w.A0A(backgroundAccountNotificationManager.A03), c28061CeA0N);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Context context, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(46, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(this, interfaceC09350Kg, 46);
            }
        }
        Object objA00 = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            BackgroundAccountNotifNuxQueryHelper backgroundAccountNotifNuxQueryHelper = (BackgroundAccountNotifNuxQueryHelper) AbstractC272018e.A05(82480);
            FbUserSession fbUserSession = this.A00;
            c29006Dkw.A00 = 1;
            objA00 = backgroundAccountNotifNuxQueryHelper.A00(context, fbUserSession, c29006Dkw);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        return Boolean.valueOf(!AnonymousClass001.A1U(objA00));
    }

    public final void A02() {
        C18N.A1I(C273418w.A0A(this.A03), this.A07, true);
    }

    public final void A03(Context context) {
        AbstractC93754aD.A0c(this.A05).A0B(context, C18N.A0E(context, OrcaNotificationPreferenceActivity.class));
    }

    public final void A04(Context context) {
        A02();
        if (C18N.A1X(C1CO.A03(), 72343041859593673L)) {
            A00(context, this);
        }
    }
}
