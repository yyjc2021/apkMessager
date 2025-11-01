package p000X;

import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyDisplayInfo;
import java.util.List;

/* renamed from: X.3lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC78953lj implements Runnable {
    public static final String __redex_internal_original_name = "CellDiagnostics$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C56982gs A01;

    public RunnableC78953lj(C56982gs c56982gs, int i) {
        this.A01 = c56982gs;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C56982gs c56982gs = this.A01;
        if (c56982gs.A03 != null) {
            PhoneStateListener phoneStateListener = c56982gs.A00;
            if (phoneStateListener == null) {
                phoneStateListener = new PhoneStateListener() { // from class: X.3lk
                    @Override // android.telephony.PhoneStateListener
                    public void onCellInfoChanged(List list) {
                        C56982gs.A0N(this.A00.A01, list);
                    }

                    @Override // android.telephony.PhoneStateListener
                    public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                        this.A00.A01.A0G(telephonyDisplayInfo);
                    }

                    @Override // android.telephony.PhoneStateListener
                    public void onServiceStateChanged(ServiceState serviceState) {
                        C56982gs.A0E(serviceState, this.A00.A01);
                    }

                    @Override // android.telephony.PhoneStateListener
                    public void onSignalStrengthsChanged(SignalStrength signalStrength) {
                        C56982gs.A0F(signalStrength, this.A00.A01);
                    }
                };
                c56982gs.A00 = phoneStateListener;
            }
            c56982gs.A03.A09(phoneStateListener, this.A00);
        }
    }
}
