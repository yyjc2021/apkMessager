package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.plugins.notificationeventlistener.activenotificationstracker.ActiveNotificationsTrackerNotificationEventListener;
import com.facebook.messaging.notify.plugins.notificationeventlistener.notifengagement.NotificationEngagementEventListener;
import com.facebook.messaging.notify.plugins.notificationeventlistener.survey.SurveyNotificationEventListener;
import com.facebook.messaging.notify.plugins.notificationeventlistener.wantratesurvey.WantRateSurveyNotificationEventListener;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.3uF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83523uF {
    public ActiveNotificationsTrackerNotificationEventListener A00;
    public NotificationEngagementEventListener A01;
    public SurveyNotificationEventListener A02;
    public WantRateSurveyNotificationEventListener A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public final FbUserSession A09;
    public final C4H2 A0A = C1Y9.A02;
    public final C1YE A0B = C1YE.A01;

    public C83523uF(FbUserSession fbUserSession) {
        this.A09 = fbUserSession;
    }

    public static boolean A00(C83523uF c83523uF) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c83523uF.A06 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c83523uF.A0B;
            c1ye.A02("messaging.notify.notificationeventlistener.activenotificationstracker.ActiveNotificationsTrackerNotificationEventListener");
            try {
                try {
                    Boolean boolBZU = c83523uF.A0A.BZU("com.facebook.messaging.notify.plugins.notificationeventlistener.NotifyNotificationeventlistenerKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC86193zp.A00 != i || (bool = AbstractC86193zp.A01) == null) ? AbstractC86193zp.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c83523uF.A00 = new ActiveNotificationsTrackerNotificationEventListener();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c83523uF.A06 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c83523uF.A06 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c83523uF.A06 != C1Y5.A03;
    }

    public static boolean A01(C83523uF c83523uF) {
        boolean zA00;
        Boolean bool;
        if (c83523uF.A07 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c83523uF.A0B;
            c1ye.A02("messaging.notify.notificationeventlistener.debug.DebugNotificationEventListener");
            try {
                try {
                    Boolean boolBZU = c83523uF.A0A.BZU("com.facebook.messaging.notify.plugins.notificationeventlistener.NotifyNotificationeventlistenerKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC86193zp.A00 != i || (bool = AbstractC86193zp.A01) == null) ? AbstractC86193zp.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c83523uF.A07 = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c83523uF.A07 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c83523uF.A07 != C1Y5.A03;
    }

    public static boolean A02(C83523uF c83523uF) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c83523uF.A08 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c83523uF.A0B;
            c1ye.A02("messaging.notify.notificationeventlistener.notifengagement.NotificationEngagementEventListener");
            try {
                try {
                    Boolean boolBZU = c83523uF.A0A.BZU("com.facebook.messaging.notify.plugins.notificationeventlistener.NotifyNotificationeventlistenerKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC86193zp.A00 != i || (bool = AbstractC86193zp.A01) == null) ? AbstractC86193zp.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c83523uF.A01 = new NotificationEngagementEventListener(c83523uF.A09);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c83523uF.A08 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c83523uF.A08 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c83523uF.A08 != C1Y5.A03;
    }
}
