package p000X;

import com.facebook.messaging.rtc.incall.impl.notification.NotificationView;

/* loaded from: classes5.dex */
public final class AS9 implements Runnable {
    public static final String __redex_internal_original_name = "NotificationView$render$1";
    public final /* synthetic */ NotificationView A00;
    public final /* synthetic */ C194939Hi A01;

    public AS9(NotificationView notificationView, C194939Hi c194939Hi) {
        this.A00 = notificationView;
        this.A01 = c194939Hi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotificationView notificationView = this.A00;
        C194939Hi c194939Hi = this.A01;
        AbstractC49542Gf.A07(notificationView, c194939Hi.A0B);
        CharSequence charSequence = c194939Hi.A0A;
        if (charSequence != null) {
            AbstractC49542Gf.A07(notificationView, charSequence);
        }
    }
}
