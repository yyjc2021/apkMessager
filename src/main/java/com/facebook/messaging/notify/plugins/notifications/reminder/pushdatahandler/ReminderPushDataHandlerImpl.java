package com.facebook.messaging.notify.plugins.notifications.reminder.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.UriNotification;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import p000X.AbstractC38141kx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C122035or;
import p000X.C126255wq;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.ECH;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ReminderPushDataHandlerImpl {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C122035or A04;

    public final EnumC126405xC A00(AbstractC38141kx abstractC38141kx) {
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A02, abstractC38141kx);
        String strA0w = ECH.A0w(this.A02, abstractC38141kx);
        if (abstractC38141kxA0h != null && strA0w != null) {
            Context context = this.A00;
            String strA1B = ECK.A1B(context);
            C24750yX.A0C(strA1B);
            String strA0r = abstractC38141kxA0h.A0d("path") ? AbstractC93754aD.A0r(abstractC38141kxA0h, "path") : AbstractC93734aB.A0H("fb-messenger://threads").toString();
            C273318u.A05(context, 98761);
            ServerMessageAlertFlags serverMessageAlertFlagsA02 = C126255wq.A02(abstractC38141kxA0h);
            if (strA0r != null) {
                UriNotification uriNotification = new UriNotification(EnumC83273tb.A3i, null);
                uriNotification.A05 = strA1B;
                uriNotification.A01 = strA0w;
                uriNotification.A04 = strA0w;
                uriNotification.A06 = strA0r;
                uriNotification.A02 = "promotion_push";
                uriNotification.A03 = null;
                uriNotification.A00 = serverMessageAlertFlagsA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ECK.A0a(this.A03).BmO(uriNotification);
                return EnumC126405xC.A09;
            }
        }
        return EnumC126405xC.A05;
    }
}
