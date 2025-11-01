package p000X;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.3mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79623mx extends ConnectivityManager.NetworkCallback {
    public long A00;
    public EnumC79633my A01 = EnumC79633my.A04;
    public String A02 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
    public boolean A03;
    public final /* synthetic */ ConnectivityManager A04;
    public final /* synthetic */ C79613mw A05;

    public C79623mx(ConnectivityManager connectivityManager, C79613mw c79613mw) {
        this.A05 = c79613mw;
        this.A04 = connectivityManager;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(final Network network) {
        C24750yX.A0G(network, 0);
        final long networkHandle = network.getNetworkHandle();
        final C79613mw c79613mw = this.A05;
        ScheduledExecutorService scheduledExecutorService = c79613mw.A03;
        final ConnectivityManager connectivityManager = this.A04;
        scheduledExecutorService.execute(new Runnable() { // from class: X.3mz
            public static final String __redex_internal_original_name = "DGWNetworkInterfaceMonitorV2$startImpl$callback$1$onAvailable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C79623mx c79623mx = this;
                c79623mx.A00 = networkHandle;
                c79623mx.A01 = EnumC79633my.A04;
                c79623mx.A02 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
        });
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, final NetworkCapabilities networkCapabilities) {
        C24750yX.A0G(network, 0);
        C24750yX.A0G(networkCapabilities, 1);
        final long networkHandle = network.getNetworkHandle();
        final EnumC79633my enumC79633my = networkCapabilities.hasTransport(1) ? EnumC79633my.A05 : networkCapabilities.hasTransport(0) ? EnumC79633my.A02 : EnumC79633my.A03;
        final C79613mw c79613mw = this.A05;
        c79613mw.A03.execute(new Runnable() { // from class: X.3n0
            public static final String __redex_internal_original_name = "DGWNetworkInterfaceMonitorV2$startImpl$callback$1$onCapabilitiesChanged$1";

            @Override // java.lang.Runnable
            public final void run() {
                C79623mx c79623mx = this;
                if (c79623mx.A00 == networkHandle) {
                    NetworkCapabilities networkCapabilities2 = networkCapabilities;
                    C79613mw c79613mw2 = c79613mw;
                    if (networkCapabilities2.hasCapability(c79613mw2.A00)) {
                        c79623mx.A01 = enumC79633my;
                        c79623mx.A03 = networkCapabilities2.hasCapability(17);
                        String str = c79623mx.A02;
                        if (str.length() == 0 || OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID.equals(str)) {
                            return;
                        }
                        try {
                            C02M.A04(c79623mx.A01, str, "DGWNewInterface%s:%s", -1362084658);
                            long j = c79623mx.A00;
                            EnumC79633my enumC79633my2 = c79623mx.A01;
                            String strA0Z = c79623mx.A02;
                            boolean z = c79623mx.A03;
                            if (strA0Z != null) {
                                if (z) {
                                    strA0Z = AbstractC10760Rg.A0Z(strA0Z, ":CAPTIVE_PORTAL");
                                }
                                c79613mw2.A02.notifyNewInterface(j, enumC79633my2.value, strA0Z);
                            }
                            c79613mw2.A02.notifyBandwidthChange(networkCapabilities2.getLinkDownstreamBandwidthKbps(), networkCapabilities2.getLinkUpstreamBandwidthKbps());
                            C02M.A00(1515585348);
                        } catch (Throwable th) {
                            C02M.A00(342855903);
                            throw th;
                        }
                    }
                }
            }
        });
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        C24750yX.A0G(network, 0);
        C24750yX.A0G(linkProperties, 1);
        final long networkHandle = network.getNetworkHandle();
        final String interfaceName = linkProperties.getInterfaceName();
        final C79613mw c79613mw = this.A05;
        c79613mw.A03.execute(new Runnable() { // from class: X.3n1
            public static final String __redex_internal_original_name = "DGWNetworkInterfaceMonitorV2$startImpl$callback$1$onLinkPropertiesChanged$1";

            @Override // java.lang.Runnable
            public final void run() {
                C79623mx c79623mx = this.A01;
                if (c79623mx.A00 == networkHandle) {
                    String str = interfaceName;
                    if (str == null || AbstractC18130li.A0Q(str)) {
                        str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    }
                    c79623mx.A02 = str;
                    try {
                        C02M.A04(c79623mx.A01, str, "DGWNewInterface%s:%s", -314150225);
                        C79613mw c79613mw2 = c79613mw;
                        long j = c79623mx.A00;
                        EnumC79633my enumC79633my = c79623mx.A01;
                        String strA0Z = c79623mx.A02;
                        boolean z = c79623mx.A03;
                        if (strA0Z != null) {
                            if (z) {
                                strA0Z = AbstractC10760Rg.A0Z(strA0Z, ":CAPTIVE_PORTAL");
                            }
                            c79613mw2.A02.notifyNewInterface(j, enumC79633my.value, strA0Z);
                        }
                        C02M.A00(-1412263572);
                    } catch (Throwable th) {
                        C02M.A00(-1362868127);
                        throw th;
                    }
                }
            }
        });
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        C24750yX.A0G(network, 0);
        final long networkHandle = network.getNetworkHandle();
        final C79613mw c79613mw = this.A05;
        c79613mw.A03.execute(new Runnable() { // from class: X.4Xx
            public static final String __redex_internal_original_name = "DGWNetworkInterfaceMonitorV2$startImpl$callback$1$onLost$1";

            @Override // java.lang.Runnable
            public final void run() {
                NetworkInfo activeNetworkInfo;
                C79623mx c79623mx = this.A01;
                if (c79623mx.A00 == networkHandle) {
                    c79623mx.A00 = 0L;
                    EnumC79633my enumC79633my = EnumC79633my.A04;
                    c79623mx.A01 = enumC79633my;
                    c79623mx.A02 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    c79623mx.A03 = false;
                    try {
                        C02M.A05(C18M.A00(697), -638229283);
                        boolean zIsConnected = false;
                        try {
                            activeNetworkInfo = c79623mx.A04.getActiveNetworkInfo();
                        } catch (RuntimeException unused) {
                        }
                        if (activeNetworkInfo != null) {
                            zIsConnected = activeNetworkInfo.isConnected();
                            if (!zIsConnected) {
                            }
                            C02M.A00(-739919979);
                        }
                        c79613mw.A02.notifyNewInterface(0L, enumC79633my.value, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                        C02M.A00(-739919979);
                    } catch (Throwable th) {
                        C02M.A00(-130763552);
                        throw th;
                    }
                }
            }
        });
    }
}
