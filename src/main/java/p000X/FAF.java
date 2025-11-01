package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.MontageMessageNotification;
import com.facebook.orca.notify.MessagesNotificationManager;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class FAF extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$3";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MontageMessageNotification A01;
    public final /* synthetic */ C52532Vl A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FAF(FbUserSession fbUserSession, C0M4 c0m4, MontageMessageNotification montageMessageNotification, C52532Vl c52532Vl, ExecutorService executorService) {
        super(c0m4, "notifyFirstMontageMessage", executorService);
        this.A02 = c52532Vl;
        this.A00 = fbUserSession;
        this.A01 = montageMessageNotification;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        C0M4 c0m4 = this.A02.A03;
        if (c0m4.get() != null) {
            ECJ.A13(this.A00, this.A01, (MessagesNotificationManager) c0m4.get());
        }
    }
}
