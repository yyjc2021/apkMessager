package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.J6s */
/* loaded from: classes8.dex */
public abstract class AbstractC40255J6s {
    public final boolean A00() {
        if (!(this instanceof C39701ItT)) {
            return false;
        }
        List list = ((C39701ItT) this).A04;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof KPU) {
                return true;
            }
        }
        return false;
    }
}
