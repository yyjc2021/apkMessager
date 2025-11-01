package p000X;

import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.4lM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99834lM {
    public static void A00(String str, String str2) {
        MobileConfigManagerHolderImpl mobileConfigManagerHolderImplA00;
        C1B0 c1b0A01 = AbstractC98824jb.A01((MobileConfigUnsafeContext) C272118f.A01(16391));
        if (c1b0A01 == null || (mobileConfigManagerHolderImplA00 = C1Ao.A00(c1b0A01.Axm())) == null) {
            return;
        }
        mobileConfigManagerHolderImplA00.logError("FAILED_CONFIG_LEVEL_CONSISTENCY", str, str2);
    }
}
