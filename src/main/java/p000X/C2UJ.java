package p000X;

import com.facebook.msys.mcd.MqttNetworkSessionPlugin;

/* renamed from: X.2UJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2UJ extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "MqttNetworkSessionPlugin$6";
    public final /* synthetic */ MqttNetworkSessionPlugin A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2UJ(MqttNetworkSessionPlugin mqttNetworkSessionPlugin) {
        super("onMqttDisconnected");
        this.A00 = mqttNetworkSessionPlugin;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.onMqttDisconnected();
    }
}
