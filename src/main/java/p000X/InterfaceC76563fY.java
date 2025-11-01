package p000X;

import android.content.Context;
import com.facebook.mqtt.service.ConnectionConfig;
import com.facebook.mqtt.service.MqttPublishExtListener;
import com.facebook.mqtt.service.MqttPublishListener;
import com.facebook.mqtt.service.MqttSubscribeListener;
import java.util.List;

/* renamed from: X.3fY */
/* loaded from: classes2.dex */
public interface InterfaceC76563fY {
    EnumC58082it getConnectionState();

    String getMqttHealthStats();

    boolean isConnected();

    boolean isConnectedOrConnecting();

    void kickOffConnection();

    void onNetworkAvailable();

    void onNetworkInterfaceChanged(int i);

    void onNetworkUnavailable();

    int publish(String str, byte[] bArr, EnumC58182j6 enumC58182j6, MqttPublishListener mqttPublishListener);

    int publishExt(String str, byte[] bArr, EnumC58182j6 enumC58182j6, MqttPublishExtListener mqttPublishExtListener);

    void setForeground(boolean z, byte[] bArr, MqttPublishListener mqttPublishListener);

    boolean start(Context context, ConnectionConfig connectionConfig, InterfaceC76323f1 interfaceC76323f1, MqttSubscribeListener mqttSubscribeListener);

    void stop();

    boolean subscribe(String str, EnumC58182j6 enumC58182j6, MqttSubscribeListener mqttSubscribeListener);

    boolean unsubscribe(List list);

    void updateRegionPreference(String str);

    boolean verifyAuthToken(String str);
}
