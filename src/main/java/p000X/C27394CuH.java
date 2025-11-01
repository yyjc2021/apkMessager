package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.CuH */
/* loaded from: classes6.dex */
public final class C27394CuH {
    public void A00(ImmutableList.Builder builder, ImmutableList immutableList, long j) {
        Iterator<E> it = immutableList.iterator();
        int i = 0;
        while (it.hasNext()) {
            E6T e6t = (E6T) it.next();
            if ((e6t instanceof BVI) && ((BVI) e6t).A00 == j) {
                if (i == -1 || i == AnonymousClass001.A05(immutableList)) {
                    return;
                }
                int size = immutableList.size();
                for (int i2 = i + 1; i2 < size; i2++) {
                    E6T e6t2 = (E6T) immutableList.get(i2);
                    if (!(e6t2 instanceof C30433EMw)) {
                        if (!(e6t2 instanceof BVI)) {
                            throw C18N.A16();
                        }
                        return;
                    }
                    StaticUnitConfig staticUnitConfig = C22806As0.A04;
                    ThreadSummary threadSummary = ((C30433EMw) e6t2).A00;
                    C24750yX.A0G(staticUnitConfig, 1);
                    C673133l c673133l = new C673133l(null, staticUnitConfig);
                    c673133l.A00 = threadSummary;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) c673133l);
                }
                return;
            }
            i++;
        }
    }
}
