package p000X;

import com.facebook.mqttlite.MqttServiceDelegate;
import java.util.List;

/* renamed from: X.Tve */
/* loaded from: classes11.dex */
public final class RunnableC59692Tve implements Runnable {
    public static final String __redex_internal_original_name = "MqttServiceDelegate$MqttServiceStub$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ MqttServiceDelegate.MqttServiceStub A01;
    public final /* synthetic */ List A02;

    public RunnableC59692Tve(MqttServiceDelegate.MqttServiceStub mqttServiceStub, List list, int i) {
        this.A01 = mqttServiceStub;
        this.A02 = list;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.A02;
        MqttServiceDelegate mqttServiceDelegate = MqttServiceDelegate.this;
        mqttServiceDelegate.A0Q(0, 0, AnonymousClass001.A08("Orca.PERSISTENT_KICK"));
        mqttServiceDelegate.A05.A0Z(this.A00, list);
    }
}
