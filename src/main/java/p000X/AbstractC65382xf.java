package p000X;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC65382xf {
    public static final boolean A00(C45201yg c45201yg, Function1 function1) {
        List<C2Q9> list = c45201yg.A00;
        C24750yX.A0C(list);
        if (!list.isEmpty() && (!(list instanceof Collection) || !list.isEmpty())) {
            for (C2Q9 c2q9 : list) {
                List list2 = (List) function1.invoke(c2q9.A06);
                List list3 = (List) function1.invoke(c2q9.A05);
                if (!list3.isEmpty() || !list2.isEmpty()) {
                    if (list2.size() != list3.size() || !list2.equals(list3)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
