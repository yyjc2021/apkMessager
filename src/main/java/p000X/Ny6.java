package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.debug.SeguePreviewSettingsActivity;

/* loaded from: classes9.dex */
public final class Ny6 implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f2950$t;
    public final Object A00;

    public Ny6(Object obj, int i) {
        this.f2950$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4GU
    public final void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        THE the;
        switch (this.f2950$t) {
            case 0:
                C56319S0n c56319S0n = (C56319S0n) this.A00;
                if (c28051Cd.equals(C24N.A04) && (the = c56319S0n.A1W) != null) {
                    the.A03(C18P.A1Y(c56319S0n.A1b));
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(c28051Cd, 1);
                if (c28051Cd.equals(C23A.A0o)) {
                    C46221Lu6.A00((C46221Lu6) this.A00);
                    break;
                }
                break;
            case 2:
                ((InterfaceC50465OUa) this.A00).CAt();
                break;
            default:
                C24750yX.A0G(c28051Cd, 1);
                if (c28051Cd.equals(AbstractC121185nL.A0B)) {
                    SeguePreviewSettingsActivity.A05((SeguePreviewSettingsActivity) this.A00);
                    break;
                }
                break;
        }
    }
}
