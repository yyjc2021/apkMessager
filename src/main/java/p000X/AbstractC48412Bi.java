package p000X;

import androidx.fragment.app.Fragment;
import java.util.Collections;
import java.util.List;

/* renamed from: X.2Bi */
/* loaded from: classes2.dex */
public abstract class AbstractC48412Bi {
    public static final List A00(Fragment fragment) {
        List listEmptyList;
        if (fragment.isAdded()) {
            listEmptyList = (fragment.mHost != null ? fragment.mChildFragmentManager : fragment.getChildFragmentManager()).A0U.A0B();
        } else {
            listEmptyList = Collections.emptyList();
        }
        C24750yX.A0C(listEmptyList);
        return listEmptyList;
    }
}
