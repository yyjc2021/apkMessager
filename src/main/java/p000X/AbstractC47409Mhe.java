package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.Mhe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47409Mhe {
    public static final boolean A00(Bundle bundle, Fragment fragment, boolean z) {
        LifecycleOwner targetFragment = fragment.getTargetFragment();
        if (targetFragment instanceof OVB) {
            C09V.A04(fragment);
            if (((OVB) targetFragment).C6o(bundle, fragment.mTargetRequestCode, z)) {
                return true;
            }
        }
        LifecycleOwner lifecycleOwner = fragment.mParentFragment;
        if (lifecycleOwner instanceof OVB) {
            C09V.A04(fragment);
            if (((OVB) lifecycleOwner).C6o(bundle, fragment.mTargetRequestCode, z)) {
                return true;
            }
        }
        LayoutInflater.Factory activity = fragment.getActivity();
        if (activity instanceof OVB) {
            C09V.A04(fragment);
            if (((OVB) activity).C6o(bundle, fragment.mTargetRequestCode, z)) {
                return true;
            }
        }
        return false;
    }
}
