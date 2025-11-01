package p000X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.HaR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36616HaR {
    public final Object A03 = AnonymousClass001.A0S();
    public HashMap A01 = AnonymousClass001.A0w();
    public HashMap A00 = AnonymousClass001.A0w();
    public final Object A02 = AnonymousClass001.A0S();
    public final List A04 = AnonymousClass001.A0t();

    public static final JSI A00(HYP hyp, C36616HaR c36616HaR) {
        synchronized (c36616HaR.A02) {
            List<JSI> list = c36616HaR.A04;
            for (JSI jsi : list) {
                if (C24750yX.areEqual((HYP) jsi.A00.get(), hyp)) {
                    return jsi;
                }
            }
            JSI jsi2 = new JSI(hyp, new C36872Heh(c36616HaR, 29));
            list.add(jsi2);
            return jsi2;
        }
    }

    public final List A01(String str) {
        C24750yX.A0G(str, 0);
        List list = (List) this.A00.get(str);
        if (list == null) {
            return null;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            Object obj = this.A01.get(strA0h);
            if (obj == null) {
                throw C18O.A0S("Template ", strA0h, " missing, failed to resolve stream.");
            }
            arrayListA1R.add(obj);
        }
        return arrayListA1R;
    }
}
