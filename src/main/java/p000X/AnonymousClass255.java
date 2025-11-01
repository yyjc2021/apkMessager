package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.mapbox.mapboxsdk.BuildConfig;
import dalvik.annotation.optimization.NeverInline;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* renamed from: X.255 */
/* loaded from: classes2.dex */
public final class AnonymousClass255 {
    public final C1Ae A00;

    public AnonymousClass255(C1Ae c1Ae) {
        this.A00 = c1Ae;
    }

    @NeverInline
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "HARD_BLOCK_SCREEN_ELIGIBILITY";
            case 2:
                return "WAI_CONNECTION_DISABLED_ELIGIBILITY";
            case 3:
                return "INLINE_REPLY_BLOCK_ELIGIBILITY";
            case 4:
                return "SOFT_BLOCK_SCREEN_LAUNCHED";
            default:
                return "SOFT_BLOCK_SCREEN_ELIGIBILITY";
        }
    }

    public final boolean A01(FbUserSession fbUserSession, Integer num) {
        PrivacyContext privacyContext;
        String strA00;
        String str;
        String str2;
        C24750yX.A0G(num, 0);
        C24750yX.A0G(fbUserSession, 1);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A07;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAcD = mobileConfigUnsafeContext.AcD(c1do, 36318415253682011L);
        boolean zAcD2 = mobileConfigUnsafeContext.AcD(c1do, 36318415254075231L);
        boolean zAcD3 = mobileConfigUnsafeContext.AcD(c1do, 36318415253813085L);
        long jAxU = mobileConfigUnsafeContext.AxU(c1do, 36599890232415398L);
        C17380kK c17380kK = (C17380kK) AbstractC272018e.A08(null, this.A00.A00.A00, 18);
        long days = TimeUnit.MILLISECONDS.toDays(Calendar.getInstance().getTimeInMillis() - C17380kK.A00(c17380kK, c17380kK.A01).A00);
        boolean z = days <= jAxU * 7;
        if (zAcD) {
            if (zAcD2) {
                C18960nH.A0F("PeriodicDeprecationUtil", "isLemonBuildDeprecationEnabled=true");
                PrivacyContextCoding privacyContextCoding = PrivacyContextCoding.$redex_init_class;
                privacyContext = C3FN.A00;
                C272118f.A01(65933);
                strA00 = A00(num);
                if (z) {
                    str2 = "LEMON_BUILD_NEW_BUILD_EXEMPT_FROM_HARD_BLOCK";
                    AbstractC70273Kf.A00(privacyContext, strA00, str2);
                    return false;
                }
                str = "LEMON_BUILD_DEPRECATION";
                AbstractC70273Kf.A00(privacyContext, strA00, str);
                return true;
            }
            if (zAcD3 && days > mobileConfigUnsafeContext.AxI(36599890230645923L) * 7) {
                PrivacyContextCoding privacyContextCoding2 = PrivacyContextCoding.$redex_init_class;
                privacyContext = C3FN.A00;
                C272118f.A01(65933);
                strA00 = A00(num);
                if (z) {
                    str2 = "ROLLING_DEPRECATION_NEW_BUILD_EXEMPT_FROM_HARD_BLOCK";
                    AbstractC70273Kf.A00(privacyContext, strA00, str2);
                    return false;
                }
                str = "BUILD_HAS_EXPIRED";
                AbstractC70273Kf.A00(privacyContext, strA00, str);
                return true;
            }
        }
        return false;
    }

    public final boolean A02(Integer num) {
        C24750yX.A0G(num, 1);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A07;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAcD = mobileConfigUnsafeContext.AcD(c1do, 36318415253682011L);
        boolean zAcD2 = mobileConfigUnsafeContext.AcD(c1do, 36318415253747548L);
        C271818c c271818cA00 = C271818c.A00(65933);
        C17380kK c17380kK = (C17380kK) C18O.A0d(this.A00.A00.A00, 18);
        long j = C17380kK.A00(c17380kK, c17380kK.A01).A00;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long days = timeUnit.toDays(Calendar.getInstance().getTimeInMillis() - j);
        boolean z = days < mobileConfigUnsafeContext.AxU(c1do, 36599890232415398L) * 7;
        if (zAcD && zAcD2) {
            if (z) {
                PrivacyContextCoding privacyContextCoding = PrivacyContextCoding.$redex_init_class;
                PrivacyContext privacyContext = C3FN.A00;
                c271818cA00.get();
                AbstractC70273Kf.A00(privacyContext, A00(num), "NEW_BUILD_EXEMPT_FROM_SOFT_BLOCK");
            } else {
                long jAxU = mobileConfigUnsafeContext.AxU(c1do, 36599890230645923L);
                long jAxU2 = mobileConfigUnsafeContext.AxU(c1do, 36599890230842532L);
                long jAxU3 = mobileConfigUnsafeContext.AxU(c1do, 36599890232349861L);
                long jAxU4 = mobileConfigUnsafeContext.AxU(c1do, 36599890232480935L);
                C271818c c271818cA002 = C271818c.A00(65663);
                long j2 = (jAxU - jAxU2) * 7;
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c271818cA002.get();
                if (days < j2) {
                    C48c c48cEdit = fbSharedPreferences.edit();
                    c48cEdit.Co4(AbstractC69503Fz.A00);
                    c48cEdit.Co4(AbstractC69503Fz.A01);
                    c48cEdit.Co4(AbstractC69503Fz.A02);
                    c48cEdit.commit();
                    return false;
                }
                long jAxM = fbSharedPreferences.AxM(AbstractC69503Fz.A02, Calendar.getInstance().getTimeInMillis());
                int iAtr = ((FbSharedPreferences) c271818cA002.get()).Atr(AbstractC69503Fz.A01, 0);
                if (timeUnit.toSeconds(Calendar.getInstance().getTimeInMillis() - jAxM) >= jAxU3 && iAtr < jAxU4) {
                    FbSharedPreferences fbSharedPreferences2 = (FbSharedPreferences) c271818cA002.get();
                    C28051Cd c28051Cd = AbstractC69503Fz.A00;
                    String strBGH = fbSharedPreferences2.BGH(c28051Cd);
                    if (strBGH == null) {
                        C48c c48cEdit2 = ((FbSharedPreferences) c271818cA002.get()).edit();
                        c271818cA00.get();
                        c48cEdit2.CkF(c28051Cd, BuildConfig.VERSION_NAME);
                        c48cEdit2.commit();
                    } else {
                        c271818cA00.get();
                        if (!strBGH.equals(BuildConfig.VERSION_NAME)) {
                            c271818cA00.get();
                            C18960nH.A0F("PeriodicDeprecationUtil", AbstractC10760Rg.A0x("softBlockEnabledAppVersion=", strBGH, " != appVersionInfo.versionName=", BuildConfig.VERSION_NAME));
                            return false;
                        }
                    }
                    PrivacyContextCoding privacyContextCoding2 = PrivacyContextCoding.$redex_init_class;
                    PrivacyContext privacyContext2 = C3FN.A00;
                    c271818cA00.get();
                    AbstractC70273Kf.A00(privacyContext2, A00(num), "BUILD_IS_GOING_TO_EXPIRE");
                    return true;
                }
            }
        }
        return false;
    }
}
