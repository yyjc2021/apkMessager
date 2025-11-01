package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Cwk */
/* loaded from: classes6.dex */
public final class C27528Cwk {
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final C273418w A01 = C18N.A0L();
    public final C273418w A02 = C273518x.A00(82231);

    @NeverInline
    public final Long A00() {
        C0M4 c0m4 = this.A01.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28061Ce c28061Ce = C1DM.A6J;
        if (fbSharedPreferencesA0R.BRj(c28061Ce)) {
            return Long.valueOf(C18O.A06(C18N.A0R(c0m4), c28061Ce));
        }
        return null;
    }
}
