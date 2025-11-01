package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.threadmute.ThreadNotificationMuteDialogActivity;
import com.facebook.orca.R$drawable.C01892;
import java.util.Random;

/* renamed from: X.63o */
/* loaded from: classes4.dex */
public final class C1284963o {
    public C1Ae A00;
    public C273418w A01;

    public final C125735vu A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, MessagingNotification messagingNotification) {
        AbstractC93754aD.A1L(context, fbUserSession);
        return new C125725vt(((C126765xy) C273418w.A0D(this.A01)).A03(context, fbUserSession, threadKey, messagingNotification, C18M.A00(169)), context.getString(2132024689), C01892.orca_ic_like_action).A01();
    }

    public final C125735vu A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, MessagingNotification messagingNotification, boolean z) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(fbUserSession, 4);
        C125725vt c125725vt = new C125725vt(((C126765xy) C273418w.A0D(this.A01)).A03(context, fbUserSession, threadKey, messagingNotification, C18M.A00(6)), context.getResources().getString(2132029648), C01892.orca_ic_reply_action_big);
        C125745vv c125745vv = new C125745vv(C18N.A0G(), context.getResources().getString(2132029648), AbstractC76793hO.A00(66), AnonymousClass001.A0x(), null, 0, true);
        c125725vt.A00 = 1;
        c125725vt.A05 = false;
        c125725vt.A03(c125745vv);
        c125725vt.A02 = z;
        return c125725vt.A01();
    }

    public final C125735vu A02(Context context, ThreadKey threadKey, MessagingNotification messagingNotification) {
        PendingIntent pendingIntentA01;
        C24750yX.A0I(context, threadKey);
        C126765xy c126765xy = (C126765xy) C273418w.A0D(this.A01);
        Intent intentA0E = C18N.A0E(context, ThreadNotificationMuteDialogActivity.class);
        intentA0E.putExtra("thread_key", threadKey);
        intentA0E.putExtra("notification_type", messagingNotification.A02);
        try {
            C072409y c072409y = new C072409y();
            c072409y.A0D(intentA0E, context.getClassLoader());
            pendingIntentA01 = c072409y.A01(context, ((Random) C273418w.A0D(c126765xy.A05)).nextInt(), 134217728);
        } catch (SecurityException e) {
            AbstractC19000nL.A05("MessagingNotificationIntentFactory", e, "Failed to create pending intent for mute action");
            pendingIntentA01 = null;
        }
        return new C125725vt(pendingIntentA01, context.getString(2132028953), C01892.orca_ic_mute_action).A01();
    }
}
