package p000X;

import com.facebook.common.callercontext.CallerContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.43M */
/* loaded from: classes3.dex */
public final class C43M {
    public final C43N A00 = (C43N) C272118f.A01(65732);

    @NeverInline
    public C43M() {
    }

    public void A00(CallerContext callerContext, C863740i c863740i, Iterable iterable, String str) {
        C43O c43o = new C43O(this.A00);
        HashMap map = new HashMap();
        Iterator it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            C4ZB c4zb = (C4ZB) it.next();
            Iterable iterableB3O = c4zb.B3O();
            map.put(c4zb, iterableB3O);
            Iterator it2 = iterableB3O.iterator();
            while (it2.hasNext()) {
                c43o.A02((C43S) it2.next());
                i++;
            }
        }
        if (i > 0) {
            c43o.A00(callerContext, c863740i, str);
        }
        for (Map.Entry entry : map.entrySet()) {
            C4ZB c4zb2 = (C4ZB) entry.getKey();
            HashMap map2 = new HashMap();
            Iterator it3 = ((Iterable) entry.getValue()).iterator();
            while (it3.hasNext()) {
                String str2 = ((C43S) it3.next()).A04;
                map2.put(str2, c43o.A06.get(str2));
            }
            c4zb2.CIa(map2);
        }
    }
}
