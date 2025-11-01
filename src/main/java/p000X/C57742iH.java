package p000X;

import android.telephony.ServiceState;
import android.telephony.TelephonyCallback;

/* renamed from: X.2iH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57742iH extends TelephonyCallback implements TelephonyCallback.ServiceStateListener {
    public final /* synthetic */ C56982gs A00;

    @Override // android.telephony.TelephonyCallback.ServiceStateListener
    public void onServiceStateChanged(ServiceState serviceState) {
        C56982gs.A0E(serviceState, this.A00);
    }
}
