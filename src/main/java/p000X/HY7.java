package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class HY7 {
    public static final InterfaceC44543KyP A00(L02 l02, Object obj, List list, int i) {
        HXn hXn;
        C24750yX.A0G(list, 1);
        C24750yX.A0G(obj, 3);
        if (obj instanceof InterfaceC44543KyP) {
            return (InterfaceC44543KyP) obj;
        }
        if (obj instanceof HY9) {
            HY9 hy9 = (HY9) obj;
            return hy9.A00(hy9.BEt(), l02.Av5());
        }
        if (obj instanceof LDQ) {
            return ((LDQ) obj).A00;
        }
        if (!(obj instanceof String)) {
            AbstractC36971HgL.A02("BloksExpressionParser", AbstractC10760Rg.A0H(i, "Unsupported value type: ", AnonymousClass001.A0Y(obj), " for key: "));
            return null;
        }
        String str = (String) obj;
        InterfaceC44570Kyq interfaceC44570KyqBEt = l02.BEt();
        if (interfaceC44570KyqBEt != null) {
            C36534HXm c36534HXm = new C36534HXm(interfaceC44570KyqBEt);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c36534HXm.A00(((Number) it.next()).intValue());
            }
            hXn = new HXn(c36534HXm.A01, c36534HXm.A00);
        } else {
            hXn = null;
        }
        return new HY9(hXn, str, l02.Av5(), l02.Aeo());
    }
}
