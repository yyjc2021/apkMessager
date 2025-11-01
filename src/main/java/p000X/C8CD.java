package p000X;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.PowerManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8CD */
/* loaded from: classes5.dex */
public final class C8CD {
    public PowerManager.WakeLock A00;
    public PowerManager.WakeLock A01;
    public PowerManager.WakeLock A02;
    public boolean A03;
    public WifiManager.WifiLock A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final Context A08;

    public C8CD() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A08 = contextA00;
        this.A06 = C27791Ba.A00(contextA00, 131204);
        this.A07 = C27791Ba.A00(contextA00, 132496);
        this.A05 = C273518x.A00(16809);
    }

    public final synchronized void A00() {
        A03();
        A02();
        PowerManager.WakeLock wakeLock = this.A00;
        if (wakeLock != null && wakeLock.isHeld()) {
            PowerManager.WakeLock wakeLock2 = this.A00;
            if (wakeLock2 == null) {
                C24750yX.A0F(wakeLock2);
            }
            C0HT.A01(wakeLock2);
        }
        this.A00 = null;
        A01();
    }

    public final synchronized void A01() {
        PowerManager.WakeLock wakeLock = this.A01;
        if (wakeLock != null && wakeLock.isHeld()) {
            PowerManager.WakeLock wakeLock2 = this.A01;
            if (wakeLock2 == null) {
                C24750yX.A0F(wakeLock2);
            }
            C0HT.A01(wakeLock2);
        }
        this.A01 = null;
    }

    public final synchronized void A02() {
        PowerManager.WakeLock wakeLock = this.A02;
        if (wakeLock != null && wakeLock.isHeld()) {
            PowerManager.WakeLock wakeLock2 = this.A02;
            C24750yX.A0F(wakeLock2);
            C0HT.A01(wakeLock2);
        }
        this.A02 = null;
    }

    @NeverInline
    public final synchronized void A03() {
        WifiManager.WifiLock wifiLock = this.A04;
        if (wifiLock != null && wifiLock.isHeld()) {
            WifiManager.WifiLock wifiLock2 = this.A04;
            if (wifiLock2 == null) {
                C24750yX.A0F(wifiLock2);
            }
            wifiLock2.release();
        }
        this.A04 = null;
    }

    public final synchronized void A04(String str) {
        C0M4 c0m4 = this.A06.A00;
        C206679r7 c206679r7A00 = C206679r7.A00((PowerManager) c0m4.get());
        C24750yX.A0C(c206679r7A00);
        if (this.A02 == null && c206679r7A00.A00.isWakeLockLevelSupported(32)) {
            PowerManager powerManager = (PowerManager) c0m4.get();
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s:%s:%s", "IncallWakeLocks", "ProximitySensor", str);
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(32, strLocaleSafe);
            C0HQ.A02(wakeLockNewWakeLock, strLocaleSafe);
            this.A02 = wakeLockNewWakeLock;
            C24750yX.A0F(wakeLockNewWakeLock);
            C0HT.A02(wakeLockNewWakeLock);
        }
        PowerManager.WakeLock wakeLock = this.A02;
        if (wakeLock != null && !wakeLock.isHeld()) {
            C0HT.A00(wakeLock);
        }
    }

    public final synchronized void A05(String str) {
        A06(str);
        if (this.A00 == null) {
            PowerManager powerManager = (PowerManager) this.A06.A00.get();
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s:%s:%s", "IncallWakeLocks", "CPU", str);
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, strLocaleSafe);
            C0HQ.A02(wakeLockNewWakeLock, strLocaleSafe);
            this.A00 = wakeLockNewWakeLock;
            if (wakeLockNewWakeLock == null) {
                C24750yX.A0F(wakeLockNewWakeLock);
            }
            C0HT.A02(wakeLockNewWakeLock);
        }
        PowerManager.WakeLock wakeLock = this.A00;
        if (wakeLock == null) {
            C24750yX.A0F(wakeLock);
        }
        if (!wakeLock.isHeld()) {
            PowerManager.WakeLock wakeLock2 = this.A00;
            if (wakeLock2 == null) {
                C24750yX.A0F(wakeLock2);
            }
            C0HT.A00(wakeLock2);
        }
    }

    public final synchronized void A06(String str) {
        if (((DeviceConditionHelper) this.A05.A00.get()).A02(true)) {
            if (this.A04 == null) {
                WifiManager.WifiLock wifiLockCreateWifiLock = ((WifiManager) this.A07.A00.get()).createWifiLock(3, StringFormatUtil.formatStrLocaleSafe("%s:%s:%s", "IncallWakeLocks", "WIFI", str));
                this.A04 = wifiLockCreateWifiLock;
                if (wifiLockCreateWifiLock == null) {
                    C24750yX.A0F(wifiLockCreateWifiLock);
                }
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
            WifiManager.WifiLock wifiLock = this.A04;
            if (wifiLock == null) {
                C24750yX.A0F(wifiLock);
            }
            if (!wifiLock.isHeld()) {
                WifiManager.WifiLock wifiLock2 = this.A04;
                if (wifiLock2 == null) {
                    C24750yX.A0F(wifiLock2);
                }
                wifiLock2.acquire();
            }
        }
    }
}
