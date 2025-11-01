package p000X;

import android.os.Bundle;
import com.facebook.zero.messenger.optin.p120ui.ZeroSettingsBottomSheet;

/* renamed from: X.JUw */
/* loaded from: classes8.dex */
public final class C40844JUw {
    public final void A00(C0X0 c0x0, String str, String str2, String str3, int i) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(c0x0, 0);
        bundleA0C.putString("ARG_CARRIER_NAME", str);
        bundleA0C.putString("ARG_OPTOUT_FLOW", str2);
        bundleA0C.putString("ARG_FEATURE_KEY", str3);
        bundleA0C.putInt("ARG_INSTANCE_KEY", i);
        ZeroSettingsBottomSheet zeroSettingsBottomSheet = new ZeroSettingsBottomSheet();
        zeroSettingsBottomSheet.setArguments(bundleA0C);
        zeroSettingsBottomSheet.A0x(c0x0, "ZeroSettingsBottomSheet");
    }
}
