package com.facebook.pushlite.persistence;

import p000X.AnonymousClass001;
import p000X.C47967MrI;
import p000X.C48055Msp;
import p000X.C79B;
import p000X.LMF;
import p000X.LMG;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class PushNotificationsDatabase extends C79B {
    public static final Object A00 = AnonymousClass001.A0S();
    public static volatile PushNotificationsDatabase A01;

    public C48055Msp A0H() {
        C48055Msp c48055Msp;
        PushNotificationsDatabase_Impl pushNotificationsDatabase_Impl = (PushNotificationsDatabase_Impl) this;
        if (pushNotificationsDatabase_Impl.A00 != null) {
            return pushNotificationsDatabase_Impl.A00;
        }
        synchronized (pushNotificationsDatabase_Impl) {
            if (pushNotificationsDatabase_Impl.A00 == null) {
                C48055Msp c48055Msp2 = new C48055Msp();
                c48055Msp2.A02 = pushNotificationsDatabase_Impl;
                c48055Msp2.A01 = new LMG(c48055Msp2, 0);
                c48055Msp2.A00 = new LMF(c48055Msp2, 0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                pushNotificationsDatabase_Impl.A00 = c48055Msp2;
            }
            c48055Msp = pushNotificationsDatabase_Impl.A00;
        }
        return c48055Msp;
    }

    public C47967MrI A0I() {
        C47967MrI c47967MrI;
        PushNotificationsDatabase_Impl pushNotificationsDatabase_Impl = (PushNotificationsDatabase_Impl) this;
        if (pushNotificationsDatabase_Impl.A01 != null) {
            return pushNotificationsDatabase_Impl.A01;
        }
        synchronized (pushNotificationsDatabase_Impl) {
            if (pushNotificationsDatabase_Impl.A01 == null) {
                C47967MrI c47967MrI2 = new C47967MrI();
                c47967MrI2.A01 = pushNotificationsDatabase_Impl;
                c47967MrI2.A00 = new LMG(c47967MrI2, 1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                pushNotificationsDatabase_Impl.A01 = c47967MrI2;
            }
            c47967MrI = pushNotificationsDatabase_Impl.A01;
        }
        return c47967MrI;
    }
}
