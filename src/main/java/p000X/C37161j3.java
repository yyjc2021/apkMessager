package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.1j3 */
/* loaded from: classes2.dex */
public final class C37161j3 {
    public final /* synthetic */ C37141j1 A00;

    public C37161j3(C37141j1 c37141j1) {
        this.A00 = c37141j1;
    }

    public final void A00(C28E c28e, String str, String str2, Set set) {
        C37141j1 c37141j1 = this.A00;
        List listA0m = AbstractC12100Xa.A0m(set);
        Set set2 = C37141j1.A07;
        listA0m.size();
        Set set3 = c37141j1.A00;
        if (!set3.isEmpty()) {
            if ((listA0m instanceof Collection) && listA0m.isEmpty()) {
                return;
            }
            Iterator it = listA0m.iterator();
            while (it.hasNext()) {
                if (set3.contains(it.next())) {
                }
            }
            return;
        }
        if ("com.facebook.orca.ACTION_MULTIPLE_THREADS_UPDATED_FOR_UI".equals(str) || "com.facebook.orca.ACTION_MULTIPLE_THREADS_REMOVED_FOR_UI".equals(str)) {
            C865240z c865240z = (C865240z) c37141j1.A03.A00.get();
            Set set4 = C37141j1.A07;
            Iterator it2 = listA0m.iterator();
            while (it2.hasNext()) {
                ThreadSummary threadSummaryA05 = ((C36611i3) c865240z.A00.A00.get()).A05((ThreadKey) it2.next());
                if (threadSummaryA05 == null || !AbstractC12100Xa.A15(set4, threadSummaryA05.A0c)) {
                }
            }
            return;
        }
        if ("com.facebook.orca.ACTION_MONTAGE_THREAD_LIST_UPDATED_FOR_UI".equals(str)) {
            return;
        }
        c37141j1.A04.COe(c28e, str2);
    }
}
