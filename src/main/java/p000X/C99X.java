package p000X;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import com.facebook.rtc.platform.client.androiddevicestats.AndroidDeviceStatsCollector;

/* renamed from: X.99X, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C99X extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    @Override // android.telephony.TelephonyCallback.DisplayInfoListener
    public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        C24750yX.A0G(telephonyDisplayInfo, 0);
        AndroidDeviceStatsCollector.latestDisplayInfo = telephonyDisplayInfo;
    }
}
