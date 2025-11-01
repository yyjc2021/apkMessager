package p000X;

import com.facebook.location.providers.FbLocationStatusMonitor;
import com.facebook.messenger.app.accountcustomdata.MessengerAccountCustomDataListener;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes9.dex */
public final class Ny5 implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f2949$t;
    public final Object A00;

    public Ny5(Object obj, int i) {
        this.f2949$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        switch (this.f2949$t) {
            case 0:
                FbLocationStatusMonitor fbLocationStatusMonitor = (FbLocationStatusMonitor) this.A00;
                String str = FbLocationStatusMonitor.A09;
                if (c28051Cd.equals(((C28991He) AbstractC272018e.A05(69206)).A01("location_interstitial"))) {
                    FbLocationStatusMonitor.A00(C1BN.A01(), fbLocationStatusMonitor);
                    break;
                }
                break;
            case 1:
                C114155Xi c114155Xi = (C114155Xi) this.A00;
                C273418w.A07(c114155Xi.A01).A06(new HA8(c114155Xi));
                break;
            default:
                MessengerAccountCustomDataListener messengerAccountCustomDataListener = (MessengerAccountCustomDataListener) this.A00;
                C28061Ce c28061Ce = C1DM.A7S;
                if (c28061Ce.equals(c28051Cd)) {
                    C18N.A0Q(messengerAccountCustomDataListener.A04).DH1(messengerAccountCustomDataListener.A06, c28061Ce);
                }
                MessengerAccountCustomDataListener.A00(messengerAccountCustomDataListener);
                break;
        }
    }
}
