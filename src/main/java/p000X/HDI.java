package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messengercar.CarNotificationService;

/* loaded from: classes7.dex */
public final class HDI implements Runnable {
    public static final String __redex_internal_original_name = "CarNotificationService$1";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ CarNotificationService A01;

    public HDI(Message message, CarNotificationService carNotificationService) {
        this.A01 = carNotificationService;
        this.A00 = message;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A03.A0O(C5QV.A11, this.A00, NavigationTrigger.A03("android_auto_reply"), "app");
    }
}
