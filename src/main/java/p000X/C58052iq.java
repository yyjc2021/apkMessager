package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.DeadObjectException;
import com.facebook.mqtt.service.ConnectionConfig;
import com.facebook.mqtt.service.MqttPublishExtListener;
import com.facebook.mqtt.service.MqttPublishListener;
import com.facebook.mqtt.service.MqttSubscribeListener;
import java.util.List;
import org.webrtc.NetworkMonitor;

/* renamed from: X.2iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58052iq implements InterfaceC76563fY {
    public InterfaceC76563fY A00;
    public AbstractC683639r A01;
    public final Context A02;
    public final C32081Xy A03;
    public final InterfaceC76563fY A04;
    public final C58062ir A05;

    public C58052iq(Context context, C32081Xy c32081Xy, InterfaceC76563fY interfaceC76563fY) {
        C24750yX.A0G(c32081Xy, 2);
        this.A04 = interfaceC76563fY;
        this.A03 = c32081Xy;
        this.A02 = context;
        this.A05 = new C58062ir(this);
    }

    @Override // p000X.InterfaceC76563fY
    public EnumC58082it getConnectionState() {
        return this.A04.getConnectionState();
    }

    @Override // p000X.InterfaceC76563fY
    public String getMqttHealthStats() {
        return this.A04.getMqttHealthStats();
    }

    @Override // p000X.InterfaceC76563fY
    public boolean isConnected() {
        return this.A04.isConnected();
    }

    @Override // p000X.InterfaceC76563fY
    public boolean isConnectedOrConnecting() {
        return this.A04.isConnectedOrConnecting();
    }

    @Override // p000X.InterfaceC76563fY
    public void kickOffConnection() {
        this.A04.kickOffConnection();
    }

    @Override // p000X.InterfaceC76563fY
    public void onNetworkAvailable() {
    }

    @Override // p000X.InterfaceC76563fY
    public void onNetworkInterfaceChanged(int i) {
    }

    @Override // p000X.InterfaceC76563fY
    public void onNetworkUnavailable() {
    }

    @Override // p000X.InterfaceC76563fY
    public int publish(String str, byte[] bArr, EnumC58182j6 enumC58182j6, MqttPublishListener mqttPublishListener) {
        return this.A04.publish(str, bArr, enumC58182j6, mqttPublishListener);
    }

    @Override // p000X.InterfaceC76563fY
    public int publishExt(String str, byte[] bArr, EnumC58182j6 enumC58182j6, MqttPublishExtListener mqttPublishExtListener) {
        C24750yX.A0G(enumC58182j6, 2);
        return this.A04.publishExt(str, bArr, enumC58182j6, mqttPublishExtListener);
    }

    @Override // p000X.InterfaceC76563fY
    public void setForeground(boolean z, byte[] bArr, MqttPublishListener mqttPublishListener) {
        this.A04.setForeground(z, bArr, mqttPublishListener);
    }

    @Override // p000X.InterfaceC76563fY
    public boolean start(Context context, ConnectionConfig connectionConfig, InterfaceC76323f1 interfaceC76323f1, MqttSubscribeListener mqttSubscribeListener) {
        String str;
        Object systemService;
        C24750yX.A0G(context, 0);
        InterfaceC76563fY interfaceC76563fY = this.A04;
        if (!interfaceC76563fY.start(context, connectionConfig, interfaceC76323f1, mqttSubscribeListener)) {
            return false;
        }
        this.A00 = interfaceC76563fY;
        C58262jH c58262jH = new C58262jH(this.A05);
        try {
            systemService = context.getSystemService("connectivity");
        } catch (IllegalArgumentException e) {
            e = e;
            str = "Illegal arguments. Updates will not be reported";
            C18960nH.A0H(NetworkMonitor.TAG, str, e);
            this.A01 = c58262jH;
            return true;
        } catch (SecurityException e2) {
            e = e2;
            str = "Error listening for network updates. Updates will not be reported";
            C18960nH.A0H(NetworkMonitor.TAG, str, e);
            this.A01 = c58262jH;
            return true;
        } catch (RuntimeException e3) {
            e = e3;
            str = "Too many listeners. Updates will not be reported";
            C18960nH.A0H(NetworkMonitor.TAG, str, e);
            this.A01 = c58262jH;
            return true;
        }
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            throw C0RU.createAndThrow();
        }
        ((ConnectivityManager) systemService).registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).addTransportType(3).addTransportType(4).addTransportType(2).build(), c58262jH.A01);
        this.A01 = c58262jH;
        return true;
    }

    @Override // p000X.InterfaceC76563fY
    public void stop() throws Throwable {
        String str;
        this.A00 = null;
        AbstractC683639r abstractC683639r = this.A01;
        if (abstractC683639r != null) {
            C58262jH c58262jH = (C58262jH) abstractC683639r;
            try {
                Object systemService = this.A02.getSystemService("connectivity");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                ((ConnectivityManager) systemService).unregisterNetworkCallback(c58262jH.A01);
            } catch (IllegalArgumentException e) {
                e = e;
                str = "Invalid argument when stopping listening for network updates.";
                C18960nH.A0H(NetworkMonitor.TAG, str, e);
                this.A01 = null;
                this.A04.stop();
            } catch (SecurityException e2) {
                e = e2;
                str = "Error stopping listening for network updates.";
                C18960nH.A0H(NetworkMonitor.TAG, str, e);
                this.A01 = null;
                this.A04.stop();
            } catch (RuntimeException e3) {
                e = e3;
                if (!(e.getCause() instanceof DeadObjectException)) {
                    throw e;
                }
                str = "Too many listeners. Updates will not be reported";
                C18960nH.A0H(NetworkMonitor.TAG, str, e);
                this.A01 = null;
                this.A04.stop();
            }
        }
        this.A01 = null;
        this.A04.stop();
    }

    @Override // p000X.InterfaceC76563fY
    public boolean subscribe(String str, EnumC58182j6 enumC58182j6, MqttSubscribeListener mqttSubscribeListener) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(enumC58182j6, 1);
        C24750yX.A0G(mqttSubscribeListener, 2);
        return this.A04.subscribe(str, enumC58182j6, mqttSubscribeListener);
    }

    @Override // p000X.InterfaceC76563fY
    public boolean unsubscribe(List list) {
        return this.A04.unsubscribe(list);
    }

    @Override // p000X.InterfaceC76563fY
    public void updateRegionPreference(String str) {
        C24750yX.A0G(str, 0);
        this.A04.updateRegionPreference(str);
    }

    @Override // p000X.InterfaceC76563fY
    public boolean verifyAuthToken(String str) {
        C24750yX.A0G(str, 0);
        return this.A04.verifyAuthToken(str);
    }
}
