package p000X;

import com.facebook.messaging.model.messages.Message;
import java.util.List;

/* loaded from: classes9.dex */
public final class OBZ implements Runnable {
    public static final String __redex_internal_original_name = "TwoPhaseSendHandler$1$1";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ C44854L8q A01;

    public OBZ(Message message, C44854L8q c44854L8q) {
        this.A01 = c44854L8q;
        this.A00 = message;
    }

    @Override // java.lang.Runnable
    public void run() {
        C117425fX c117425fX = (C117425fX) this.A01.A00;
        Message message = this.A00;
        synchronized (c117425fX) {
            String str = message.A1f;
            String str2 = message.A1q;
            if (str == null || str2 == null) {
                C18960nH.A0C(C117425fX.class, "messageId: %s, offlineThreadingId: %s, can't handle message sent", str, str2);
            } else {
                List list = (List) c117425fX.A01.AsH(str2);
                if (list != null && list.isEmpty()) {
                    if (str2.equals(str2)) {
                        C117425fX.A00(c117425fX, message);
                    } else {
                        C18960nH.A0B(C117425fX.class, "offlineThreadingId doesn't match, expected: %s, actual: %s", str2, str2);
                    }
                }
            }
        }
    }
}
