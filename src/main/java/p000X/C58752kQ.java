package p000X;

import com.facebook.msys.mcd.MqttNetworkSessionPlugin;

/* renamed from: X.2kQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58752kQ extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "MqttNetworkSessionPlugin$3";
    public final /* synthetic */ MqttNetworkSessionPlugin A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C58752kQ(MqttNetworkSessionPlugin mqttNetworkSessionPlugin) {
        super("onMqttConnected");
        this.A00 = mqttNetworkSessionPlugin;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.onMqttConnected();
    }
}
