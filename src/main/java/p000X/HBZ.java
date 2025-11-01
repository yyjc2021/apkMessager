package p000X;

import com.facebook.xapp.messaging.clockskew.C0372x69b2e8f6;

/* loaded from: classes7.dex */
public final class HBZ implements Runnable {
    public static final String __redex_internal_original_name = "ClockSkewChecker$ClockSkewCheckerOnInitBroadcastReceiverRegistration$1";
    public final /* synthetic */ C0372x69b2e8f6 A00;

    public HBZ(C0372x69b2e8f6 c0372x69b2e8f6) {
        this.A00 = c0372x69b2e8f6;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ((GKN) this.A00.A01.get()).A00();
        } catch (FQN e) {
            C18960nH.A0H("com.facebook.xapp.messaging.clockskew.ClockSkewChecker$ClockSkewCheckerOnInitBroadcastReceiverRegistration", "Exception in clock skew check", e);
        }
    }
}
