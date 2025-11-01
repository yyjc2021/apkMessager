package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.viewonce.nux.ViewOnceMessageNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Dbu */
/* loaded from: classes6.dex */
public final class C28504Dbu implements E99 {
    public final C273418w A00 = C18N.A0L();
    public final C273418w A01 = C273518x.A00(69337);
    public static final C28051Cd A03 = C1DM.A55;
    public static final C28051Cd A02 = C1DM.A56;
    public static final C28051Cd A04 = C1DM.A57;
    public static final C28051Cd A06 = C1DM.A59;
    public static final C28051Cd A05 = C1DM.A58;

    public static final boolean A00(C28504Dbu c28504Dbu, boolean z) {
        boolean z2;
        C1DO c1do;
        long j;
        C28051Cd c28051Cd;
        C28051Cd c28051Cd2;
        boolean zAc7;
        int iAtr;
        C48c c48cA0U;
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c28504Dbu.A01);
        if (C18N.A1X(C1CO.A08(), 36323023756283645L)) {
            c28051Cd2 = z ? A06 : A05;
            C0M4 c0m4 = c28504Dbu.A00.A00;
            if (!C18N.A0R(c0m4).Ac7(c28051Cd2, false)) {
                c48cA0U = C18P.A0U(c0m4);
                z2 = true;
                C18N.A1I(c48cA0U, c28051Cd2, z2);
                return z2;
            }
            return false;
        }
        z2 = true;
        if (!z) {
            InterfaceC90164Io interfaceC90164IoA09 = C1CO.A09(c0m4A0I);
            c1do = C1DO.A0A;
            if (C18N.A1V(c1do, interfaceC90164IoA09, 36323023756087035L)) {
                j = 36604498732850400L;
                if (C18N.A0A(c1do, C1CO.A09(c0m4A0I), 36604498732850400L) > 0) {
                    c28051Cd = A04;
                    c0m4A0I.get();
                    long jA0A = C18N.A0A(c1do, C1CO.A08(), j);
                    C0M4 c0m42 = c28504Dbu.A00.A00;
                    FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
                    c28051Cd2 = A03;
                    zAc7 = fbSharedPreferencesA0R.Ac7(c28051Cd2, false);
                    iAtr = C18N.A0R(c0m42).Atr(c28051Cd, 0);
                    if (!zAc7) {
                    }
                    C18O.A1H(C18P.A0U(c0m42), c28051Cd, iAtr);
                    c48cA0U = C18P.A0U(c0m42);
                }
            }
            return false;
        }
        if (!AbstractC93754aD.A1Y(((C1296568q) c0m4A0I.get()).A00)) {
            InterfaceC90164Io interfaceC90164IoA092 = C1CO.A09(c0m4A0I);
            c1do = C1DO.A0A;
            j = 36604498732391647L;
            if (C18N.A0A(c1do, interfaceC90164IoA092, 36604498732391647L) > 0) {
                c28051Cd = A02;
                c0m4A0I.get();
                long jA0A2 = C18N.A0A(c1do, C1CO.A08(), j);
                C0M4 c0m422 = c28504Dbu.A00.A00;
                FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m422);
                c28051Cd2 = A03;
                zAc7 = fbSharedPreferencesA0R2.Ac7(c28051Cd2, false);
                iAtr = C18N.A0R(c0m422).Atr(c28051Cd, 0);
                if (!zAc7 && iAtr >= jA0A2) {
                    return false;
                }
                C18O.A1H(C18P.A0U(c0m422), c28051Cd, iAtr);
                c48cA0U = C18P.A0U(c0m422);
            }
        }
        return false;
        C18N.A1I(c48cA0U, c28051Cd2, z2);
        return z2;
    }

    @Override // p000X.E99
    public void Bjf(FbUserSession fbUserSession, C0X0 c0x0) {
        boolean zA0V = C24750yX.A0V(fbUserSession, c0x0);
        if (A00(this, zA0V)) {
            CHG chg = MigBottomSheetDialogFragment.A00;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("IS_SENDER", zA0V);
            ViewOnceMessageNuxFragment viewOnceMessageNuxFragment = new ViewOnceMessageNuxFragment();
            viewOnceMessageNuxFragment.setArguments(bundleA0G);
            viewOnceMessageNuxFragment.A0x(c0x0, AbstractC93724aA.A00(912));
        }
    }
}
