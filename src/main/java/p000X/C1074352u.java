package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.NewMessageNotification;

/* renamed from: X.52u */
/* loaded from: classes4.dex */
public final class C1074352u {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public C1074352u() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = C273318u.A01(contextA00, 67037);
        this.A04 = C273518x.A00(68774);
        this.A02 = C273518x.A00(69035);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A05 = C273318u.A01(contextA002, 67054);
        this.A06 = C273518x.A00(49665);
        this.A00 = C273518x.A00(65725);
        this.A03 = C273518x.A00(100476);
    }

    public static final String A00(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -2013462102) {
            if (iHashCode != -1820267889) {
                if (iHashCode == -1153779329 && str.equals("ThreadMuteDialogDismiss")) {
                    return "removed_by_thread_muted";
                }
            } else if (str.equals("ThreadDeleted")) {
                return "removed_by_thread_deleted";
            }
        } else if (str.equals("Logout")) {
            return "removed_by_user_logout";
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("notification_cancelled_because_%s", str);
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, int i) {
        String str3;
        C5RF c5rf;
        StatusBarNotification statusBarNotificationA00;
        Notification.BubbleMetadata.Builder builder;
        C0M4 c0m4 = this.A03.A00;
        ((C5RE) c0m4.get()).A00(fbUserSession, null, "clearNotificationWithSupportForBubbles", null, null, str2);
        switch (str2.hashCode()) {
            case -2013462102:
                str3 = "Logout";
                if (!str2.equals(str3)) {
                    if (!str2.equals("SMSNotDefault")) {
                        if (AbstractC40721qH.A00(((C1GO) this.A00.A00.get()).A0C())) {
                            ((C5RE) c0m4.get()).A00(fbUserSession, null, "clearNotificationWithSupportForBubbles", null, null, "activity is hosted in bubble");
                            return;
                        }
                        if (((C5RF) this.A02.A00.get()).A0B(fbUserSession, threadKey) || (statusBarNotificationA00 = ((C5RK) this.A06.A00.get()).A00(str, i)) == null) {
                            return;
                        }
                        Notification notification = statusBarNotificationA00.getNotification();
                        C24750yX.A0F(notification);
                        if ((notification.flags & 4096) != 0) {
                            if (C7UM.A00(notification)) {
                                return;
                            }
                            Notification.BubbleMetadata bubbleMetadata = notification.getBubbleMetadata();
                            if (bubbleMetadata == null) {
                                throw AnonymousClass001.A0P(ECE.A00(238));
                            }
                            String shortcutId = bubbleMetadata.getShortcutId();
                            if (shortcutId != null && shortcutId.length() != 0) {
                                String shortcutId2 = bubbleMetadata.getShortcutId();
                                C24750yX.A0F(shortcutId2);
                                builder = new Notification.BubbleMetadata.Builder(shortcutId2);
                            } else {
                                if (bubbleMetadata.getIntent() == null) {
                                    throw AnonymousClass001.A0P("BubbleMetadata#getIntent() cannot be null when BubbleMetadata#getShortcutId() is null or empty");
                                }
                                if (bubbleMetadata.getIcon() == null) {
                                    throw AnonymousClass001.A0P(ECE.A00(285));
                                }
                                PendingIntent intent = bubbleMetadata.getIntent();
                                C24750yX.A0F(intent);
                                Icon icon = bubbleMetadata.getIcon();
                                C24750yX.A0F(icon);
                                builder = new Notification.BubbleMetadata.Builder(intent, icon);
                            }
                            builder.setDesiredHeight(bubbleMetadata.getDesiredHeight()).setDeleteIntent(bubbleMetadata.getDeleteIntent()).setSuppressNotification(true).build();
                            Notification notificationBuild = Notification.Builder.recoverBuilder(context, notification).setBubbleMetadata(builder.build()).setOnlyAlertOnce(true).build();
                            C24750yX.A0C(notificationBuild);
                            AnonymousClass531.A00(notificationBuild, (AnonymousClass531) C273418w.A0D(this.A05), null, str, i);
                            return;
                        }
                    }
                }
                c5rf = (C5RF) C273418w.A0D(this.A02);
                if (((C48202Ak) C273418w.A0D(c5rf.A03)).A01()) {
                    MSL msl = (MSL) c5rf.A0C.AsH(threadKey.A0z());
                    if (msl != null) {
                        C5RF.A04(fbUserSession, msl, c5rf, A00(str2));
                    } else if (((C113995Wk) C273418w.A0D(c5rf.A0A)).A03(threadKey)) {
                        C112495Pa c112495Pa = (C112495Pa) C273418w.A0D(c5rf.A04);
                        String strA00 = A00(str2);
                        C56332fO c56332fOA05 = C56332fO.A05(C18P.A0J(fbUserSession));
                        if (C0JZ.A00(c56332fOA05)) {
                            C112495Pa.A03(c56332fOA05, fbUserSession, threadKey);
                            C112495Pa.A04(c56332fOA05, c112495Pa, strA00, 3);
                        }
                    }
                    c5rf.A0D.BUV(threadKey.A0z());
                }
                ((AnonymousClass530) C273418w.A0D(this.A04)).A00(str, i);
                return;
            case -1820267889:
                if (!str2.equals("ThreadDeleted")) {
                }
                c5rf = (C5RF) C273418w.A0D(this.A02);
                if (((C48202Ak) C273418w.A0D(c5rf.A03)).A01()) {
                }
                ((AnonymousClass530) C273418w.A0D(this.A04)).A00(str, i);
                return;
            case -1153779329:
                str3 = "ThreadMuteDialogDismiss";
                if (!str2.equals(str3)) {
                }
                c5rf = (C5RF) C273418w.A0D(this.A02);
                if (((C48202Ak) C273418w.A0D(c5rf.A03)).A01()) {
                }
                ((AnonymousClass530) C273418w.A0D(this.A04)).A00(str, i);
                return;
            case 519756302:
                str3 = "TincanToActMigration";
                if (!str2.equals(str3)) {
                }
                c5rf = (C5RF) C273418w.A0D(this.A02);
                if (((C48202Ak) C273418w.A0D(c5rf.A03)).A01()) {
                }
                ((AnonymousClass530) C273418w.A0D(this.A04)).A00(str, i);
                return;
        }
    }

    public final void A02(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(str, 3);
        Parcelable.Creator creator = NewMessageNotification.CREATOR;
        String strA0z = threadKey.A0z();
        C24750yX.A0C(strA0z);
        int iA00 = NewMessageNotification.A0O.A00(threadKey);
        if (((C48202Ak) this.A01.A00.get()).A01()) {
            A01(context, fbUserSession, threadKey, strA0z, str, iA00);
        } else {
            ((AnonymousClass530) this.A04.A00.get()).A00(strA0z, iA00);
        }
    }
}
