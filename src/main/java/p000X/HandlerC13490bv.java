package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import java.util.Map;

/* renamed from: X.0bv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC13490bv extends AbstractHandlerC13430bp {
    public static final String __redex_internal_original_name = "MessageQueueProxy";
    public Map A00;
    public Map A01;
    public boolean A02;

    @Override // p000X.AbstractHandlerC13430bp
    public void A04() {
        this.A02 = true;
        A00();
    }

    @Override // p000X.AbstractHandlerC13430bp
    public String A03() {
        return "proxy";
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        if (!this.A02) {
            super.dispatchMessage(message);
            return;
        }
        Message message2 = (Message) this.A01.remove(message);
        if (message2 == null) {
            Handler handler = (Handler) this.A00.remove(message);
            if (handler != null) {
                message.setTarget(handler);
            }
            message2 = message;
        }
        if (message2.getTarget() != this) {
            A02(message2);
        }
        A00();
    }

    private void A00() {
        MessageQueue messageQueueMyQueue = Looper.myQueue();
        synchronized (messageQueueMyQueue) {
            C13190bR c13190bR = this.A04;
            try {
                Message message = (Message) c13190bR.A00.get(messageQueueMyQueue);
                if (message != null) {
                    if (message.getTarget() != null && message.getWhen() <= SystemClock.uptimeMillis()) {
                        this.A00.put(message, message.getTarget());
                    } else if (message.getTarget() == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        while (true) {
                            message = (Message) c13190bR.A01.get(message);
                            if (message == null) {
                                break;
                            } else if (message.isAsynchronous()) {
                                if (jUptimeMillis >= message.getWhen()) {
                                    this.A00.put(message, message.getTarget());
                                }
                            }
                        }
                    }
                    message.setTarget(this);
                    return;
                }
            } catch (Throwable unused) {
            }
            Message messageA01 = A01(Looper.myQueue());
            if (messageA01 != null) {
                Message messageObtain = Message.obtain(messageA01);
                this.A01.put(messageObtain, messageA01);
                sendMessageAtFrontOfQueue(messageObtain);
            }
        }
    }
}
