package p000X;

import android.content.Context;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.wearable.common.comms.hera.shared.host.mwa.MwaExistance;

/* renamed from: X.4e6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC95784e6 {
    public static Boolean A00;

    public static final boolean A00(Context context) {
        C24750yX.A0G(context, 0);
        if (!((MobileConfigUnsafeContext) C4e7.A00()).Ac4(2342163958499394537L)) {
            C18960nH.A0F("HeraAdvancedChecker", "Hera plugin is disabled by killSwitch");
            return false;
        }
        if (((MobileConfigUnsafeContext) C4e7.A00()).Ac4(36320949284783071L)) {
            C18960nH.A0F("HeraAdvancedChecker", "Hera plugin bypass MWA installation check for developers");
            return true;
        }
        Boolean boolValueOf = A00;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(MwaExistance.isMwaInstalled(context, false));
            A00 = boolValueOf;
        }
        if (!C24750yX.areEqual(boolValueOf, false)) {
            return true;
        }
        C18960nH.A0E("HeraAdvancedChecker", "MWA installation is required for Hera plugin. Please install MWA.");
        return false;
    }
}
