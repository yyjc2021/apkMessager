package p000X;

import android.content.Context;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Set;

/* renamed from: X.6iN */
/* loaded from: classes4.dex */
public final class C140846iN {
    public final C273418w A00;
    public final ImmutableMap A01;

    public C140846iN(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = C273318u.A01(context, 66789);
        Set<C94D> setA08 = C273318u.A08(context, 232);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        for (C94D c94d : setA08) {
            if (!c94d.A03) {
                builder.put(c94d.A00, c94d.A02);
            }
        }
        this.A01 = builder.build();
    }

    public final InterfaceC163777l0 A00(InterfaceC22305AjS interfaceC22305AjS) {
        ImmutableList immutableListBGY;
        if (interfaceC22305AjS != null && (immutableListBGY = interfaceC22305AjS.BGY()) != null) {
            C4GG it = immutableListBGY.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                Object next = it.next();
                ImmutableMap immutableMap = this.A01;
                if (immutableMap.containsKey(next)) {
                    C0M4 c0m4 = (C0M4) immutableMap.get(next);
                    InterfaceC163777l0 interfaceC163777l0 = c0m4 != null ? (InterfaceC163777l0) c0m4.get() : null;
                    if (interfaceC163777l0 instanceof C140856iO) {
                        C140856iO c140856iO = (C140856iO) interfaceC163777l0;
                        if (interfaceC22305AjS instanceof C118265hN) {
                            C4GG c4ggA0e = C18N.A0e(((C118265hN) interfaceC22305AjS).A0z());
                            while (c4ggA0e.hasNext()) {
                                if (!(c140856iO.A02.A00((InterfaceC22305AjS) c4ggA0e.next()) instanceof InterfaceC163787l1)) {
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                    if (interfaceC163777l0 != null) {
                        return interfaceC163777l0;
                    }
                }
            }
        }
        return (InterfaceC163777l0) C273418w.A0D(this.A00);
    }
}
