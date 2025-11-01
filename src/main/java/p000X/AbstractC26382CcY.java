package p000X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.facebook.base.fragment.AbstractNavigableFragment;

/* renamed from: X.CcY */
/* loaded from: classes6.dex */
public abstract class AbstractC26382CcY {
    public static final void A00(AbstractNavigableFragment abstractNavigableFragment, boolean z) {
        FragmentActivity fragmentActivityRequireActivity;
        int i;
        Activity activityA1Q = abstractNavigableFragment.A1Q();
        if (activityA1Q == null || !activityA1Q.isInMultiWindowMode()) {
            int iA04 = AbstractC22358AkJ.A04(abstractNavigableFragment.requireContext());
            if (z) {
                fragmentActivityRequireActivity = abstractNavigableFragment.requireActivity();
                i = 7;
                if (iA04 == 2) {
                    i = 6;
                }
            } else {
                fragmentActivityRequireActivity = abstractNavigableFragment.requireActivity();
                i = -1;
            }
            AbstractC55342df.A00(fragmentActivityRequireActivity, i);
        }
    }
}
