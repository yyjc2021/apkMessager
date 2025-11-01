package p000X;

import com.facebook.rti.mqtt.manager.MqttPushServiceDelegate;
import java.util.Date;
import java.util.HashMap;

/* renamed from: X.0FG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0FG {
    public final /* synthetic */ MqttPushServiceDelegate A00;

    public C0FG(MqttPushServiceDelegate mqttPushServiceDelegate) {
        this.A00 = mqttPushServiceDelegate;
    }

    public HashMap A00() {
        MqttPushServiceDelegate mqttPushServiceDelegate = this.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("is_mqtt_direct", "false");
        long j = mqttPushServiceDelegate.A09.A01;
        mapA0w.put("last_connection_time", j > 0 ? new Date(j).toString() : String.valueOf(j));
        long j2 = mqttPushServiceDelegate.A09.A04;
        mapA0w.put("last_network_changed_time", j2 > 0 ? new Date(j2).toString() : String.valueOf(j2));
        mapA0w.put("subscribed_topics", mqttPushServiceDelegate.A09.A09().toString());
        mapA0w.put("mqtt_health_stats", MqttPushServiceDelegate.A00(mqttPushServiceDelegate));
        return mapA0w;
    }
}
