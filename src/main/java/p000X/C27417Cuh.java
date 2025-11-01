package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cuh */
/* loaded from: classes6.dex */
public final class C27417Cuh {
    public List A00(InterfaceC30124E9k interfaceC30124E9k, MigColorScheme migColorScheme, List list) {
        C24750yX.A0J(list, interfaceC30124E9k);
        if (list.isEmpty()) {
            return C17700kr.A00;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C23948BRz c23948BRz = (C23948BRz) it.next();
            C27010CnM c27010CnM = new C27010CnM(interfaceC30124E9k);
            C24750yX.A0G(c23948BRz, 1);
            C109075Ac c109075Ac = new C109075Ac();
            c109075Ac.A00 = c23948BRz;
            c109075Ac.A02 = migColorScheme;
            c109075Ac.A01 = c27010CnM;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(c109075Ac);
        }
        return arrayListA1R;
    }
}
