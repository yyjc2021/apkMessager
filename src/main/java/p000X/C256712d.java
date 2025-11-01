package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.12d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C256712d {
    public BroadcastReceiver A00;
    public Context A01;
    public Handler A02;
    public C11L A03;
    public C11R A04;
    public RealtimeSinceBootClock A05;
    public C254711j A06;
    public Set A07;
    public AtomicLong A08;
    public AtomicLong A09;
    public AtomicLong A0A;
    public AtomicLong A0B;
    public boolean A0C;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r9v0 X.12d) */
    public static synchronized void A01(NetworkInfo networkInfo, C256712d c256712d) {
        AtomicLong atomicLong;
        synchronized (c256712d) {
            long j = -1;
            if (networkInfo != null) {
                if (networkInfo.isConnected()) {
                    AtomicLong atomicLong2 = c256712d.A0A;
                    if (atomicLong2.compareAndSet(0L, SystemClock.elapsedRealtime())) {
                        AtomicLong atomicLong3 = c256712d.A08;
                        if (atomicLong3.get() != -1) {
                            atomicLong = c256712d.A0B;
                            j = atomicLong2.get() - atomicLong3.get();
                        }
                    }
                }
                atomicLong.set(j);
            }
            AtomicLong atomicLong4 = c256712d.A08;
            atomicLong4.set(SystemClock.elapsedRealtime());
            long andSet = c256712d.A0A.getAndSet(0L);
            if (andSet != 0) {
                c256712d.A09.addAndGet(atomicLong4.get() - andSet);
            }
            atomicLong = c256712d.A0B;
            atomicLong.set(j);
        }
    }

    public boolean A05() {
        try {
            C11L c11lA00 = this.A06.A00(PowerManager.class, "power");
            if (c11lA00.A04()) {
                return ((PowerManager) c11lA00.A03()).isDeviceIdleMode();
            }
            return false;
        } catch (Exception unused) {
            C18960nH.A0E("MqttNetworkManager", "Exception in getting DeviceIdleMode");
            return false;
        }
    }

    public static long A00(C256712d c256712d) {
        return c256712d.A0A.get();
    }

    public NetworkInfo A02() {
        C11L c11l = this.A03;
        if (!c11l.A04()) {
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) c11l.A03();
        NetworkInfo networkInfo = null;
        if (connectivityManager == null) {
            return null;
        }
        try {
            networkInfo = connectivityManager.getNetworkInfo(connectivityManager.getActiveNetwork());
            return networkInfo;
        } catch (Throwable th) {
            C18960nH.A0H("NetworkProvider", "Exception in getNetworkInfo", th);
            return networkInfo;
        }
    }

    public C11Q A04() {
        int subtype;
        C11L c11l = this.A03;
        ConnectivityManager connectivityManager = c11l.A04() ? (ConnectivityManager) c11l.A03() : null;
        C11R c11r = this.A04;
        if (connectivityManager == null) {
            return new C11Q(C0RG.A01, null, -1, false);
        }
        Integer numA01 = C0RG.A00;
        int i = 0;
        try {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                return C11R.A00(connectivityManager);
            }
            if (networkCapabilities.hasTransport(1)) {
                numA01 = C0RG.A0C;
            } else if (networkCapabilities.hasTransport(0)) {
                TelephonyManager telephonyManager = (TelephonyManager) c11r.A00.getSystemService("phone");
                if (telephonyManager == null) {
                    return new C11Q(C0RG.A15, null, 0, true);
                }
                try {
                    subtype = telephonyManager.getDataNetworkType();
                } catch (SecurityException unused) {
                }
                if (subtype == 0) {
                    NetworkInfo networkInfo = connectivityManager.getNetworkInfo(activeNetwork);
                    if (networkInfo == null) {
                        return C11R.A00(connectivityManager);
                    }
                    subtype = networkInfo.getSubtype();
                }
                numA01 = C11R.A01(subtype);
                i = subtype;
            }
            return new C11Q(numA01, null, i, true);
        } catch (Throwable th) {
            return new C11Q(numA01, th, -1, false);
        }
    }

    public NetworkInfo A03() {
        NetworkInfo networkInfoA02 = A02();
        if (networkInfoA02 == null || !networkInfoA02.isConnected()) {
            return null;
        }
        return networkInfoA02;
    }
}
