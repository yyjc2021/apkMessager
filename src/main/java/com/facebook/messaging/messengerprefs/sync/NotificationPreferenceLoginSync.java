package com.facebook.messaging.messengerprefs.sync;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C1Ae;
import p000X.C1OB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C31096Egz;
import p000X.C31099Eh2;
import p000X.C32796Fc3;
import p000X.C32928FfJ;
import p000X.C34331dm;
import p000X.C84783ws;
import p000X.EDM;
import p000X.G8G;

/* loaded from: classes7.dex */
public final class NotificationPreferenceLoginSync {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public final void A00() {
        FbUserSession fbUserSessionA0K = C18P.A0K();
        if (((C34331dm) C273418w.A0D(this.A01)).A03(fbUserSessionA0K, 69)) {
            C32928FfJ c32928FfJ = (C32928FfJ) C273418w.A0D(this.A03);
            C24750yX.A0G(fbUserSessionA0K, 0);
            SettableFuture settableFutureA06 = ((C1OB) AbstractC93754aD.A0m(c32928FfJ.A01, fbUserSessionA0K, 16586)).A06(C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31099Eh2.class, null, "NewFriendBumpNotificationSettingQuery", null, "fbandroid", null, -1785485330, 0, 3686863726L, 3686863726L, false, true)));
            C273418w.A0J(c32928FfJ.A02, EDM.A00(c32928FfJ, 37), settableFutureA06);
        }
        C32796Fc3 c32796Fc3 = (C32796Fc3) C273418w.A0D(this.A02);
        C24750yX.A0G(fbUserSessionA0K, 0);
        if (((G8G) C273418w.A0D(c32796Fc3.A04)).A00(fbUserSessionA0K)) {
            C32796Fc3 c32796Fc32 = (C32796Fc3) C273418w.A0D(this.A02);
            SettableFuture settableFutureA062 = ((C1OB) AbstractC93754aD.A0m(c32796Fc32.A01, fbUserSessionA0K, 16586)).A06(C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31096Egz.class, null, "MessageReminderNotificationSettingQuery", null, "fbandroid", null, -2063838073, 0, 3526480089L, 3526480089L, false, true)));
            C273418w.A0J(c32796Fc32.A02, EDM.A00(c32796Fc32, 36), settableFutureA062);
        }
    }
}
