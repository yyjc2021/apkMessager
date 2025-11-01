package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.JoinRequestNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.Random;

/* loaded from: classes7.dex */
public final class GKW {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C36611i3 A08;
    public C5JQ A09;
    public C126535xZ A0A;
    public C876846i A0B;
    public C40321pS A0C;
    public Map A0D;

    private final PendingIntent A00(ThreadKey threadKey, C5XY c5xy, MessagingNotification messagingNotification, UserKey userKey, String str, boolean z) {
        Intent intentPutExtra = AbstractC76803hP.A03().setAction("android.intent.action.VIEW").setFlags(67108864).setData(AbstractC93734aB.A0H(AbstractC76793hO.A00(159))).putExtra("from_notification", true).putExtra("thread_key", threadKey).putExtra("user_id", userKey.f3830id).putExtra(AbstractC76793hO.A00(137), z).putExtra(AbstractC76793hO.A00(168), c5xy).putExtra(AbstractC76793hO.A00(455), messagingNotification.A03());
        C24750yX.A0C(intentPutExtra);
        if (z) {
            C273418w.A0G(this.A07);
            if (C18N.A1X(C1CO.A05(this.A01), 72343467061356508L)) {
                intentPutExtra.putExtra(AbstractC76793hO.A00(607), true);
            }
        }
        C273418w.A0G(this.A07);
        if (C18N.A1X(AbstractC93734aB.A0o(this.A01, 0), 72343467061290971L)) {
            return ((C126775xz) C273418w.A0D(this.A05)).A0B(intentPutExtra, messagingNotification, str, 10031);
        }
        C072409y c072409y = new C072409y();
        c072409y.A08();
        c072409y.A09();
        Context context = this.A00;
        AbstractC93754aD.A15(context, intentPutExtra, c072409y);
        c072409y.A02 = true;
        c072409y.A03 = false;
        c072409y.A01 = "MESSENGER_JOIN_REQUEST";
        return c072409y.A01(context, ((Random) AbstractC272018e.A05(131137)).nextInt(), 268435456);
    }

    public static final void A01(Bitmap bitmap, GKW gkw, JoinRequestNotification joinRequestNotification) {
        PendingIntent pendingIntentA01;
        ThreadKey threadKey = joinRequestNotification.A00;
        Preconditions.checkNotNull(threadKey);
        String strA14 = AbstractC93734aB.A14(threadKey);
        PendingIntent pendingIntentA0D = ((C126775xz) C273418w.A0D(gkw.A05)).A0D(joinRequestNotification, strA14, 10031);
        C100474md c100474md = (C100474md) C273418w.A0D(gkw.A04);
        FbUserSession fbUserSession = gkw.A01;
        Context context = gkw.A00;
        C5V0 c5v0A02 = c100474md.A02(context, fbUserSession, joinRequestNotification, 10031);
        c5v0A02.A0K(joinRequestNotification.A04);
        Intent intentPutExtra = AbstractC76803hP.A03().setFlags(67108864).setAction("com.facebook.orca.notify.SECURE_VIEW").setData(AbstractC93734aB.A0H(AbstractC165597oP.A00(38))).putExtra(AbstractC165597oP.A00(19), threadKey).putExtra(AbstractC93724aA.A00(203), 1001);
        C24750yX.A0C(intentPutExtra);
        C273418w.A0G(gkw.A07);
        if (C18N.A1X(AbstractC93734aB.A0o(gkw.A01, 0), 72343467061290971L)) {
            pendingIntentA01 = ((C126775xz) C273418w.A0D(gkw.A05)).A0B(intentPutExtra, joinRequestNotification, strA14, 10031);
        } else {
            C072409y c072409y = new C072409y();
            c072409y.A08();
            c072409y.A0A();
            Context context2 = gkw.A00;
            AbstractC93754aD.A15(context2, intentPutExtra, c072409y);
            pendingIntentA01 = c072409y.A01(context2, ((Random) AbstractC272018e.A05(131137)).nextInt(), 268435456);
        }
        c5v0A02.A0A(pendingIntentA01);
        c5v0A02.A0B(pendingIntentA0D);
        c5v0A02.A0M(true);
        gkw.A08.A05(threadKey);
        UserKey userKey = joinRequestNotification.A02;
        Preconditions.checkNotNull(userKey);
        C24750yX.A0C(userKey);
        C5XY c5xy = joinRequestNotification.A01;
        PendingIntent pendingIntentA00 = gkw.A00(threadKey, c5xy, joinRequestNotification, userKey, strA14, true);
        PendingIntent pendingIntentA002 = gkw.A00(threadKey, c5xy, joinRequestNotification, userKey, strA14, false);
        c5v0A02.A0C(pendingIntentA00, context.getString(2132024535), 0);
        c5v0A02.A0C(pendingIntentA002, context.getString(2132024536), 0);
        c5v0A02.A0J(joinRequestNotification.A03);
        if (bitmap != null) {
            c5v0A02.A0D(bitmap);
        }
        gkw.A0A.A02(c5v0A02);
        ECI.A1D(c5v0A02, ECH.A0P(gkw.A06), joinRequestNotification, strA14, 10031);
        gkw.A09.A02(fbUserSession, joinRequestNotification);
        joinRequestNotification.A05 = true;
        ((MessagingNotification) joinRequestNotification).A00 = true;
    }

    public final synchronized void A02(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        ECH.A0P(this.A06).A09(threadKey.A0z(), 10031);
        this.A0D.remove(threadKey);
    }
}
