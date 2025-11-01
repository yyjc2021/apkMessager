package p000X;

import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.5wy */
/* loaded from: classes4.dex */
public final class C126335wy {
    public final C273418w A00 = C273318u.A00(65539);

    public static C126345wz A00(C273418w c273418w, MessagingNotification messagingNotification) {
        return ((C126335wy) c273418w.A00.get()).A01(messagingNotification);
    }

    public final C126345wz A01(MessagingNotification messagingNotification) {
        C24750yX.A0G(messagingNotification, 0);
        PushProperty pushProperty = messagingNotification.A03;
        return new C126345wz(((C186188pa) this.A00.A00.get()).A0B(pushProperty != null ? pushProperty.A00 : 0));
    }

    public final C126345wz A02(PushProperty pushProperty) {
        return new C126345wz(((C186188pa) this.A00.A00.get()).A0B(pushProperty.A00));
    }
}
