package p000X;

import android.net.Uri;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.GKk */
/* loaded from: classes7.dex */
public final class C34374GKk {
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = ECG.A0N();

    public static final C28051Cd A00(ThreadSummary threadSummary) {
        C28051Cd c28051Cd = C1DM.A08;
        return C18O.A0K(C1DM.A46.A06(Uri.encode(AbstractC93744aC.A0n(threadSummary.A0i))), "/restrict_group_warning_dismissed");
    }

    public final void A01(ThreadSummary threadSummary, List list) {
        C02M.A05("GroupThreadRestrictWarningCardDismissalController.setDismissedRestrictWarningUserIds", -948350951);
        try {
            C48c c48cA0A = C273418w.A0A(this.A01);
            c48cA0A.CkF(A00(threadSummary), C18O.A0j(".", list, null));
            c48cA0A.commit();
            C02M.A00(-378058593);
        } catch (Throwable th) {
            C02M.A00(1006651335);
            throw th;
        }
    }

    public final boolean A02(ThreadSummary threadSummary, List list) {
        int i;
        int i2;
        boolean zContainsAll = true;
        C02M.A05("GroupThreadRestrictWarningCardDismissalController.isRestrictWarningCardDismissed", -53538571);
        try {
            if (threadSummary.A0i.A1J() || C2TH.A07(threadSummary)) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list) {
                    if (((C113355Tl) C273418w.A0D(this.A00)).A0B(threadSummary, ((User) obj).A0n)) {
                        arrayListA0t.add(obj);
                    }
                }
            }
            if (list.isEmpty()) {
                C02M.A05("GroupThreadRestrictWarningCardDismissalController.removeRestrictWarningCardDismissed", 1034424267);
                try {
                    C48c c48cA0A = C273418w.A0A(this.A01);
                    c48cA0A.Co4(A00(threadSummary));
                    c48cA0A.commit();
                    C02M.A00(-1749152571);
                    i2 = 2042272642;
                    C02M.A00(i2);
                    return zContainsAll;
                } catch (Throwable th) {
                    th = th;
                    i = -736594392;
                    C02M.A00(i);
                    throw th;
                }
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(C18N.A0Z(it).A0n.f3830id);
            }
            C02M.A05("GroupThreadRestrictWarningCardDismissalController.getDismissedRestrictWarningUserIds", -118627620);
            try {
                HashSet hashSetA0h = AbstractC12100Xa.A0h(AbstractC18130li.A0N(AbstractC93754aD.A0q(C273418w.A0B(this.A01), A00(threadSummary)), new String[]{"."}, 0));
                C02M.A00(-1471588581);
                zContainsAll = hashSetA0h.containsAll(arrayListA1R);
                if (zContainsAll && arrayListA1R.size() != hashSetA0h.size()) {
                    A01(threadSummary, arrayListA1R);
                }
                i2 = -1199031928;
                C02M.A00(i2);
                return zContainsAll;
            } catch (Throwable th2) {
                th = th2;
                i = -1221836042;
                C02M.A00(i);
                throw th;
            }
        } catch (Throwable th3) {
            C02M.A00(224600721);
            throw th3;
        }
    }
}
