package com.facebook.messaging.afs.plugins.messengerafssubscriptioncanceleddevicesettings.pushdatahandler;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.MessengerAFSCanceledDSNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC38141kx;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.C0FA;
import p000X.C0M4;
import p000X.C126235wo;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.ECF;
import p000X.ECH;
import p000X.ECI;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* renamed from: com.facebook.messaging.afs.plugins.messengerafssubscriptioncanceleddevicesettings.pushdatahandler.MessengerAFSSubscriptionCanceledDeviceSettingsPushDataHandlerImpl */
/* loaded from: classes7.dex */
public final class C0117x369d6e3c {
    public final C273418w A00 = AbstractC93764aE.A0F();
    public final C273418w A01 = AbstractC93764aE.A0E();

    public final EnumC126405xC A00(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A00.A00;
        AbstractC38141kx abstractC38141kxA0l = ECH.A0l(c0m4, abstractC38141kx);
        if (abstractC38141kxA0l != null) {
            ThreadKey threadKeyA0N = ECI.A0N(fbUserSession, c0m4, abstractC38141kxA0l);
            String strA0J = C0FA.A0J(ECF.A13(abstractC38141kx), null);
            String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "message", null);
            if (strA0J != null && strA0q != null && threadKeyA0N != null) {
                C126235wo c126235wo = (C126235wo) C273418w.A0D(this.A01);
                MessengerAFSCanceledDSNotification messengerAFSCanceledDSNotification = new MessengerAFSCanceledDSNotification(EnumC83273tb.A3O, pushProperty);
                messengerAFSCanceledDSNotification.A00 = threadKeyA0N;
                messengerAFSCanceledDSNotification.A02 = strA0J;
                messengerAFSCanceledDSNotification.A01 = strA0q;
                messengerAFSCanceledDSNotification.A03 = strA0q;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C126235wo.A00(c126235wo).BmI(messengerAFSCanceledDSNotification);
                return EnumC126405xC.A09;
            }
        }
        return EnumC126405xC.A05;
    }
}
