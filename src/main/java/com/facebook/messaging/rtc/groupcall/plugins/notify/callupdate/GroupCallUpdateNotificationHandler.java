package com.facebook.messaging.rtc.groupcall.plugins.notify.callupdate;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.app.NotificationCompat$BigTextStyle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.rtc.groupcall.notify.GroupCallUpdateNotification;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import java.util.Random;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass531;
import p000X.C072409y;
import p000X.C100474md;
import p000X.C122035or;
import p000X.C125725vt;
import p000X.C125735vu;
import p000X.C125745vv;
import p000X.C126775xz;
import p000X.C1518078k;
import p000X.C18M;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C4UQ;
import p000X.C5V0;
import p000X.ECG;
import p000X.ECH;
import p000X.ECI;
import p000X.EnumC28021Bz;

/* loaded from: classes7.dex */
public final class GroupCallUpdateNotificationHandler {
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

    private final PendingIntent A00(Context context, ThreadKey threadKey, ThreadSummary threadSummary, GroupCallUpdateNotification groupCallUpdateNotification, String str) {
        C4UQ c4uq = (C4UQ) C273418w.A0D(this.A03);
        boolean z = groupCallUpdateNotification.A06;
        Intent intentA00 = c4uq.A00(threadKey, threadSummary, str, groupCallUpdateNotification.A02, null, z);
        intentA00.setPackage(context.getPackageName());
        intentA00.addCategory("android.intent.category.DEFAULT");
        return ((C126775xz) C273418w.A0D(this.A08)).A0C(intentA00, groupCallUpdateNotification, groupCallUpdateNotification.A04(C18N.A1X(C273418w.A09(this.A05), 36316598483102987L)), z ? "MESSENGER_VIDEO_CALL" : "MESSENGER_AUDIO_CALL", null, 10088);
    }

    private final C125735vu A01(Context context, ThreadKey threadKey, GroupCallUpdateNotification groupCallUpdateNotification) {
        Intent intentA05 = ((C122035or) C273418w.A0D(this.A06)).A05(threadKey, EnumC28021Bz.A24);
        intentA05.putExtra("from_notification", true);
        intentA05.setAction(C18M.A00(6));
        intentA05.putExtra("notification_id", 10088);
        C273418w.A0G(this.A05);
        intentA05.putExtra("notification_tag", groupCallUpdateNotification.A04(C18N.A1X(C1CO.A08(), 36316598483102987L)));
        intentA05.putExtra("notification_type", ((MessagingNotification) groupCallUpdateNotification).A02);
        int iNextInt = new Random().nextInt();
        C072409y c072409y = new C072409y();
        c072409y.A0C(intentA05);
        c072409y.A0A();
        c072409y.A08();
        C125725vt c125725vt = new C125725vt(c072409y.A01(context, iNextInt, 268435456), context.getResources().getString(2132029648), 0);
        C125745vv c125745vv = new C125745vv(C18N.A0G(), ECG.A0v(context, 2132029648), AbstractC76793hO.A00(66), AnonymousClass001.A0x(), null, 0, true);
        c125725vt.A02 = false;
        c125725vt.A03(c125745vv);
        return c125725vt.A01();
    }

    private final C1518078k A02(Context context, Bitmap bitmap, FbUserSession fbUserSession, GroupCallUpdateNotification groupCallUpdateNotification) {
        C5V0 c5v0A02 = ((C100474md) C273418w.A0D(this.A07)).A02(context, fbUserSession, groupCallUpdateNotification, 10088);
        String str = groupCallUpdateNotification.A01;
        c5v0A02.A0L(str);
        c5v0A02.A09(C273418w.A00(this.A04));
        c5v0A02.A0g = true;
        NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = new NotificationCompat$BigTextStyle();
        notificationCompat$BigTextStyle.A0A(str);
        c5v0A02.A0I(notificationCompat$BigTextStyle);
        C1518078k.A04(c5v0A02, this.A09);
        c5v0A02.A0K(groupCallUpdateNotification.A04);
        ((C1518078k) c5v0A02).A03 = 1;
        c5v0A02.A07(2);
        c5v0A02.A0M(true);
        c5v0A02.A0D(bitmap);
        c5v0A02.A0J(str);
        return c5v0A02;
    }

    public static final void A03(Context context, Bitmap bitmap, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, GroupCallUpdateNotification groupCallUpdateNotification, GroupCallUpdateNotificationHandler groupCallUpdateNotificationHandler) {
        String str;
        String str2;
        boolean z;
        String str3 = groupCallUpdateNotification.A05;
        int iHashCode = str3.hashCode();
        if (iHashCode != 612276834) {
            if (iHashCode == 1505216578) {
                if (str3.equals("missed_group_call")) {
                    C1518078k c1518078kA02 = groupCallUpdateNotificationHandler.A02(context, bitmap, fbUserSession, groupCallUpdateNotification);
                    Uri uriA09 = ((C122035or) C273418w.A0D(groupCallUpdateNotificationHandler.A06)).A09(threadKey);
                    C24750yX.A0C(uriA09);
                    Intent intentA0D = AbstractC93734aB.A0D(uriA09);
                    intentA0D.setFlags(67108864);
                    z = true;
                    intentA0D.putExtra("from_notification", true);
                    intentA0D.addCategory("android.intent.category.DEFAULT");
                    C126775xz c126775xz = (C126775xz) C273418w.A0D(groupCallUpdateNotificationHandler.A08);
                    C273418w.A0G(groupCallUpdateNotificationHandler.A05);
                    PendingIntent pendingIntentA0B = c126775xz.A0B(intentA0D, groupCallUpdateNotification, groupCallUpdateNotification.A04(C18N.A1X(C1CO.A08(), 36316598483102987L)), 10088);
                    if (pendingIntentA0B != null) {
                        c1518078kA02.A0A(pendingIntentA0B);
                    }
                    c1518078kA02.A08(C01892.voip_titlebar_button_icon_missed_white);
                    c1518078kA02.A01 = context.getColor(C01872._name_removed__res_0x7f180302);
                    C273418w.A0G(groupCallUpdateNotificationHandler.A05);
                    String strBGK = ((MobileConfigUnsafeContext) C1CO.A08()).BGK(C18N.A0F(context), 2132029645, 1189801053043098586L);
                    C24750yX.A0C(strBGK);
                    PendingIntent pendingIntentA00 = groupCallUpdateNotificationHandler.A00(context, threadKey, threadSummary, groupCallUpdateNotification, "multiway_callback_missed_group_call");
                    C125735vu c125735vuA01 = pendingIntentA00 == null ? null : new C125725vt(pendingIntentA00, strBGK, 0).A01();
                    C125735vu c125735vuA012 = groupCallUpdateNotificationHandler.A01(context, threadKey, groupCallUpdateNotification);
                    if (c125735vuA01 != null) {
                        c1518078kA02.A0G(c125735vuA01);
                    }
                    c1518078kA02.A0G(c125735vuA012);
                    AnonymousClass531 anonymousClass531A0P = ECH.A0P(groupCallUpdateNotificationHandler.A0B);
                    C273418w.A0G(groupCallUpdateNotificationHandler.A05);
                    ECI.A1D(c1518078kA02, anonymousClass531A0P, groupCallUpdateNotification, groupCallUpdateNotification.A04(C1CO.A0C(36316598483102987L)), 10088);
                    groupCallUpdateNotification.A07 = z;
                }
                return;
            }
            if (iHashCode != 1832981686 || !str3.equals("incoming_group_call_ringout")) {
                return;
            }
            str = "multiway_ringing_timeout_group_call_main";
            str2 = "multiway_ringing_timeout_group_call_action";
        } else {
            if (!str3.equals("group_ongoing_call")) {
                return;
            }
            str = "multiway_join_ongoing_group_call_main";
            str2 = "multiway_ongoing_group_call_join_action";
        }
        C1518078k c1518078kA022 = groupCallUpdateNotificationHandler.A02(context, bitmap, fbUserSession, groupCallUpdateNotification);
        PendingIntent pendingIntentA002 = groupCallUpdateNotificationHandler.A00(context, threadKey, threadSummary, groupCallUpdateNotification, str);
        if (pendingIntentA002 != null) {
            c1518078kA022.A0A(pendingIntentA002);
            C273418w.A0G(groupCallUpdateNotificationHandler.A05);
            String strBGK2 = ((MobileConfigUnsafeContext) C1CO.A08()).BGK(C18N.A0F(context), 2132029646, 1189801053043033049L);
            C24750yX.A0C(strBGK2);
            PendingIntent pendingIntentA003 = groupCallUpdateNotificationHandler.A00(context, threadKey, threadSummary, groupCallUpdateNotification, str2);
            C125735vu c125735vuA013 = pendingIntentA003 == null ? null : new C125725vt(pendingIntentA003, strBGK2, 0).A01();
            C125735vu c125735vuA014 = groupCallUpdateNotificationHandler.A01(context, threadKey, groupCallUpdateNotification);
            if (c125735vuA013 != null) {
                c1518078kA022.A0G(c125735vuA013);
            }
            c1518078kA022.A0G(c125735vuA014);
            ECI.A1D(c1518078kA022, ECH.A0P(groupCallUpdateNotificationHandler.A0B), groupCallUpdateNotification, groupCallUpdateNotification.A04(C18N.A1X(C273418w.A09(groupCallUpdateNotificationHandler.A05), 36316598483102987L)), 10088);
            z = true;
            groupCallUpdateNotification.A07 = z;
        }
    }
}
