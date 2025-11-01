package p000X;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.facebook.common.networkmonitor.NetworkConnectionMonitor;

/* renamed from: X.2vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64332vm extends ConnectivityManager.NetworkCallback {

    /* renamed from: $t */
    public final int f270$t;
    public final Object A00;

    public C64332vm(Object obj, int i) {
        this.f270$t = i;
        this.A00 = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        if (this.f270$t != 0) {
            super.onAvailable(network);
        } else {
            ((NetworkConnectionMonitor) this.A00).A03 = C0RG.A01;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        if (this.f270$t != 0) {
            super.onCapabilitiesChanged(network, networkCapabilities);
            return;
        }
        C24750yX.A0G(networkCapabilities, 1);
        NetworkConnectionMonitor networkConnectionMonitor = (NetworkConnectionMonitor) this.A00;
        networkConnectionMonitor.A02 = networkCapabilities;
        networkConnectionMonitor.A03 = C0RG.A0C;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        if (this.f270$t != 0) {
            linkProperties.getHttpProxy();
            ((Runnable) this.A00).run();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        if (this.f270$t != 0) {
            super.onLost(network);
        } else {
            ((NetworkConnectionMonitor) this.A00).A03 = C0RG.A0Y;
        }
    }
}
