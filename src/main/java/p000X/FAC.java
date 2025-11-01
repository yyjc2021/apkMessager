package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bizrtc.model.PageMessageNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.orca.notify.MessagesNotificationManager;
import com.facebook.push.constants.PushProperty;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class FAC extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$37";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ PageMessageNotification A01;
    public final /* synthetic */ C52532Vl A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FAC(FbUserSession fbUserSession, C0M4 c0m4, PageMessageNotification pageMessageNotification, C52532Vl c52532Vl, ExecutorService executorService) {
        super(c0m4, "notifyPageMessage", executorService);
        this.A02 = c52532Vl;
        this.A00 = fbUserSession;
        this.A01 = pageMessageNotification;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        int i;
        MessagesNotificationManager messagesNotificationManagerA0f = ECG.A0f(this.A02);
        FbUserSession fbUserSession = this.A00;
        PageMessageNotification pageMessageNotification = this.A01;
        MessagesNotificationManager.A01(fbUserSession, pageMessageNotification, messagesNotificationManagerA0f);
        C18O.A12(messagesNotificationManagerA0f.A02);
        PushProperty pushProperty = ((MessagingNotification) pageMessageNotification).A03;
        String string = pushProperty.A04.toString();
        String str = pushProperty.A0C;
        String strValueOf = String.valueOf(10051);
        if (AbstractC93754aD.A1W(messagesNotificationManagerA0f.A04)) {
            MessagesNotificationManager.A00(fbUserSession, pageMessageNotification, messagesNotificationManagerA0f);
            i = pageMessageNotification.A0E ? 1682 : 1685;
        } else {
            i = 1292;
        }
        MessagesNotificationManager.A02(fbUserSession, messagesNotificationManagerA0f, pushProperty, string, str, strValueOf, AbstractC93724aA.A00(i));
    }
}
