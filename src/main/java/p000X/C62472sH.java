package p000X;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.facebook.presence.DefaultPresenceManager;
import org.webrtc.NetworkMonitor;

/* renamed from: X.2sH */
/* loaded from: classes2.dex */
public final class C62472sH extends ConnectivityManager.NetworkCallback {

    /* renamed from: $t */
    public final int f167$t;
    public final Object A00;

    public C62472sH(Object obj, int i) {
        this.f167$t = i;
        this.A00 = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.f167$t) {
            case 0:
                C24750yX.A0G(network, 0);
                C1Uu c1Uu = (C1Uu) this.A00;
                ConnectivityManager connectivityManager = c1Uu.A01;
                if (connectivityManager != null) {
                    C1Uu.A00(connectivityManager.getNetworkCapabilities(network), c1Uu);
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(network, 0);
                super.onAvailable(network);
                C58052iq c58052iq = ((C58262jH) this.A00).A00.A00;
                c58052iq.A03.A02(new Runnable() { // from class: X.2jJ
                    public static final String __redex_internal_original_name = "NetworkAwareClientWrapper$networkCallback$1$networkAvailable$1";

                    public RunnableC58282jJ() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC76563fY interfaceC76563fY = c58052iq.A00;
                        if (interfaceC76563fY != null) {
                            interfaceC76563fY.onNetworkAvailable();
                        }
                    }
                });
                break;
            default:
                C24750yX.A0G(network, 0);
                DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) this.A00;
                if (DefaultPresenceManager.A07(defaultPresenceManager) == C0RG.A0Y) {
                    super.onAvailable(network);
                    boolean zA07 = DefaultPresenceManager.A05(defaultPresenceManager).A07();
                    AnonymousClass214 anonymousClass214A02 = DefaultPresenceManager.A02(defaultPresenceManager);
                    if (!zA07) {
                        anonymousClass214A02.A02("DefaultPresenceManager", "[presence] Presence is disabled in settings, no need to reconnect", new Object[0]);
                        break;
                    } else {
                        anonymousClass214A02.A02("DefaultPresenceManager", "[presence] Network available for user. establishing stream", new Object[0]);
                        defaultPresenceManager.A0o.ALR(defaultPresenceManager.A0i);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f167$t) {
            case 0:
                C24750yX.A0G(networkCapabilities, 1);
                C1Uu.A00(networkCapabilities, (C1Uu) this.A00);
                break;
            case 1:
                boolean zA0Q = C24750yX.A0Q(0, network, networkCapabilities);
                try {
                    super.onCapabilitiesChanged(network, networkCapabilities);
                    boolean z = true;
                    boolean zHasTransport = networkCapabilities.hasTransport(zA0Q ? 1 : 0);
                    boolean zHasTransport2 = networkCapabilities.hasTransport(0);
                    if (!networkCapabilities.hasTransport(3) && !networkCapabilities.hasTransport(2) && !networkCapabilities.hasTransport(4)) {
                        z = false;
                    }
                    C58262jH c58262jH = (C58262jH) this.A00;
                    boolean zA1N = AnonymousClass001.A1N(zHasTransport ? 1 : 0);
                    int i = zA1N;
                    if (zHasTransport2) {
                        i = (zA1N ? 1 : 0) | 2;
                    }
                    if (z) {
                        i = (i == true ? 1 : 0) | 4;
                    }
                    C58052iq c58052iq = c58262jH.A00.A00;
                    c58052iq.A03.A02(new Runnable() { // from class: X.2jK
                        public static final String __redex_internal_original_name = "NetworkAwareClientWrapper$networkCallback$1$networkInterfaceChanged$1";
                        public final /* synthetic */ int A00;

                        public RunnableC58292jK(int i2) {
                            i = i2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            Integer num = C0RG.A0C;
                            C24750yX.A0G(num, 0);
                            C50982Nj.A00 = num;
                            InterfaceC76563fY interfaceC76563fY = c58052iq.A00;
                            if (interfaceC76563fY != null) {
                                interfaceC76563fY.onNetworkInterfaceChanged(i);
                            }
                        }
                    });
                    break;
                } catch (SecurityException e) {
                    C18960nH.A0H(NetworkMonitor.TAG, "Error getting network information.", e);
                    return;
                }
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        if (1 - this.f167$t != 0) {
            super.onLost(network);
            return;
        }
        C24750yX.A0G(network, 0);
        super.onLost(network);
        final C58052iq c58052iq = ((C58262jH) this.A00).A00.A00;
        c58052iq.A03.A02(new Runnable() { // from class: X.3X0
            public static final String __redex_internal_original_name = "NetworkAwareClientWrapper$networkCallback$1$networkUnavailable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C58052iq c58052iq2 = c58052iq;
                if (AbstractC57952ie.A00(c58052iq2.A02)) {
                    return;
                }
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 0);
                C50982Nj.A00 = num;
                InterfaceC76563fY interfaceC76563fY = c58052iq2.A00;
                if (interfaceC76563fY != null) {
                    interfaceC76563fY.onNetworkUnavailable();
                }
            }
        });
    }
}
