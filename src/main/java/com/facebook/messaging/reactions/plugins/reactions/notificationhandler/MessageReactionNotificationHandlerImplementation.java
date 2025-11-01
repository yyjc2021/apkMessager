package com.facebook.messaging.reactions.plugins.reactions.notificationhandler;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.orca.R;
import java.io.IOException;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.AnonymousClass531;
import p000X.C113985Wj;
import p000X.C122035or;
import p000X.C126535xZ;
import p000X.C126775xz;
import p000X.C1518078k;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C45A;
import p000X.C4MI;
import p000X.C5JQ;
import p000X.C78773lK;
import p000X.C872844f;
import p000X.ECI;
import p000X.G4J;
import p000X.GEC;

/* loaded from: classes7.dex */
public final class MessageReactionNotificationHandlerImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;

    public static final void A00(Bitmap bitmap, C1518078k c1518078k, ThreadSummary threadSummary, MessageReactionNotificationHandlerImplementation messageReactionNotificationHandlerImplementation, String str) {
        String strA0q;
        if (threadSummary != null) {
            strA0q = A02(threadSummary, messageReactionNotificationHandlerImplementation) ? AbstractC22360AkL.A0q(messageReactionNotificationHandlerImplementation.A00) : ((C45A) C273418w.A0D(messageReactionNotificationHandlerImplementation.A0B)).A02(threadSummary);
            C24750yX.A0C(strA0q);
        } else {
            strA0q = "";
        }
        if (strA0q.length() == 0) {
            C18960nH.A0F("MessageReactionNotificationHandlerImplementation", "Failed to get notification title from thread key");
            strA0q = AbstractC22360AkL.A0q(messageReactionNotificationHandlerImplementation.A00);
        }
        c1518078k.A0K(strA0q);
        c1518078k.A0J(str);
        Context context = messageReactionNotificationHandlerImplementation.A00;
        C24750yX.A0G(context, 0);
        c1518078k.A01 = ECI.A00(context, R.attr._name_removed__res_0x7f040a24);
        if (bitmap != null) {
            c1518078k.A0D(bitmap);
        }
    }

    public static final void A01(C1518078k c1518078k, ThreadKey threadKey, MessageReactionNotification messageReactionNotification, MessageReactionNotificationHandlerImplementation messageReactionNotificationHandlerImplementation, String str, int i) throws IOException {
        Intent intentA01;
        PendingIntent pendingIntentA0B;
        Context context = messageReactionNotificationHandlerImplementation.A00;
        C126775xz c126775xz = (C126775xz) C273318u.A05(context, 100516);
        G4J g4j = (G4J) C273418w.A0D(messageReactionNotificationHandlerImplementation.A06);
        FbUserSession fbUserSession = messageReactionNotificationHandlerImplementation.A01;
        C24750yX.A0G(fbUserSession, 0);
        if (((C872844f) C273418w.A0D(g4j.A01)).A00(fbUserSession, messageReactionNotification)) {
            GEC gec = (GEC) C273418w.A0D(g4j.A02);
            intentA01 = ((PackageManager) C273418w.A0D(gec.A0B)).getLaunchIntentForPackage(((Context) gec.A00.get()).getPackageName());
            if (intentA01 == null) {
                pendingIntentA0B = null;
            }
            PendingIntent pendingIntentA0D = c126775xz.A0D(messageReactionNotification, str, i);
            c1518078k.A0A(pendingIntentA0B);
            c1518078k.A0B(pendingIntentA0D);
            c1518078k.A0M(true);
            ((C126535xZ) C273418w.A0D(messageReactionNotificationHandlerImplementation.A09)).A00(c1518078k, fbUserSession, threadKey, new C4MI(), null);
            ECI.A1D(c1518078k, (AnonymousClass531) C273318u.A05(context, 67054), messageReactionNotification, str, i);
            messageReactionNotification.A0A = true;
            ((MessagingNotification) messageReactionNotification).A00 = true;
            C5JQ.A00(fbUserSession, messageReactionNotificationHandlerImplementation.A0D, messageReactionNotification);
        }
        intentA01 = C122035or.A01(g4j.A03, threadKey);
        C24750yX.A0F(intentA01.setFlags(67108864));
        intentA01.putExtra("from_notification", true);
        intentA01.putExtra("trigger", "notification");
        if (AnonymousClass001.A1U(C273318u.A05(g4j.A00, 69053)) && !((GEC) C273418w.A0D(g4j.A02)).A05(fbUserSession, threadKey)) {
            intentA01.putExtra("prefer_chat_if_possible", true);
        }
        pendingIntentA0B = ((C126775xz) C273418w.A0D(g4j.A04)).A0B(intentA01, messageReactionNotification, str, i);
        PendingIntent pendingIntentA0D2 = c126775xz.A0D(messageReactionNotification, str, i);
        c1518078k.A0A(pendingIntentA0B);
        c1518078k.A0B(pendingIntentA0D2);
        c1518078k.A0M(true);
        ((C126535xZ) C273418w.A0D(messageReactionNotificationHandlerImplementation.A09)).A00(c1518078k, fbUserSession, threadKey, new C4MI(), null);
        ECI.A1D(c1518078k, (AnonymousClass531) C273318u.A05(context, 67054), messageReactionNotification, str, i);
        messageReactionNotification.A0A = true;
        ((MessagingNotification) messageReactionNotification).A00 = true;
        C5JQ.A00(fbUserSession, messageReactionNotificationHandlerImplementation.A0D, messageReactionNotification);
    }

    public static final boolean A02(ThreadSummary threadSummary, MessageReactionNotificationHandlerImplementation messageReactionNotificationHandlerImplementation) {
        return !((C78773lK) C273418w.A0D(messageReactionNotificationHandlerImplementation.A0A)).A05() || (threadSummary != null && ((C113985Wj) C273418w.A0D(messageReactionNotificationHandlerImplementation.A04)).A00(messageReactionNotificationHandlerImplementation.A01, threadSummary));
    }
}
