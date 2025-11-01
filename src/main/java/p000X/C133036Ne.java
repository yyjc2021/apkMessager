package p000X;

import android.content.Context;
import android.net.wifi.WifiManager;

/* renamed from: X.6Ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133036Ne implements C6MR {
    public WifiManager.WifiLock A00;
    public boolean A01;
    public boolean A02;
    public final WifiManager A03;

    public C133036Ne(Context context) {
        this.A03 = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    @Override // p000X.C6MR
    public void D4u(boolean z) {
        this.A02 = z;
        WifiManager.WifiLock wifiLock = this.A00;
        if (wifiLock != null) {
            if (this.A01 && z) {
                wifiLock.acquire();
            } else {
                wifiLock.release();
            }
        }
    }

    @Override // p000X.C6MR
    public void setEnabled(boolean z) {
        if (z && this.A00 == null) {
            WifiManager wifiManager = this.A03;
            if (wifiManager == null) {
                AbstractC116545dq.A04("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.A00 = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.A01 = z;
        WifiManager.WifiLock wifiLock = this.A00;
        if (wifiLock != null) {
            if (z && this.A02) {
                wifiLock.acquire();
            } else {
                wifiLock.release();
            }
        }
    }
}
