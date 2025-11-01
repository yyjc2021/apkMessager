package com.facebook.messaging.events.plugins.reminder.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.messaging.events.notifications.EventReminderNotification;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC38141kx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.C0FA;
import p000X.C0M4;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.ECH;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC126405xC;
import p000X.EnumC32494FMm;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EventReminderPushDataHandlerImpl {
    public final C273418w A01 = AbstractC93764aE.A0F();
    public final C273418w A02 = AbstractC93764aE.A0E();
    public final C273418w A00 = AbstractC93734aB.A0a();

    public final EnumC126405xC A00(Context context, FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        String string;
        C24750yX.A0I(context, fbUserSession);
        C0M4 c0m4 = this.A01.A00;
        AbstractC38141kx abstractC38141kxA0l = ECH.A0l(c0m4, abstractC38141kx);
        if (abstractC38141kxA0l != null) {
            String strA1B = ECK.A1B(context);
            C24750yX.A0C(strA1B);
            String strA0J = C0FA.A0J(abstractC38141kx.A0G("message"), null);
            if (abstractC38141kxA0l.A0d("path")) {
                string = AbstractC93744aC.A0q(abstractC38141kxA0l, "path", null);
            } else {
                C273418w.A0G(this.A00);
                string = AbstractC93734aB.A0H("fb-messenger://threads").toString();
            }
            String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0l, "lrt", null);
            String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0l, "let", null);
            EnumC32494FMm enumC32494FMm = EnumC32494FMm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
            if (strA0q2 != null) {
                enumC32494FMm = (EnumC32494FMm) EnumHelper.A00(strA0q2, enumC32494FMm);
            }
            ThreadKey threadKeyA0N = ECI.A0N(fbUserSession, c0m4, abstractC38141kxA0l);
            if ((threadKeyA0N != null || enumC32494FMm == EnumC32494FMm.DIRECT_M) && strA0J != null && string != null) {
                EventReminderNotification eventReminderNotification = new EventReminderNotification(EnumC83273tb.A09, pushProperty);
                eventReminderNotification.A04 = strA1B;
                eventReminderNotification.A02 = strA0J;
                eventReminderNotification.A05 = string;
                eventReminderNotification.A03 = strA0q;
                eventReminderNotification.A00 = enumC32494FMm;
                eventReminderNotification.A01 = threadKeyA0N;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ECK.A0a(this.A02).Blp(eventReminderNotification);
                return EnumC126405xC.A09;
            }
        }
        return EnumC126405xC.A05;
    }
}
