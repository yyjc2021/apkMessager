package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.notify.MessagesNotificationManager;
import java.util.concurrent.ExecutorService;

/* renamed from: X.F9k, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32285F9k extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$54";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ C52532Vl A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32285F9k(C0M4 c0m4, Message message, C52532Vl c52532Vl, ExecutorService executorService) {
        super(c0m4, "clearNotification", executorService);
        this.A01 = c52532Vl;
        this.A00 = message;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        ThreadKey threadKey;
        MessagesNotificationManager messagesNotificationManagerA0f = ECG.A0f(this.A01);
        Message message = this.A00;
        if (message.A1f == null || (threadKey = message.A0V) == null) {
            return;
        }
        ((C5Rw) messagesNotificationManagerA0f.A0H.get()).A02(threadKey).A03(new C35074Gk6(messagesNotificationManagerA0f, message, 2));
    }
}
