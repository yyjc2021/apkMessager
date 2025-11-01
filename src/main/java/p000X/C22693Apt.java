package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Apt */
/* loaded from: classes6.dex */
public final class C22693Apt {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;

    public C22693Apt(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C18N.A0L();
        Integer num = C0RG.A01;
        this.A04 = C22590Ao9.A00(num, this, 12);
        this.A03 = C22590Ao9.A00(num, this, 11);
        this.A02 = C22590Ao9.A00(num, this, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC22700Aq0 A00() {
        EnumC22700Aq0 enumC22700Aq0;
        C0K4 c0k4 = this.A04;
        if (!C18P.A1Z(c0k4) && !C18P.A1Z(this.A03) && !C18P.A1Z(this.A02)) {
            return EnumC22700Aq0.A03;
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36325081043392602L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36325081043458139L);
        boolean zAc43 = mobileConfigUnsafeContext.Ac4(36325081043327065L);
        long jAxI = mobileConfigUnsafeContext.AxI(36606556020482016L);
        long jAxI2 = mobileConfigUnsafeContext.AxI(36606556020547553L);
        long jAxI3 = mobileConfigUnsafeContext.AxI(36606556020613090L) * 86400;
        long jAxI4 = mobileConfigUnsafeContext.AxI(36606556020678627L) * 86400;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0M4 c0m4 = this.A01.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28051Cd c28051Cd = AbstractC103204s7.A0c;
        int iAtr = fbSharedPreferencesA0R.Atr(c28051Cd, 0);
        FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m4);
        C28051Cd c28051Cd2 = AbstractC103204s7.A0a;
        int iAtr2 = fbSharedPreferencesA0R2.Atr(c28051Cd2, 0);
        long jAxM = C18N.A0R(c0m4).AxM(AbstractC103204s7.A0d, jCurrentTimeMillis);
        long jAxM2 = (jCurrentTimeMillis - C18N.A0R(c0m4).AxM(AbstractC103204s7.A0b, jCurrentTimeMillis)) / 1000;
        long j = (jCurrentTimeMillis - jAxM) / 1000;
        if (C18P.A1Z(this.A02) && zAc43) {
            enumC22700Aq0 = EnumC22700Aq0.A02;
        } else if (C18P.A1Z(this.A03) && zAc42) {
            if (iAtr2 < jAxI2) {
                enumC22700Aq0 = EnumC22700Aq0.A04;
            } else if (jAxM2 >= jAxI4) {
                C48c c48cA0U = C18P.A0U(c0m4);
                c48cA0U.Ck8(c28051Cd2, 0);
                c48cA0U.commitImmediately();
                enumC22700Aq0 = EnumC22700Aq0.A04;
            }
        } else if (!C18P.A1Z(c0k4) || !zAc4) {
            enumC22700Aq0 = EnumC22700Aq0.A03;
        } else if (iAtr < jAxI) {
            enumC22700Aq0 = EnumC22700Aq0.A05;
        } else if (j >= jAxI3) {
            C48c c48cA0U2 = C18P.A0U(c0m4);
            c48cA0U2.Ck8(c28051Cd, 0);
            c48cA0U2.commitImmediately();
            enumC22700Aq0 = EnumC22700Aq0.A05;
        }
        C78343kV.A03.A05("MsgrRtcUpgradePolicyDeprecationUtil", AnonymousClass001.A0Z(enumC22700Aq0, "RUP Block determined: ", AnonymousClass001.A0k()), new Object[0]);
        return enumC22700Aq0;
    }
}
