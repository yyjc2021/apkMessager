package p000X;

import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes9.dex */
public final class NiY implements OTY {
    public static final C28051Cd A01 = C18N.A0S(AbstractC28041Cc.A04, "/ard_versioned_capability_experiment");
    public final C0M4 A00 = AbstractC93744aC.A0F();

    public static final NiY A00() {
        return new NiY();
    }

    @Override // p000X.OTY
    public boolean AEp(VersionedCapability versionedCapability, String str) {
        C0M4 c0m4 = this.A00;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        C28051Cd c28051Cd = A01;
        String strName = versionedCapability.name();
        String strA0b = AbstractC44813L6s.A0b(c28051Cd, fbSharedPreferencesA0Q, strName);
        boolean z = false;
        if (!AbstractC57752iI.A00(str, strA0b)) {
            C48c c48cA0V = C18P.A0V(c0m4);
            if (strA0b == null || str != null) {
                c48cA0V.CkF(C18N.A0S(c28051Cd, strName), str);
                z = true;
            } else {
                c48cA0V.Co4(C18N.A0S(c28051Cd, strName));
            }
            c48cA0V.commit();
        }
        return z;
    }
}
