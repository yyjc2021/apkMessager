package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mcd.MqttNetworkSessionPlugin;

/* renamed from: X.1sY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41931sY {
    public int A00;
    public Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final MqttNetworkSessionPlugin A04;

    public C41931sY() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = contextA00;
        C24750yX.A0B(contextA00);
        this.A02 = C27791Ba.A00(contextA00, 16843);
        this.A03 = C273518x.A00(66093);
        this.A00 = -1;
        this.A04 = MqttNetworkSessionPlugin.get();
    }
}
