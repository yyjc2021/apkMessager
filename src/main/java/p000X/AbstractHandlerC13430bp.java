package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;

/* renamed from: X.0bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractHandlerC13430bp extends Handler implements Runnable {
    public static final String __redex_internal_original_name = "MessageQueueBase";
    public Message A00;
    public Message A01;
    public boolean A02;
    public final InterfaceC12890ax A03;
    public final C13190bR A04;
    public final boolean A05;

    public abstract String A03();

    public abstract void A04();

    public final Message A01(MessageQueue messageQueue) {
        Message message;
        try {
            InterfaceC12890ax interfaceC12890ax = this.A03;
            interfaceC12890ax.DCS();
            try {
                message = (Message) this.A04.A02.invoke(messageQueue, null);
            } catch (Throwable unused) {
                message = null;
            }
            interfaceC12890ax.AUk();
            return message;
        } catch (Throwable unused2) {
            this.A03.AUk();
            return null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.A05 && AbstractC14150d6.A0A) {
            postDelayed(this, 1000L);
            return;
        }
        Message message = this.A01;
        if (message != null) {
            this.A03.AUh(message);
            this.A01 = null;
        }
        A04();
        this.A00 = null;
    }

    public AbstractHandlerC13430bp(Looper looper, InterfaceC12890ax interfaceC12890ax, C13190bR c13190bR) {
        super(looper);
        this.A02 = false;
        this.A04 = c13190bR;
        this.A03 = interfaceC12890ax;
        this.A05 = looper == Looper.getMainLooper();
    }

    public void A02(Message message) {
        Handler target = message.getTarget();
        if (target != null) {
            try {
                InterfaceC12890ax interfaceC12890ax = this.A03;
                interfaceC12890ax.DC2(message);
                target.dispatchMessage(message);
                interfaceC12890ax.AUh(message);
            } catch (Throwable th) {
                this.A03.AUh(message);
                throw th;
            }
        }
    }
}
