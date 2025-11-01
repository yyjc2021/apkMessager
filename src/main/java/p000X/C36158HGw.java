package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HGw */
/* loaded from: classes7.dex */
public final class C36158HGw implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String strA00;
        String str;
        HT4 ht4 = (HT4) obj;
        C24750yX.A0G(ht4, 0);
        ImmutableList immutableListA0c = ht4.A0c(-66298368, C31568Eot.class, -170768459);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
        Iterator<E> it = immutableListA0c.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strA0l = ht4A0V.A0l();
            String strA0j = ht4A0V.A0j();
            if (strA0l == null || AbstractC18130li.A0Q(strA0l)) {
                Class<?> cls = getClass();
                Map map = C08O.A03;
                C24750yX.A0G(cls, 1);
                strA00 = AbstractC069208n.A00(cls);
                str = "name is null or empty";
                C18960nH.A0E(strA00, str);
            } else if (strA0j == null || AbstractC18130li.A0Q(strA0j)) {
                Class<?> cls2 = getClass();
                Map map2 = C08O.A03;
                C24750yX.A0G(cls2, 1);
                strA00 = AbstractC069208n.A00(cls2);
                str = "description is null or empty";
                C18960nH.A0E(strA00, str);
            } else {
                arrayListA0y.add(new BT1(strA0l, strA0j, 20));
            }
        }
        return arrayListA0y;
    }
}
