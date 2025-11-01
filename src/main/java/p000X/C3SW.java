package p000X;

import com.facebook.mqtt.service.MqttPublishListener;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.3SW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3SW implements MqttPublishListener {
    public int A00 = -1;
    public final /* synthetic */ CountDownLatch A01;

    public C3SW(CountDownLatch countDownLatch) {
        this.A01 = countDownLatch;
    }

    @Override // com.facebook.mqtt.service.MqttPublishListener
    public void onFailure(int i, int i2) {
        this.A01.countDown();
    }

    @Override // com.facebook.mqtt.service.MqttPublishListener
    public void onSuccess(int i) {
        this.A00 = i;
        this.A01.countDown();
    }

    @Override // com.facebook.mqtt.service.MqttPublishListener
    public void onTimeout(int i, boolean z) {
        this.A01.countDown();
    }
}
