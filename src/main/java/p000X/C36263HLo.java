package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.HLo */
/* loaded from: classes7.dex */
public final class C36263HLo extends AbstractC32586FQk {
    public final C273418w A00 = C18N.A0L();

    public void A00(List list, List list2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C28061Ce c28061Ce = AbstractC33503Fqh.A00;
            C24750yX.A0G(strA0h, 0);
            Iterator itA10 = AnonymousClass001.A10(C273418w.A0B(this.A00).AmS(AbstractC33503Fqh.A00.A06(strA0h)));
            while (itA10.hasNext()) {
                Map.Entry entry = (Map.Entry) C18N.A0o(itA10);
                if (entry.getValue() != null) {
                    Object value = entry.getValue();
                    C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.String");
                    list2.add(AbstractC47461MiV.A00((String) value));
                }
            }
        }
        list2.isEmpty();
    }
}
