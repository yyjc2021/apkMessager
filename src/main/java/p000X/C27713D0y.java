package p000X;

import androidx.fragment.app.Fragment;

/* renamed from: X.D0y */
/* loaded from: classes6.dex */
public final class C27713D0y {
    public static final void A00(Fragment fragment) {
        while (fragment != null) {
            if (fragment instanceof C56481S9t) {
                fragment.getParentFragmentManager().A0v();
            }
            fragment = fragment.mParentFragment;
        }
    }
}
