package p000X;

import android.telephony.SignalStrength;
import android.telephony.TelephonyCallback;

/* renamed from: X.2gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57012gv extends TelephonyCallback implements TelephonyCallback.SignalStrengthsListener {
    public final /* synthetic */ C56982gs A00;

    @Override // android.telephony.TelephonyCallback.SignalStrengthsListener
    public void onSignalStrengthsChanged(SignalStrength signalStrength) {
        C56982gs.A0F(signalStrength, this.A00);
    }
}
