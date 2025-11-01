package p000X;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* renamed from: X.2wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64922wp extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public final C6NO A00;

    public C64922wp(C6NO c6no) {
        this.A00 = c6no;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000e  */
    @Override // android.telephony.TelephonyCallback.DisplayInfoListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        boolean z;
        int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        if (overrideNetworkType == 3 || overrideNetworkType == 4) {
            z = true;
        } else {
            z = false;
            if (overrideNetworkType == 5) {
            }
        }
        C6NO.A03(this.A00, z ? 10 : 5);
    }
}
