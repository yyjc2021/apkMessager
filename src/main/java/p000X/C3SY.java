package p000X;

import com.facebook.mqtt.service.MqttPublishListener;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.3SY */
/* loaded from: classes2.dex */
public final class C3SY implements MqttPublishListener {
    public final int A01;
    public final EnumC58182j6 A02;
    public final String A03;
    public final byte[] A05;
    public final MqttPublishListener A06;
    public final /* synthetic */ C2NV A07;
    public final AtomicBoolean A04 = new AtomicBoolean(false);
    public AtomicBoolean A00 = new AtomicBoolean(false);

    @NeverInline
    public C3SY(MqttPublishListener mqttPublishListener, C2NV c2nv, EnumC58182j6 enumC58182j6, String str, byte[] bArr, int i) {
        this.A07 = c2nv;
        this.A03 = str;
        this.A05 = bArr;
        this.A02 = enumC58182j6;
        this.A06 = mqttPublishListener;
        this.A01 = i;
    }

    @Override // com.facebook.mqtt.service.MqttPublishListener
    @NeverInline
    public void onFailure(int i, int i2) {
        MqttPublishListener mqttPublishListener;
        if (!this.A04.compareAndSet(false, true) || (mqttPublishListener = this.A06) == null) {
            return;
        }
        mqttPublishListener.onFailure(this.A01, i2);
    }

    @Override // com.facebook.mqtt.service.MqttPublishListener
    public void onSuccess(int i) {
        MqttPublishListener mqttPublishListener;
        if (!this.A04.compareAndSet(false, true) || (mqttPublishListener = this.A06) == null) {
            return;
        }
        mqttPublishListener.onSuccess(this.A01);
    }

    @Override // com.facebook.mqtt.service.MqttPublishListener
    public void onTimeout(int i, boolean z) {
        MqttPublishListener mqttPublishListener;
        if (!this.A04.compareAndSet(false, true) || (mqttPublishListener = this.A06) == null) {
            return;
        }
        mqttPublishListener.onTimeout(this.A01, z);
    }
}
