package p000X;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* renamed from: X.2gw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57022gw extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public final /* synthetic */ C56982gs A00;

    @Override // android.telephony.TelephonyCallback.DisplayInfoListener
    public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        this.A00.A0G(telephonyDisplayInfo);
    }
}
