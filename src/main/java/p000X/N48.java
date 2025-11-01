package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N48 {
    public static final void A00(Throwable th, Function0 function0) {
        A01(th, function0);
    }

    public static final void A01(Throwable th, Function0 function0) {
        List list;
        C24750yX.A0G(th, 0);
        List listA00 = AbstractC268416t.A00.A00(th);
        if (!(listA00 instanceof Collection) || !listA00.isEmpty()) {
            Iterator it = listA00.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof OKC) {
                    return;
                }
            }
        }
        try {
            list = (List) function0.invoke();
        } catch (Throwable th2) {
            th = th2;
        }
        if (list.isEmpty()) {
            return;
        }
        th = new OKC();
        th.trace = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22810u3.A01(th, th);
    }
}
