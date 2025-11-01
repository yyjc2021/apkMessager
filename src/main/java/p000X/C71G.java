package p000X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.hdmediasends.nux.HdVideosNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import kotlin.jvm.functions.Function1;

/* renamed from: X.71G */
/* loaded from: classes4.dex */
public final class C71G {
    public static final C28051Cd A01 = C1DM.A1p;
    public final C273418w A00 = C273518x.A00(65663);

    public final void A00(C0X0 c0x0, LifecycleOwner lifecycleOwner, EnumC25899CIx enumC25899CIx, Function1 function1) {
        C24750yX.A0G(c0x0, 1);
        C0M4 c0m4 = this.A00.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28051Cd c28051Cd = A01;
        if (!fbSharedPreferencesA0R.Ac7(c28051Cd, false)) {
            CHG chg = MigBottomSheetDialogFragment.A00;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putSerializable("NUX_TRIGGER", enumC25899CIx);
            HdVideosNuxFragment hdVideosNuxFragment = new HdVideosNuxFragment();
            hdVideosNuxFragment.setArguments(bundleA0G);
            hdVideosNuxFragment.A0x(c0x0, "HdVideosNuxFragment");
            if (lifecycleOwner != null) {
                c0x0.A1M(new C187918sn(function1, 0), lifecycleOwner, AbstractC22351AkC.A00(543));
            }
            C18P.A14(c0m4, c28051Cd, true);
        }
    }
}
