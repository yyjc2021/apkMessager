package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes6.dex */
public final class CYL {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final void A00() {
        C48c c48cA0A = C273418w.A0A(this.A01);
        C28051Cd c28051Cd = C1DM.A0C;
        String str = ((InterfaceC90234Iy) C273418w.A0D(this.A02)).Ax1().mUserId;
        C24750yX.A0C(str);
        C18N.A1I(c48cA0A, C18O.A0K(C1DM.A1B, str), false);
    }

    public final boolean A01() {
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A01);
        C28051Cd c28051Cd = C1DM.A0C;
        String str = ((InterfaceC90234Iy) C273418w.A0D(this.A02)).Ax1().mUserId;
        C24750yX.A0C(str);
        return fbSharedPreferencesA0B.Ac7(C18O.A0K(C1DM.A1B, str), true);
    }
}
