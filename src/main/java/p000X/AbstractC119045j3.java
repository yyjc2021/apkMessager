package p000X;

import com.facebook.mobileconfig.factory.MobileConfigValueSource;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.5j3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC119045j3 {
    public static final boolean A00(FbSharedPreferences fbSharedPreferences, int i) {
        InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(fbSharedPreferences, 1);
        C28051Cd c28051Cd = C119035j2.A03;
        boolean zAc7 = fbSharedPreferences.Ac7(c28051Cd, false);
        C28051Cd c28051Cd2 = C119035j2.A04;
        int iAtr = fbSharedPreferences.Atr(c28051Cd2, -1);
        if (fbSharedPreferences.BRj(c28051Cd) && fbSharedPreferences.BRj(c28051Cd2) && i == iAtr) {
            return zAc7;
        }
        C1DO c1doA02 = AbstractC62132rj.A02();
        c1doA02.A06 = true;
        boolean zA1V = C18N.A1V(c1doA02, interfaceC90164IoA0B, 36312294925865687L);
        MobileConfigValueSource mobileConfigValueSource = c1doA02.A04.A00;
        if (mobileConfigValueSource != MobileConfigValueSource.SERVER && mobileConfigValueSource != MobileConfigValueSource.OVERRIDE) {
            return false;
        }
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.putBoolean(c28051Cd, zA1V);
        c48cEdit.Ck8(c28051Cd2, i);
        c48cEdit.commit();
        return zA1V;
    }
}
