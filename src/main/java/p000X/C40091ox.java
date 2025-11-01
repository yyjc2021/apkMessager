package p000X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40091ox {
    public final C40111oz A00;

    public C40091ox(Fragment fragment) {
        this.A00 = new C40111oz(fragment, (C40101oy) new C271918d(66014).get());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        boolean z;
        Fragment fragment;
        C40091ox c40091oxApp;
        boolean z2;
        List listA0B;
        C40091ox c40091oxApp2;
        C40111oz c40111oz = this.A00;
        boolean z3 = c40111oz.A02;
        Fragment fragment2 = c40111oz.A04;
        if (fragment2.isResumed() && fragment2.mUserVisibleHint) {
            z = true;
            if (fragment2.isHidden()) {
            }
        } else {
            z = false;
        }
        c40111oz.A02 = z;
        if (z != z3) {
            C40111oz.A02(c40111oz);
            if (fragment2 instanceof AbstractC48312Ay) {
                Fragment fragment3 = fragment2.mParentFragment;
                if (fragment3 != null) {
                    listA0B = AbstractC48412Bi.A00(fragment3);
                } else {
                    FragmentActivity activity = fragment2.getActivity();
                    listA0B = activity != null ? activity.BH4().A0U.A0B() : Collections.emptyList();
                    C24750yX.A0C(listA0B);
                }
                int size = listA0B.size();
                for (int i = 0; i < size; i++) {
                    LifecycleOwner lifecycleOwner = (Fragment) listA0B.get(i);
                    if (lifecycleOwner != fragment2 && (lifecycleOwner instanceof C4Le) && (c40091oxApp2 = ((C4Le) lifecycleOwner).App()) != null) {
                        int i2 = c40111oz.A02 ? 1 : -1;
                        C40111oz c40111oz2 = c40091oxApp2.A00;
                        c40111oz2.A00 += i2;
                        C40111oz.A02(c40111oz2);
                        C40111oz.A00(c40111oz2);
                    }
                }
            }
            if (z3 && !c40111oz.A02 && (fragment = fragment2.mParentFragment) != 0 && fragment.isResumed() && AbstractC48412Bi.A00(fragment).isEmpty() && (fragment instanceof C4Le) && (c40091oxApp = ((C4Le) fragment).App()) != null) {
                C40111oz c40111oz3 = c40091oxApp.A00;
                if (c40111oz3.A02 && c40111oz3.A01) {
                    z2 = true;
                    if (c40111oz3.A00 > 0) {
                    }
                    c40111oz3.A03 = z2;
                    C40111oz.A01(c40111oz3);
                    C40111oz.A00(c40111oz3);
                } else {
                    z2 = false;
                    c40111oz3.A03 = z2;
                    C40111oz.A01(c40111oz3);
                    C40111oz.A00(c40111oz3);
                }
            }
        }
        C40111oz.A00(c40111oz);
    }
}
