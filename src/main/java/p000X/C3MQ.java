package p000X;

import androidx.fragment.app.Fragment;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.3MQ */
/* loaded from: classes2.dex */
public final class C3MQ {
    public static final C3MQ A00 = new C3MQ();

    public static final void A00(C0X0 c0x0, C3MQ c3mq, List list) {
        Iterator itA00 = C07L.A00(c0x0);
        while (itA00.hasNext()) {
            Fragment fragment = (Fragment) itA00.next();
            if (fragment != null && fragment.isResumed() && fragment.mUserVisibleHint && !fragment.isHidden()) {
                list.add(fragment);
                C0X0 childFragmentManager = fragment.getChildFragmentManager();
                C24750yX.A0C(childFragmentManager);
                A00(childFragmentManager, c3mq, list);
            }
        }
    }

    public static final void A01(C3MQ c3mq, List list, List list2) {
        int iA05;
        List listA0B;
        if (list.isEmpty() || (iA05 = AnonymousClass001.A05(list)) < 0) {
            return;
        }
        while (true) {
            int i = iA05 - 1;
            Fragment fragment = (Fragment) list.get(iA05);
            if (fragment != null && fragment.isResumed() && fragment.mUserVisibleHint && !fragment.isHidden()) {
                list2.add(fragment);
                if (fragment.isAdded()) {
                    listA0B = fragment.getChildFragmentManager().A0U.A0B();
                    C24750yX.A0F(listA0B);
                } else {
                    listA0B = C17700kr.A00;
                }
                A01(c3mq, listA0B, list2);
                return;
            }
            if (i < 0) {
                return;
            } else {
                iA05 = i;
            }
        }
    }
}
