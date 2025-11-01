package p000X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class GIH {
    public final Function A01 = ECW.A00(this, 60);
    public final Function A00 = ECW.A00(this, 61);

    public static ImmutableList A00(List list) {
        String strA0m;
        C0SN c0snA0A = AbstractC93744aC.A0A();
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C58462jc c58462jcA0K = C18N.A0K(AbstractC93734aB.A0V(it), -1224321666, -418734808);
            if (c58462jcA0K != null) {
                C4GG it2 = c58462jcA0K.A1J(313241816).iterator();
                while (it2.hasNext()) {
                    EL3 el3A19 = ECF.A0S(it2).A19();
                    if (el3A19 != null && (strA0m = el3A19.A0m()) != null && !c0snA0A.contains(strA0m)) {
                        c0snA0A.add(strA0m);
                        builderA0x.add((Object) el3A19);
                    }
                }
            }
        }
        return builderA0x.build();
    }
}
