package p000X;

import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2wF */
/* loaded from: classes2.dex */
public final class C64592wF {
    public final C0M4 A01 = C271818c.A00(65663);
    public final C0M4 A00 = C271818c.A00(131160);

    @NeverInline
    public C64592wF() {
    }

    public boolean A00() {
        C1BN.A0B();
        C28991He c28991HeA0N = C18O.A0N();
        C0M4 c0m4 = this.A01;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        C28051Cd c28051CdA0T = C18N.A0T(c28991HeA0N.A0n);
        C24750yX.A0G(c28051CdA0T, 1);
        String strA3Y = ((C19F) fbSharedPreferencesA0Q).A3Y(c28051CdA0T, XplatRemoteAsset.UNKNOWN);
        return C18O.A06(C18N.A0Q(c0m4), C18N.A0T(c28991HeA0N.A0o)) >= C18P.A0D(this.A00) && !TextUtils.isEmpty(strA3Y) && strA3Y.equals("zero_balance");
    }
}
