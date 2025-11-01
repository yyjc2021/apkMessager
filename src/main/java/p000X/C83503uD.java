package p000X;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$DecoratedCustomViewStyle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.plugins.notificationeventlistener.notifengagement.NotificationEngagementEventListener;
import com.facebook.messaging.notify.plugins.notificationeventlistener.survey.SurveyNotificationEventListener;
import com.facebook.messaging.notify.plugins.notificationeventlistener.wantratesurvey.WantRateSurveyNotificationEventListener;
import com.facebook.messaging.notify.survey.model.MessagingNotificationSurveyData;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.push.constants.PushProperty;
import com.facebook.systrace.Systrace;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.3uD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83503uD {
    public final C83513uE A00;

    public C83503uD(C83513uE c83513uE) {
        this.A00 = c83513uE;
    }

    public static C83503uD A00(FbUserSession fbUserSession) {
        return new C83503uD((C83513uE) C1Y5.A00("com_facebook_messaging_notify_plugins_interfaces_notificationeventlistener_NotificationEventListenerInterfaceSpec", "All", new Object[]{fbUserSession}));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a A[Catch: Exception -> 0x0074, all -> 0x007a, TRY_ENTER, TryCatch #3 {Exception -> 0x0074, blocks: (B:6:0x0023, B:8:0x002b, B:16:0x0045, B:18:0x0056, B:21:0x006d, B:22:0x0071, B:20:0x006a, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f), top: B:83:0x0023, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x022e A[Catch: all -> 0x0266, TryCatch #1 {all -> 0x0266, blocks: (B:3:0x0014, B:5:0x0019, B:19:0x0066, B:30:0x0088, B:27:0x007b, B:64:0x022a, B:65:0x022d, B:31:0x008b, B:35:0x0094, B:55:0x0215, B:61:0x021f, B:66:0x022e, B:68:0x0234, B:70:0x0244, B:71:0x024b, B:73:0x0251, B:6:0x0023, B:8:0x002b, B:16:0x0045, B:18:0x0056, B:21:0x006d, B:22:0x0071, B:20:0x006a, B:9:0x0030, B:11:0x0036, B:13:0x003a, B:14:0x003f, B:24:0x0075, B:25:0x0079, B:36:0x009c, B:38:0x00b9, B:40:0x00cd, B:42:0x00d9, B:43:0x00f0, B:45:0x013b, B:49:0x014d, B:51:0x016b, B:53:0x019a, B:54:0x0203, B:50:0x0164, B:46:0x0142, B:59:0x021d), top: B:82:0x0014, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0MK A01(Notification notification, String str, int i) {
        long j;
        int i2;
        long j2;
        boolean zA00;
        Boolean bool;
        Object obj;
        C83523uF c83523uF = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c83523uF.A0B;
        c1ye.A05("messaging.notify.notificationeventlistener.NotificationEventListenerInterfaceSpec", "onNotificationPreNotify");
        try {
            if (c83523uF.A04 == null) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A02("messaging.notify.notificationeventlistener.survey.SurveyNotificationEventListener");
                try {
                    try {
                        Boolean boolBZU = c83523uF.A0A.BZU("com.facebook.messaging.notify.plugins.notificationeventlistener.NotifyNotificationeventlistenerKillSwitch");
                        if (boolBZU != null) {
                            zA00 = boolBZU.booleanValue();
                        } else {
                            int i3 = C1Y5.A00;
                            zA00 = (AbstractC86193zp.A00 != i3 || (bool = AbstractC86193zp.A01) == null) ? AbstractC86193zp.A00(c1ye, atomicIntegerA15, i3) : bool.booleanValue();
                        }
                        if (zA00) {
                            FbUserSession fbUserSession = c83523uF.A09;
                            if (C18N.A1X(C1CO.A0A(fbUserSession), 36318419548649316L)) {
                                SurveyNotificationEventListener surveyNotificationEventListener = new SurveyNotificationEventListener();
                                surveyNotificationEventListener.A00 = fbUserSession;
                                surveyNotificationEventListener.A01 = C273518x.A00(68746);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c83523uF.A02 = surveyNotificationEventListener;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c83523uF.A04 = obj;
                            C18P.A17(c1ye);
                            if (c83523uF.A04 != C1Y5.A03) {
                                if (C83523uF.A01(c83523uF)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.notify.notificationeventlistener.debug.DebugNotificationEventListener", "onNotificationPreNotify");
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else if (C83523uF.A00(c83523uF)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.notify.notificationeventlistener.activenotificationstracker.ActiveNotificationsTrackerNotificationEventListener", "onNotificationPreNotify");
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            try {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.notify.notificationeventlistener.survey.SurveyNotificationEventListener", "onNotificationPreNotify");
                                try {
                                    SurveyNotificationEventListener surveyNotificationEventListener2 = c83523uF.A02;
                                    C5y3 c5y3 = (C5y3) C273418w.A0D(surveyNotificationEventListener2.A01);
                                    C24750yX.A0G(surveyNotificationEventListener2.A00, 0);
                                    String string = notification.extras.getString("extra_notification_push_id");
                                    C0MK c0mk = null;
                                    if (string != null) {
                                        C0M4 c0m4 = c5y3.A01.A00;
                                        MessagingNotificationSurveyData messagingNotificationSurveyData = (MessagingNotificationSurveyData) ((C126375x2) c0m4.get()).A02.get(string);
                                        if (messagingNotificationSurveyData != null) {
                                            boolean z = messagingNotificationSurveyData.A04;
                                            C126375x2 c126375x2 = (C126375x2) c0m4.get();
                                            if (z) {
                                                c126375x2.A01.remove(string);
                                                c126375x2.A02.remove(string);
                                                c0mk = new C0MK(notification, str, Integer.valueOf(i));
                                            } else {
                                                c126375x2.A01.put(string, notification);
                                                boolean z2 = messagingNotificationSurveyData.A03;
                                                Context contextA0D = C18N.A0D();
                                                C1518078k c1518078k = new C1518078k(notification, contextA0D);
                                                c1518078k.A0W.clear();
                                                c1518078k.A0N(true);
                                                RemoteViews remoteViews = new RemoteViews(contextA0D.getPackageName(), C01932._name_removed__res_0x7f1e012e);
                                                String string2 = notification.extras.getString("android.title");
                                                String string3 = notification.extras.getString("android.text");
                                                remoteViews.setTextViewText(R.id._name_removed__res_0x7f0b1707, string2);
                                                remoteViews.setTextViewText(R.id._name_removed__res_0x7f0b1681, string3);
                                                Icon largeIcon = notification.getLargeIcon();
                                                if (largeIcon != null) {
                                                    remoteViews.setImageViewIcon(R.id._name_removed__res_0x7f0b01bc, largeIcon);
                                                } else {
                                                    remoteViews.setViewVisibility(R.id._name_removed__res_0x7f0b01bc, 8);
                                                }
                                                remoteViews.setTextViewText(R.id._name_removed__res_0x7f0b126a, z2 ? contextA0D.getString(2132027438, contextA0D.getResources().getString(2132026101)) : contextA0D.getString(2132027440));
                                                remoteViews.setViewVisibility(R.id._name_removed__res_0x7f0b17fb, 8);
                                                remoteViews.setViewVisibility(R.id._name_removed__res_0x7f0b0f7d, 8);
                                                C126575xd c126575xd = new C126575xd();
                                                c126575xd.A05 &= -2;
                                                c1518078k.A0I(new NotificationCompat$DecoratedCustomViewStyle());
                                                c1518078k.A0F = remoteViews;
                                                c1518078k.A0E = remoteViews;
                                                c1518078k.A0G = remoteViews;
                                                c1518078k.A0K = null;
                                                c1518078k.A0H(c126575xd);
                                                if (!z2) {
                                                    Serializable serializable = notification.extras.getSerializable("extra_notification_data_map");
                                                    C24750yX.A0K(serializable, AbstractC44809L6o.A00(62));
                                                    HashMap map = (HashMap) serializable;
                                                    String string4 = contextA0D.getString(2132027441);
                                                    C0M4 c0m42 = c5y3.A00.A00;
                                                    C126765xy c126765xy = (C126765xy) c0m42.get();
                                                    String strValueOf = String.valueOf(i);
                                                    String strValueOf2 = String.valueOf(10137);
                                                    c1518078k.A0C(c126765xy.A04(contextA0D, messagingNotificationSurveyData, strValueOf, strValueOf2, str, map, true), string4, 0);
                                                    c1518078k.A0C(((C126765xy) c0m42.get()).A04(contextA0D, messagingNotificationSurveyData, strValueOf, strValueOf2, str, map, false), contextA0D.getString(2132027439), 0);
                                                    C273418w.A0G(c5y3.A02);
                                                    map.get("message_id");
                                                    map.get("sender_id");
                                                    map.get("delivery_id");
                                                }
                                                Notification notificationA06 = c1518078k.A06();
                                                C24750yX.A0C(notificationA06);
                                                c0mk = new C0MK(notificationA06, str, 10137);
                                            }
                                        }
                                    }
                                    C18P.A18(c1ye);
                                    return c0mk;
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i2 = 820237276;
                            }
                        }
                    } catch (Exception e2) {
                        c83523uF.A04 = C1Y5.A03;
                        throw e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i2 = -1763805368;
                }
            } else {
                if (c83523uF.A04 != C1Y5.A03) {
                }
            }
            C0CT.A00(j, i2);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x024c A[Catch: all -> 0x0367, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x0367, blocks: (B:79:0x01ff, B:81:0x0205, B:101:0x024c, B:117:0x027d, B:119:0x0283, B:146:0x02ef, B:150:0x02f8, B:154:0x02ff, B:159:0x0310, B:160:0x0316, B:105:0x0255, B:157:0x0308, B:82:0x020d, B:84:0x0216, B:85:0x021c, B:87:0x0220, B:89:0x0224, B:91:0x022d, B:93:0x0237, B:99:0x0246, B:107:0x025a, B:120:0x028b, B:122:0x0294, B:123:0x029a, B:125:0x029e, B:126:0x02a0, B:128:0x02a4, B:129:0x02aa, B:131:0x02ae, B:136:0x02ba, B:138:0x02c3, B:140:0x02cd, B:143:0x02e3, B:144:0x02e9, B:152:0x02fd), top: B:195:0x01ff, inners: #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0255 A[Catch: all -> 0x0367, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x0367, blocks: (B:79:0x01ff, B:81:0x0205, B:101:0x024c, B:117:0x027d, B:119:0x0283, B:146:0x02ef, B:150:0x02f8, B:154:0x02ff, B:159:0x0310, B:160:0x0316, B:105:0x0255, B:157:0x0308, B:82:0x020d, B:84:0x0216, B:85:0x021c, B:87:0x0220, B:89:0x0224, B:91:0x022d, B:93:0x0237, B:99:0x0246, B:107:0x025a, B:120:0x028b, B:122:0x0294, B:123:0x029a, B:125:0x029e, B:126:0x02a0, B:128:0x02a4, B:129:0x02aa, B:131:0x02ae, B:136:0x02ba, B:138:0x02c3, B:140:0x02cd, B:143:0x02e3, B:144:0x02e9, B:152:0x02fd), top: B:195:0x01ff, inners: #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x026d A[Catch: Exception -> 0x0370, all -> 0x0372, TryCatch #0 {Exception -> 0x0370, blocks: (B:9:0x0035, B:11:0x0046, B:13:0x005d, B:18:0x007f, B:20:0x0083, B:22:0x0087, B:24:0x009e, B:59:0x0150, B:61:0x0154, B:63:0x015c, B:65:0x0160, B:67:0x0164, B:69:0x018a, B:73:0x01a7, B:75:0x01ad, B:76:0x01c2, B:78:0x01c8, B:102:0x024f, B:111:0x0261, B:113:0x026d, B:116:0x0273, B:147:0x02f2, B:162:0x031a, B:164:0x0326, B:167:0x032b, B:161:0x0317, B:110:0x025e, B:169:0x0368, B:170:0x036b, B:70:0x018d, B:72:0x019e), top: B:185:0x0035, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0283 A[Catch: all -> 0x0367, TRY_LEAVE, TryCatch #8 {all -> 0x0367, blocks: (B:79:0x01ff, B:81:0x0205, B:101:0x024c, B:117:0x027d, B:119:0x0283, B:146:0x02ef, B:150:0x02f8, B:154:0x02ff, B:159:0x0310, B:160:0x0316, B:105:0x0255, B:157:0x0308, B:82:0x020d, B:84:0x0216, B:85:0x021c, B:87:0x0220, B:89:0x0224, B:91:0x022d, B:93:0x0237, B:99:0x0246, B:107:0x025a, B:120:0x028b, B:122:0x0294, B:123:0x029a, B:125:0x029e, B:126:0x02a0, B:128:0x02a4, B:129:0x02aa, B:131:0x02ae, B:136:0x02ba, B:138:0x02c3, B:140:0x02cd, B:143:0x02e3, B:144:0x02e9, B:152:0x02fd), top: B:195:0x01ff, inners: #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0317 A[Catch: Exception -> 0x0370, all -> 0x0372, DONT_GENERATE, TRY_ENTER, TryCatch #0 {Exception -> 0x0370, blocks: (B:9:0x0035, B:11:0x0046, B:13:0x005d, B:18:0x007f, B:20:0x0083, B:22:0x0087, B:24:0x009e, B:59:0x0150, B:61:0x0154, B:63:0x015c, B:65:0x0160, B:67:0x0164, B:69:0x018a, B:73:0x01a7, B:75:0x01ad, B:76:0x01c2, B:78:0x01c8, B:102:0x024f, B:111:0x0261, B:113:0x026d, B:116:0x0273, B:147:0x02f2, B:162:0x031a, B:164:0x0326, B:167:0x032b, B:161:0x0317, B:110:0x025e, B:169:0x0368, B:170:0x036b, B:70:0x018d, B:72:0x019e), top: B:185:0x0035, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0326 A[Catch: Exception -> 0x0370, all -> 0x0372, TryCatch #0 {Exception -> 0x0370, blocks: (B:9:0x0035, B:11:0x0046, B:13:0x005d, B:18:0x007f, B:20:0x0083, B:22:0x0087, B:24:0x009e, B:59:0x0150, B:61:0x0154, B:63:0x015c, B:65:0x0160, B:67:0x0164, B:69:0x018a, B:73:0x01a7, B:75:0x01ad, B:76:0x01c2, B:78:0x01c8, B:102:0x024f, B:111:0x0261, B:113:0x026d, B:116:0x0273, B:147:0x02f2, B:162:0x031a, B:164:0x0326, B:167:0x032b, B:161:0x0317, B:110:0x025e, B:169:0x0368, B:170:0x036b, B:70:0x018d, B:72:0x019e), top: B:185:0x0035, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0126 A[Catch: Exception -> 0x012b, all -> 0x0131, TryCatch #5 {Exception -> 0x012b, blocks: (B:29:0x00bc, B:31:0x00c4, B:39:0x00de, B:41:0x00f9, B:43:0x0108, B:45:0x0121, B:47:0x0128, B:46:0x0126, B:32:0x00c9, B:34:0x00cf, B:36:0x00d3, B:37:0x00d8), top: B:186:0x00bc, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Notification notification, MessagingNotification messagingNotification, String str, int i) {
        long j;
        int i2;
        final String strA01;
        Set setA04;
        String str2;
        Throwable th;
        long j2;
        Object obj;
        Object obj2;
        boolean zA0F;
        String strA0I;
        boolean zA00;
        Boolean bool;
        Object obj3;
        C83523uF c83523uF = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c83523uF.A0B;
        c1ye.A05("messaging.notify.notificationeventlistener.NotificationEventListenerInterfaceSpec", "onNotificationPosted");
        try {
            if (C83523uF.A01(c83523uF)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.notify.notificationeventlistener.debug.DebugNotificationEventListener", "onNotificationPosted");
                C18P.A18(c1ye);
            }
            try {
                if (C83523uF.A00(c83523uF)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.notify.notificationeventlistener.activenotificationstracker.ActiveNotificationsTrackerNotificationEventListener", "onNotificationPosted");
                    try {
                        C86203zr c86203zr = (C86203zr) C273418w.A0D(c83523uF.A00.A00);
                        if (i != 900010070) {
                            c86203zr.A02.put(new C86213zs(i, str), new C5JY(str, i, notification));
                            if (C86203zr.A01(c86203zr)) {
                                c86203zr.A03.put(new C86213zs(i, str), new C5JY(str, i, notification));
                            }
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C83523uF.A02(c83523uF)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.notify.notificationeventlistener.notifengagement.NotificationEngagementEventListener", "onNotificationPosted");
                    NotificationEngagementEventListener notificationEngagementEventListener = c83523uF.A01;
                    if (messagingNotification != null && !messagingNotification.A01) {
                        C273418w.A0G(notificationEngagementEventListener.A02);
                        FbUserSession fbUserSession = notificationEngagementEventListener.A00;
                        if (C18N.A1X(C1CO.A03(), 72342453448942375L)) {
                            ((C111525Ku) C273418w.A0D(notificationEngagementEventListener.A01)).A02(EnumC111545Kw.NOTIF_DISPLAYED, fbUserSession, messagingNotification, false);
                        }
                    }
                    C18P.A18(c1ye);
                }
                if (c83523uF.A05 == null) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A02("messaging.notify.notificationeventlistener.wantratesurvey.WantRateSurveyNotificationEventListener");
                    try {
                        try {
                            Boolean boolBZU = c83523uF.A0A.BZU("com.facebook.messaging.notify.plugins.notificationeventlistener.NotifyNotificationeventlistenerKillSwitch");
                            if (boolBZU != null) {
                                zA00 = boolBZU.booleanValue();
                            } else {
                                int i3 = C1Y5.A00;
                                zA00 = (AbstractC86193zp.A00 != i3 || (bool = AbstractC86193zp.A01) == null) ? AbstractC86193zp.A00(c1ye, atomicIntegerA15, i3) : bool.booleanValue();
                            }
                            if (zA00) {
                                FbUserSession fbUserSession2 = c83523uF.A09;
                                C24750yX.A0G(fbUserSession2, 0);
                                C272118f.A01(68768);
                                if (C18N.A1X(C1CO.A03(), 72342736916849726L) || C18N.A1X(C1CO.A03(), 72342736916718653L)) {
                                    WantRateSurveyNotificationEventListener wantRateSurveyNotificationEventListener = new WantRateSurveyNotificationEventListener();
                                    wantRateSurveyNotificationEventListener.A00 = fbUserSession2;
                                    wantRateSurveyNotificationEventListener.A01 = C273518x.A00(68768);
                                    wantRateSurveyNotificationEventListener.A02 = C273518x.A00(82518);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c83523uF.A03 = wantRateSurveyNotificationEventListener;
                                    obj3 = C1Y5.A02;
                                } else {
                                    obj3 = C1Y5.A03;
                                }
                                c83523uF.A05 = obj3;
                                C18P.A17(c1ye);
                            }
                        } catch (Exception e2) {
                            c83523uF.A05 = C1Y5.A03;
                            throw e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i2 = -1763805368;
                        C0CT.A00(j, i2);
                        throw th;
                    }
                }
                if (c83523uF.A05 != C1Y5.A03) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.notify.notificationeventlistener.wantratesurvey.WantRateSurveyNotificationEventListener", "onNotificationPosted");
                    final WantRateSurveyNotificationEventListener wantRateSurveyNotificationEventListener2 = c83523uF.A03;
                    if (messagingNotification != null && (strA01 = C111565Ky.A00.A01(messagingNotification)) != null) {
                        PushProperty pushProperty = messagingNotification.A03;
                        final String str3 = pushProperty != null ? pushProperty.A0C : null;
                        try {
                            wantRateSurveyNotificationEventListener2.A01.get();
                            String strBGD = ((MobileConfigUnsafeContext) C1CO.A05(wantRateSurveyNotificationEventListener2.A00)).BGD(72905686870655461L);
                            C24750yX.A0C(strBGD);
                            JSONObject jSONObjectOptJSONObject = new JSONObject(strBGD).optJSONObject("m4a_notif_type_to_config_id");
                            if (jSONObjectOptJSONObject == null) {
                                setA04 = C18170lm.A00;
                            } else {
                                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                C24750yX.A0C(itKeys);
                                setA04 = C09O.A04(C0K9.A0C(itKeys));
                            }
                        } catch (Exception e3) {
                            C18960nH.A0Q("WantRateSurveyNotificationEventListener", e3, "Failed to parse m4a_notif_type_to_config_id from SiteVar");
                            setA04 = C18170lm.A00;
                        }
                        if (setA04.isEmpty()) {
                            C27749D2k.A00(C4SK.NOTIFICATION_SAVE_FAILURE, (C27749D2k) C273418w.A0D(wantRateSurveyNotificationEventListener2.A02), 2L, strA01, str3);
                        } else if (setA04.contains(strA01)) {
                            C27749D2k.A00(C4SK.NOTIFICATION_SAVE_ATTEMPT, (C27749D2k) C273418w.A0D(wantRateSurveyNotificationEventListener2.A02), null, strA01, str3);
                            FbUserSession fbUserSession3 = wantRateSurveyNotificationEventListener2.A00;
                            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession3, 81924);
                            C47699Mmj c47699Mmj = (C47699Mmj) C1Y5.A00("com_facebook_messaging_notify_wantratesurvey_plugins_interfaces_contentprovider_NotificationContentProviderInterfaceSpec", "All", new Object[]{fbUserSession3, messagingNotification, notification});
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C0Kf c0Kf = C2TA.A01;
                            C48172MvF c48172MvF = c47699Mmj.A00;
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye2 = c48172MvF.A05;
                            c1ye2.A05("messaging.notify.wantratesurvey.contentprovider.NotificationContentProviderInterfaceSpec", "getTitle");
                            try {
                                if (C48172MvF.A00(c48172MvF)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye2.A04("messaging.notify.wantratesurvey.groups.contentprovider.GroupsNotificationContentProviderImpl", "getTitle");
                                    try {
                                        try {
                                            Bundle bundle = c48172MvF.A04.A00.extras;
                                            str2 = null;
                                            Object obj4 = bundle != null ? bundle.get("android.title") : null;
                                            if (obj4 instanceof String) {
                                                strA0I = (String) obj4;
                                                if (strA0I != null && AbstractC18130li.A0V(strA0I, ":", false) && !AbstractC18130li.A0Q(AbstractC18130li.A0I(strA0I, ":", strA0I))) {
                                                    strA0I = AbstractC18130li.A0I(strA0I, ":", strA0I);
                                                    if (!AbstractC18130li.A0Q(strA0I)) {
                                                    }
                                                    if (c0Kf.test(str2)) {
                                                        C18P.A18(c1ye2);
                                                        c1ye2.A00();
                                                        obj2 = notification.extras.get("android.title");
                                                        if (obj2 instanceof String) {
                                                        }
                                                        str2 = "Messenger";
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye2 = c48172MvF.A05;
                                                        c1ye2.A05("messaging.notify.wantratesurvey.contentprovider.NotificationContentProviderInterfaceSpec", "getContent");
                                                        if (C48172MvF.A00(c48172MvF)) {
                                                        }
                                                    } else {
                                                        C18P.A18(c1ye2);
                                                        c1ye2.A00();
                                                        if (str2 == null) {
                                                            obj2 = notification.extras.get("android.title");
                                                            if (obj2 instanceof String) {
                                                                str2 = (String) obj2;
                                                            }
                                                            str2 = "Messenger";
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye2 = c48172MvF.A05;
                                                            c1ye2.A05("messaging.notify.wantratesurvey.contentprovider.NotificationContentProviderInterfaceSpec", "getContent");
                                                            if (C48172MvF.A00(c48172MvF)) {
                                                                obj = notification.extras.get("android.text");
                                                                if (obj instanceof String) {
                                                                }
                                                            } else {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye2.A04("messaging.notify.wantratesurvey.groups.contentprovider.GroupsNotificationContentProviderImpl", "getContent");
                                                                try {
                                                                    try {
                                                                        Notification notification2 = c48172MvF.A04.A00;
                                                                        Bundle bundle2 = notification2.extras;
                                                                        Object obj5 = bundle2 != null ? bundle2.get("android.title") : null;
                                                                        String str4 = obj5 instanceof String ? (String) obj5 : null;
                                                                        Bundle bundle3 = notification2.extras;
                                                                        Object obj6 = bundle3 != null ? bundle3.get("android.text") : null;
                                                                        String strA0k = obj6 instanceof String ? (String) obj6 : null;
                                                                        if (str4 != null && AbstractC18130li.A0V(str4, ":", false) && !AbstractC18130li.A0Q(AbstractC18130li.A0I(str4, ":", str4))) {
                                                                            String string = AbstractC18130li.A0A(AbstractC18130li.A0H(str4, ":", "")).toString();
                                                                            if (string.length() > 0 && strA0k != null) {
                                                                                strA0k = AbstractC10760Rg.A0k(string, ": ", strA0k);
                                                                            }
                                                                        }
                                                                        if (c0Kf.test(strA0k)) {
                                                                            C18P.A18(c1ye2);
                                                                            c1ye2.A00();
                                                                            if (strA0k == null) {
                                                                                obj = notification.extras.get("android.text");
                                                                                if ((obj instanceof String) && (strA0k = (String) obj) != null) {
                                                                                }
                                                                            }
                                                                            C5Y4 c5y4 = (C5Y4) C273418w.A0D(c273418wA02);
                                                                            wantRateSurveyNotificationEventListener2.A01.get();
                                                                            C24750yX.A0G(fbUserSession3, 0);
                                                                            long jA0B = C18N.A0B(C1CO.A03(), 72624211893683788L);
                                                                            MailboxCallback mailboxCallback = new MailboxCallback() { // from class: X.4Ws
                                                                                @Override // com.facebook.msys.mca.MailboxCallback
                                                                                public /* bridge */ /* synthetic */ void onCompletion(Object obj7) {
                                                                                    C27749D2k c27749D2k;
                                                                                    Long lValueOf;
                                                                                    C4SK c4sk;
                                                                                    MailboxNullable mailboxNullable = (MailboxNullable) obj7;
                                                                                    C24750yX.A0G(mailboxNullable, 0);
                                                                                    Number number = (Number) mailboxNullable.value;
                                                                                    if (number != null) {
                                                                                        WantRateSurveyNotificationEventListener wantRateSurveyNotificationEventListener3 = wantRateSurveyNotificationEventListener2;
                                                                                        String str5 = strA01;
                                                                                        String str6 = str3;
                                                                                        if (number.equals(0)) {
                                                                                            c27749D2k = (C27749D2k) C273418w.A0D(wantRateSurveyNotificationEventListener3.A02);
                                                                                            lValueOf = Long.valueOf(number.longValue());
                                                                                            c4sk = C4SK.NOTIFICATION_SAVE_SUCCESS;
                                                                                        } else {
                                                                                            if (!number.equals(1)) {
                                                                                                return;
                                                                                            }
                                                                                            c27749D2k = (C27749D2k) C273418w.A0D(wantRateSurveyNotificationEventListener3.A02);
                                                                                            lValueOf = Long.valueOf(number.longValue());
                                                                                            c4sk = C4SK.NOTIFICATION_SAVE_FAILURE;
                                                                                        }
                                                                                        C27749D2k.A00(c4sk, c27749D2k, lValueOf, str5, str6);
                                                                                    }
                                                                                }
                                                                            };
                                                                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c5y4.mMailboxApiHandleMetaProvider.ARm(0);
                                                                            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                                                                            mailboxFutureImpl.D4A(mailboxCallback);
                                                                            C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new C59051ThQ(mailboxFutureImpl, c5y4, str3, str2, strA0k, strA01, jA0B), false);
                                                                        } else {
                                                                            C18P.A18(c1ye2);
                                                                            obj = notification.extras.get("android.text");
                                                                            if (obj instanceof String) {
                                                                                C5Y4 c5y42 = (C5Y4) C273418w.A0D(c273418wA02);
                                                                                wantRateSurveyNotificationEventListener2.A01.get();
                                                                                C24750yX.A0G(fbUserSession3, 0);
                                                                                long jA0B2 = C18N.A0B(C1CO.A03(), 72624211893683788L);
                                                                                MailboxCallback mailboxCallback2 = new MailboxCallback() { // from class: X.4Ws
                                                                                    @Override // com.facebook.msys.mca.MailboxCallback
                                                                                    public /* bridge */ /* synthetic */ void onCompletion(Object obj7) {
                                                                                        C27749D2k c27749D2k;
                                                                                        Long lValueOf;
                                                                                        C4SK c4sk;
                                                                                        MailboxNullable mailboxNullable = (MailboxNullable) obj7;
                                                                                        C24750yX.A0G(mailboxNullable, 0);
                                                                                        Number number = (Number) mailboxNullable.value;
                                                                                        if (number != null) {
                                                                                            WantRateSurveyNotificationEventListener wantRateSurveyNotificationEventListener3 = wantRateSurveyNotificationEventListener2;
                                                                                            String str5 = strA01;
                                                                                            String str6 = str3;
                                                                                            if (number.equals(0)) {
                                                                                                c27749D2k = (C27749D2k) C273418w.A0D(wantRateSurveyNotificationEventListener3.A02);
                                                                                                lValueOf = Long.valueOf(number.longValue());
                                                                                                c4sk = C4SK.NOTIFICATION_SAVE_SUCCESS;
                                                                                            } else {
                                                                                                if (!number.equals(1)) {
                                                                                                    return;
                                                                                                }
                                                                                                c27749D2k = (C27749D2k) C273418w.A0D(wantRateSurveyNotificationEventListener3.A02);
                                                                                                lValueOf = Long.valueOf(number.longValue());
                                                                                                c4sk = C4SK.NOTIFICATION_SAVE_FAILURE;
                                                                                            }
                                                                                            C27749D2k.A00(c4sk, c27749D2k, lValueOf, str5, str6);
                                                                                        }
                                                                                    }
                                                                                };
                                                                                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c5y42.mMailboxApiHandleMetaProvider.ARm(0);
                                                                                MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                                                                                mailboxFutureImpl2.D4A(mailboxCallback2);
                                                                                C18P.A1A(mailboxFutureImpl2, interfaceExecutorC879147rARm2, new C59051ThQ(mailboxFutureImpl2, c5y42, str3, str2, strA0k, strA01, jA0B2), false);
                                                                            }
                                                                        }
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        j2 = c1ye2.A00;
                                                                        if (!Systrace.A0F(j2)) {
                                                                            throw th;
                                                                        }
                                                                        C0CT.A00(j2, 820237276);
                                                                        throw th;
                                                                    }
                                                                } catch (Exception e4) {
                                                                    throw e4;
                                                                }
                                                            }
                                                        }
                                                        if (str2 == null) {
                                                            str2 = "Messenger";
                                                        }
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye2 = c48172MvF.A05;
                                                        c1ye2.A05("messaging.notify.wantratesurvey.contentprovider.NotificationContentProviderInterfaceSpec", "getContent");
                                                        if (C48172MvF.A00(c48172MvF)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                strA0I = null;
                                            }
                                            str2 = strA0I;
                                            if (c0Kf.test(str2)) {
                                            }
                                        } finally {
                                            th = th;
                                            if (!zA0F) {
                                            }
                                            C0CT.A00(j2, 820237276);
                                            throw th;
                                        }
                                    } catch (Exception e5) {
                                        throw e5;
                                    }
                                } else {
                                    c1ye2.A00();
                                    obj2 = notification.extras.get("android.title");
                                    if (obj2 instanceof String) {
                                    }
                                    str2 = "Messenger";
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye2 = c48172MvF.A05;
                                    c1ye2.A05("messaging.notify.wantratesurvey.contentprovider.NotificationContentProviderInterfaceSpec", "getContent");
                                    if (C48172MvF.A00(c48172MvF)) {
                                    }
                                }
                            } finally {
                                c1ye2.A00();
                            }
                        }
                    }
                    C18P.A18(c1ye);
                }
            } catch (Throwable th4) {
                th = th4;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i2 = 820237276;
                C0CT.A00(j, i2);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A03(String str, int i) {
        C83523uF c83523uF = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c83523uF.A0B;
        c1ye.A05("messaging.notify.notificationeventlistener.NotificationEventListenerInterfaceSpec", "onNotificationCancelled");
        try {
            if (C83523uF.A01(c83523uF)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.notify.notificationeventlistener.debug.DebugNotificationEventListener", "onNotificationCancelled");
                long j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            }
            if (C83523uF.A00(c83523uF)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.notify.notificationeventlistener.activenotificationstracker.ActiveNotificationsTrackerNotificationEventListener", "onNotificationCancelled");
                try {
                    try {
                        ((C86203zr) c83523uF.A00.A00.A00.get()).A02(str, i);
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(String str, HashMap map, int i) {
        long j;
        Notification notification;
        boolean zA0F;
        C83523uF c83523uF = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c83523uF.A0B;
        c1ye.A05("messaging.notify.notificationeventlistener.NotificationEventListenerInterfaceSpec", "onNotificationClicked");
        try {
            if (C83523uF.A01(c83523uF)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.notify.notificationeventlistener.debug.DebugNotificationEventListener", "onNotificationClicked");
                long j2 = c1ye.A00;
                if (Systrace.A0F(j2)) {
                    C0CT.A00(j2, 820237276);
                }
            }
            if (!C83523uF.A00(c83523uF)) {
                if (C83523uF.A02(c83523uF)) {
                }
                return;
            }
            try {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.notify.notificationeventlistener.activenotificationstracker.ActiveNotificationsTrackerNotificationEventListener", "onNotificationClicked");
                try {
                    C273418w c273418w = c83523uF.A00.A00;
                    if (i == 900010070) {
                        C0M4 c0m4 = c273418w.A00;
                        Iterator it = C86203zr.A00(((C86203zr) c0m4.get()).A02).iterator();
                        while (it.hasNext()) {
                            C5JY c5jy = (C5JY) it.next();
                            if (AbstractC93724aA.A00(633).equals(c5jy.A01.getGroup())) {
                                ((C86203zr) c0m4.get()).A02(c5jy.A02, c5jy.A00);
                            }
                        }
                    } else {
                        C0M4 c0m42 = c273418w.A00;
                        C5JY c5jy2 = (C5JY) ((C86203zr) c0m42.get()).A02.get(new C86213zs(i, str));
                        if (c5jy2 != null && (c5jy2.A01.flags & 16) != 0) {
                            C86203zr c86203zr = (C86203zr) c0m42.get();
                            C5JY c5jy3 = (C5JY) c86203zr.A02.remove(new C86213zs(i, str));
                            if (C86203zr.A01(c86203zr) && (c5jy3 == null || (notification = c5jy3.A01) == null || notification.contentIntent == null)) {
                                c86203zr.A03.remove(new C86213zs(i, str));
                            }
                        }
                    }
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, 820237276);
                    }
                    if (C83523uF.A02(c83523uF)) {
                        try {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.notify.notificationeventlistener.notifengagement.NotificationEngagementEventListener", "onNotificationClicked");
                            try {
                                NotificationEngagementEventListener notificationEngagementEventListener = c83523uF.A01;
                                if (map != null) {
                                    notificationEngagementEventListener.A02.A00.get();
                                    FbUserSession fbUserSession = notificationEngagementEventListener.A00;
                                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342453448942375L)) {
                                        EnumC110885Ia enumC110885IaA00 = AbstractC156347Uu.A00((String) map.get(Property.SYMBOL_Z_ORDER_SOURCE));
                                        boolean z = Boolean.parseBoolean((String) map.get("is_sync_path_channel"));
                                        String str2 = (String) map.get("push_id");
                                        String str3 = (String) map.get("message_id");
                                        String str4 = (String) map.get("push_infra_notif_id");
                                        String str5 = (String) map.get("sender_id");
                                        Long lValueOf = str5 != null ? Long.valueOf(Long.parseLong(str5)) : null;
                                        String str6 = (String) map.get("consistent_thread_fbid");
                                        Long lValueOf2 = str6 != null ? Long.valueOf(Long.parseLong(str6)) : null;
                                        if (enumC110885IaA00 == EnumC110885Ia.A03) {
                                            String str7 = (String) map.get("render_type");
                                            long j4 = str7 != null ? Long.parseLong(str7) : -1L;
                                            ((C111525Ku) notificationEngagementEventListener.A01.A00.get()).A01(EnumC111545Kw.NOTIF_CLICKED, z ? EnumC111555Kx.SYNC : EnumC111555Kx.PUSH, C63z.A00(Long.valueOf(j4)), lValueOf, lValueOf2, str2, str3, str4, AbstractC10760Rg.A0V("e2ee-", (int) j4));
                                        } else {
                                            String str8 = (String) map.get("message_type_id");
                                            int i2 = str8 != null ? Integer.parseInt(str8) : 1;
                                            EnumC56258RzA enumC56258RzAA00 = AbstractC56259RzB.A00(Integer.valueOf(i2));
                                            String str9 = (String) map.get("unified_notif_type");
                                            ((C111525Ku) notificationEngagementEventListener.A01.A00.get()).A00(enumC56258RzAA00, EnumC111545Kw.NOTIF_CLICKED, (enumC110885IaA00 == EnumC110885Ia.A0M || z) ? EnumC111555Kx.SYNC : EnumC111555Kx.PUSH, fbUserSession, lValueOf, lValueOf2, str2, str3, str4, str9, C111565Ky.A00(i2, str9, (String) map.get("thread_key_type")));
                                        }
                                    }
                                }
                                if (zA0F) {
                                    C0CT.A00(c1ye.A00, 820237276);
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } finally {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    }
                    return;
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
            }
            C0CT.A00(j, 820237276);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
