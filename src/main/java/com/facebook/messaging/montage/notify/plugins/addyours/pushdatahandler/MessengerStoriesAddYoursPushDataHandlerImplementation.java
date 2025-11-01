package com.facebook.messaging.montage.notify.plugins.addyours.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.notify.MessengerStoriesNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC38141kx;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.C02P;
import p000X.C18960nH;
import p000X.C273418w;
import p000X.ECH;
import p000X.ECI;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessengerStoriesAddYoursPushDataHandlerImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;

    public final EnumC126405xC A00(PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        String strA0L;
        AbstractC38141kx abstractC38141kxA0G;
        if (C273418w.A0D(this.A03) != C02P.A0Q) {
            C18960nH.A0E("MessengerStoriesAddYoursPushDataHandler", AbstractC93724aA.A00(1426));
            return EnumC126405xC.A07;
        }
        String strA0w = ECH.A0w(this.A02, abstractC38141kx);
        C273418w.A0G(this.A02);
        String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A02, abstractC38141kx);
        String strA0L2 = null;
        if (abstractC38141kxA0h == null || (abstractC38141kxA0G = abstractC38141kxA0h.A0G("t")) == null) {
            strA0L = null;
            if (abstractC38141kxA0h != null) {
            }
            if (strA0w != null || strA0w.length() == 0 || strA0r == null || strA0r.length() == 0 || strA0L == null || strA0L.length() == 0 || strA0L2 == null || strA0L2.length() == 0) {
                C18960nH.A0E("MessengerStoriesAddYoursPushDataHandler", "received invalid payload");
                return EnumC126405xC.A05;
            }
            MessengerStoriesNotification messengerStoriesNotification = new MessengerStoriesNotification(EnumC83273tb.A30, pushProperty);
            messengerStoriesNotification.A04 = strA0r;
            messengerStoriesNotification.A01 = strA0w;
            messengerStoriesNotification.A03 = strA0L;
            messengerStoriesNotification.A02 = strA0L2;
            messengerStoriesNotification.A00 = pushProperty;
            messengerStoriesNotification.A05 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ECH.A1A(this.A00, messengerStoriesNotification);
            return EnumC126405xC.A09;
        }
        strA0L = abstractC38141kxA0G.A0L();
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0h.A0G("n");
        if (abstractC38141kxA0G2 != null) {
            strA0L2 = abstractC38141kxA0G2.A0L();
        }
        if (strA0w != null) {
        }
        C18960nH.A0E("MessengerStoriesAddYoursPushDataHandler", "received invalid payload");
        return EnumC126405xC.A05;
    }
}
