package p000X;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4md */
/* loaded from: classes4.dex */
public final class C100474md {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C1Ae A03;

    public C100474md(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = C273318u.A03(interfaceC76673fl, 65542);
        this.A01 = C273518x.A00(81983);
        this.A02 = C273318u.A03(interfaceC76673fl, 67055);
    }

    @NeverInline
    public final C5V0 A00(Context context, FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        return A01(context, fbUserSession, null, null, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5V0 A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, MessagingNotification messagingNotification, int i) {
        String str;
        String id;
        String id2;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        AbstractC272018e.A0F((C4MP) this.A00.A00.get());
        try {
            C5V0 c5v0 = new C5V0(context, fbUserSession, messagingNotification, i);
            AbstractC272018e.A0D();
            c5v0.A08(((C78773lK) this.A01.A00.get()).A01());
            if (messagingNotification != null) {
                Bundle bundleA0G = C18N.A0G();
                String strA00 = AbstractC76793hO.A00(154);
                PushProperty pushProperty = messagingNotification.A03;
                bundleA0G.putString(strA00, pushProperty == null ? null : pushProperty.A0C);
                bundleA0G.putSerializable(AbstractC76793hO.A00(153), messagingNotification.A03());
                c5v0.A0D = bundleA0G;
            }
            C5V3 c5v3 = (C5V3) this.A02.A00.get();
            if (((C40351pV) c5v3.A03.A00.get()).A03()) {
                InterfaceC164567mP interfaceC164567mPA00 = ((C5V4) c5v3.A04.A00.get()).A00();
                if ((interfaceC164567mPA00.D8Y() && (notificationChannelA0D = interfaceC164567mPA00.AU3(fbUserSession, threadSummary)) != null) || (notificationChannelA0D = ((C40341pU) c5v3.A02.A00.get()).A0D(((C78753lI) c5v3.A01.A00.get()).A05(i))) != null) {
                    id2 = notificationChannelA0D.getId();
                    if (id2 != null) {
                        c5v0.A0S = id2;
                    }
                }
            } else {
                C02P c02p = c5v3.A00;
                if (c02p != C02P.A0D) {
                    str = c02p == C02P.A0X ? "default_channel" : "other%#";
                }
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null) {
                    for (NotificationChannel notificationChannelA0D : notificationManager.getNotificationChannels()) {
                        if (notificationChannelA0D != null && (id = notificationChannelA0D.getId()) != null && AbstractC18130li.A0V(id, str, false)) {
                            id2 = notificationChannelA0D.getId();
                            if (id2 != null) {
                            }
                        }
                    }
                }
            }
            return c5v0;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public final C5V0 A02(Context context, FbUserSession fbUserSession, MessagingNotification messagingNotification, int i) {
        C24750yX.A0I(fbUserSession, context);
        C24750yX.A0G(messagingNotification, 3);
        return A01(context, fbUserSession, null, messagingNotification, i);
    }
}
