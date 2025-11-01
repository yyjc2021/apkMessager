package p000X;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate;

/* renamed from: X.13K */
/* loaded from: classes.dex */
public class C13K extends Handler {
    public volatile boolean A00;
    public final /* synthetic */ MqttBackgroundServiceDelegate A01;

    public void A00() {
        if (sendMessage(obtainMessage(3))) {
            synchronized (this) {
                while (!this.A00) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    public void A01() {
        sendMessage(obtainMessage(1));
    }

    public void A02(int i, int i2, Intent intent) {
        sendMessage(obtainMessage(2, i, i2, intent));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13K(Looper looper, MqttBackgroundServiceDelegate mqttBackgroundServiceDelegate) {
        super(looper);
        this.A01 = mqttBackgroundServiceDelegate;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message == null) {
            throw AnonymousClass001.A0P("Message is null");
        }
        int i = message.what;
        if (i == 1) {
            this.A01.A0N();
            return;
        }
        if (i == 2) {
            if (this.A00) {
                return;
            }
            this.A01.A0Q(message.arg1, message.arg2, (Intent) message.obj);
            return;
        }
        if (i != 3) {
            throw AnonymousClass001.A0P("Unsupported message");
        }
        this.A01.A0O();
        synchronized (this) {
            this.A00 = true;
            notifyAll();
        }
    }
}
