package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacypermissionsnapshots.p097fb.FBPrivacyPermissionLastLookupStore;

/* loaded from: classes10.dex */
public abstract class QZO {
    public static final C28061Ce A01 = AbstractC28041Cc.A0B.A06("privacy_permission_snapshot/").A06("last_lookup_time_seconds");
    public int A00 = 604800;

    public int A00() {
        try {
            return (int) AbstractC93734aB.A07(((InterfaceC17960lN) ((FBPrivacyPermissionLastLookupStore) this).A00.get()).now());
        } catch (ClassCastException e) {
            C18960nH.A0S("IGPrivacyPermissionLastLookupStore", e, "ClassCastException while converting Milliseconds into Seconds");
            return 0;
        }
    }

    public int A01() {
        try {
            int iAtr = ((FbSharedPreferences) ((FBPrivacyPermissionLastLookupStore) this).A01.get()).Atr(FBPrivacyPermissionLastLookupStore.A02, 0);
            if (iAtr < 0) {
                return 0;
            }
            return iAtr;
        } catch (ClassCastException e) {
            C18960nH.A0Q("com.facebook.privacypermissionsnapshots.fb.FBPrivacyPermissionLastLookupStore", e, "Error while trying to get last lookup timestamp");
            return 0;
        }
    }
}
