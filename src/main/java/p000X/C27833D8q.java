package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.D8q, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27833D8q {
    public final Class A00;
    public final List A01 = AbstractC16250gj.A1E(new C43769Kkr(this, 30));

    public C27833D8q(Class cls) {
        this.A00 = cls;
    }

    public static void A00(C27480Cvp c27480Cvp, Class cls, Function2 function2) {
        c27480Cvp.A00.A00.put(new C27833D8q(cls), new HTW(function2, 17));
    }

    public static void A01(C27209Cqe c27209Cqe, Class cls, Function1 function1) {
        C27833D8q c27833D8q = new C27833D8q(cls);
        LinkedHashMap linkedHashMap = c27209Cqe.A02;
        C27480Cvp c27480Cvp = new C27480Cvp(c27209Cqe);
        function1.invoke(c27480Cvp);
        linkedHashMap.put(c27833D8q, c27480Cvp.A00);
    }

    public final boolean A02(Object obj) {
        C24750yX.A0G(obj, 0);
        List list = this.A01;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!AbstractC165627oS.A1Z(obj, (Function1) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }
}
