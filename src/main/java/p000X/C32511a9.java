package p000X;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* renamed from: X.1a9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32511a9 extends ConnectivityManager.NetworkCallback {
    public int A00;
    public long A01;
    public volatile long A02;
    public final /* synthetic */ ConnectivityManager A03;
    public final /* synthetic */ C32501a8 A04;

    public C32511a9(ConnectivityManager connectivityManager, C32501a8 c32501a8) {
        this.A04 = c32501a8;
        this.A03 = connectivityManager;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        C24750yX.A0G(network, 0);
        this.A02 = network.getNetworkHandle();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(final Network network, NetworkCapabilities networkCapabilities) {
        final int i;
        C24750yX.A0G(network, 0);
        C24750yX.A0G(networkCapabilities, 1);
        if (this.A02 == network.getNetworkHandle() && networkCapabilities.hasCapability(12)) {
            if (networkCapabilities.hasTransport(1)) {
                i = 1;
            } else {
                i = 4;
                if (networkCapabilities.hasTransport(0)) {
                    i = 2;
                }
            }
            if (i != this.A00) {
                this.A00 = i;
                final C32501a8 c32501a8 = this.A04;
                c32501a8.A02.execute(new Runnable() { // from class: X.1aX
                    public static final String __redex_internal_original_name = "DGWNetworkInterfaceMonitor$startImpl$callback$1$onCapabilitiesChanged$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i2;
                        C32511a9 c32511a9 = this;
                        if (c32511a9.A02 == network.getNetworkHandle() && (i2 = c32511a9.A00) == i) {
                            try {
                                C02M.A07("DGWNewInterface%d", Integer.valueOf(i2), 121756318);
                                c32501a8.A01.notifyNewInterface(c32511a9.A02, c32511a9.A00, "");
                                C02M.A00(792776690);
                            } catch (Throwable th) {
                                C02M.A00(-1363798306);
                                throw th;
                            }
                        }
                    }
                });
            }
            final long linkDownstreamBandwidthKbps = networkCapabilities.getLinkDownstreamBandwidthKbps();
            final long linkUpstreamBandwidthKbps = networkCapabilities.getLinkUpstreamBandwidthKbps();
            if (this.A01 != linkDownstreamBandwidthKbps) {
                this.A01 = linkDownstreamBandwidthKbps;
                final C32501a8 c32501a82 = this.A04;
                c32501a82.A02.execute(new Runnable() { // from class: X.1aY
                    public static final String __redex_internal_original_name = "DGWNetworkInterfaceMonitor$startImpl$callback$1$onCapabilitiesChanged$2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        c32501a82.A01.notifyBandwidthChange(linkDownstreamBandwidthKbps, linkUpstreamBandwidthKbps);
                    }
                });
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        C24750yX.A0G(network, 0);
        if (this.A02 == network.getNetworkHandle()) {
            this.A02 = 0L;
            this.A00 = 0;
            final C32501a8 c32501a8 = this.A04;
            c32501a8.A02.execute(new Runnable() { // from class: X.3Xd
                public static final String __redex_internal_original_name = "DGWNetworkInterfaceMonitor$startImpl$callback$1$onLost$1";

                @Override // java.lang.Runnable
                public final void run() {
                    NetworkInfo activeNetworkInfo;
                    try {
                        C02M.A05("DGWNetworkLost", -173072800);
                        C32511a9 c32511a9 = this.A00;
                        if (c32511a9.A02 == 0) {
                            boolean zIsConnected = false;
                            try {
                                activeNetworkInfo = c32511a9.A03.getActiveNetworkInfo();
                            } catch (RuntimeException unused) {
                            }
                            if (activeNetworkInfo != null) {
                                zIsConnected = activeNetworkInfo.isConnected();
                                if (!zIsConnected) {
                                }
                            }
                            c32501a8.A01.notifyNewInterface(0L, 0, "");
                        }
                        C02M.A00(270385432);
                    } catch (Throwable th) {
                        C02M.A00(-440776605);
                        throw th;
                    }
                }
            });
        }
    }
}
