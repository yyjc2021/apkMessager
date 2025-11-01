package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.PowerManager;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.realtime.common.appstate.AppStateGetter;

/* renamed from: X.1XB */
/* loaded from: classes2.dex */
public final class C1XB {
    public final Context A00;
    public final C0M4 A01 = new C271818c(65725);
    public final C0M4 A02 = new C271818c(65824);
    public final C0M4 A03;
    public final AppStateGetter A04;

    public C1XB() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A03 = C273518x.A00(131091);
        this.A04 = new AppStateGetter(new C4IO() { // from class: X.1XC
            public C1XC() {
            }

            @Override // p000X.C4IO
            public boolean isAppForegrounded() {
                this.A00.A00.getPackageName();
                if (C1XO.A01()) {
                    return true;
                }
                return !((C1GO) r2.A01.get()).A0I();
            }

            @Override // p000X.C4IO
            public boolean isAppSuspended() {
                PowerManager powerManager;
                try {
                    if (!isAppForegrounded()) {
                        C1XB c1xb = this.A00;
                        if (!((FbNetworkManager) c1xb.A02.get()).A0T() && (powerManager = (PowerManager) c1xb.A00.getSystemService(PowerManager.class)) != null) {
                            if (!powerManager.isDeviceIdleMode()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (powerManager.isDeviceLightIdleMode()) {
                                        return true;
                                    }
                                } else if (!C18N.A1X(C18N.A0O(c1xb.A03), 2342156592636763547L) || !((C1GO) c1xb.A01.get()).A0I() || powerManager.isInteractive()) {
                                }
                            }
                            return true;
                        }
                    }
                    return false;
                } catch (RuntimeException e) {
                    C18960nH.A0Q("AppStateGetterProvider", e, "Error checking for doze mode");
                    return false;
                }
            }
        }, new AnonymousClass467() { // from class: X.1XF
            public /* synthetic */ C1XF() {
            }

            @Override // p000X.AnonymousClass467
            public final boolean isNetworkConnected() {
                return ((FbNetworkManager) this.A00.A02.get()).A0T();
            }
        }, new C4KN() { // from class: X.1XK
            public C1XK() {
            }

            @Override // p000X.C4KN
            public String dataSaverState() {
                C1XB c1xb = this.A00;
                if (!((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c1xb.A03.get())).Ac4(36313583423135132L)) {
                    return "";
                }
                ConnectivityManager connectivityManager = (ConnectivityManager) c1xb.A00.getSystemService("connectivity");
                if (connectivityManager == null) {
                    return "null_connectivity_manager";
                }
                if (!connectivityManager.isActiveNetworkMetered()) {
                    return "not_metered";
                }
                int restrictBackgroundStatus = connectivityManager.getRestrictBackgroundStatus();
                return restrictBackgroundStatus != 1 ? restrictBackgroundStatus != 2 ? restrictBackgroundStatus != 3 ? XplatRemoteAsset.UNKNOWN : "enabled" : "whitelisted" : "disabled";
            }
        });
    }
}
