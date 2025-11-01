package p000X;

import android.os.Binder;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;

/* renamed from: X.0bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class HandlerC13460bs extends AbstractHandlerC13430bp {
    public static final String __redex_internal_original_name = "MessageQueueLooper";

    @Override // p000X.AbstractHandlerC13430bp
    public String A03() {
        return "looper";
    }

    @Override // p000X.AbstractHandlerC13430bp
    public void A04() {
        while (A05(Looper.myQueue())) {
        }
    }

    public boolean A05(MessageQueue messageQueue) {
        Message messageA01 = A01(messageQueue);
        if (messageA01 == null) {
            return false;
        }
        A02(messageA01);
        Binder.clearCallingIdentity();
        try {
            this.A04.A03.invoke(messageA01, null);
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }
}
