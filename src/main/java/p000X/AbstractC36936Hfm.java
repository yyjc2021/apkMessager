package p000X;

import java.util.ArrayList;

/* renamed from: X.Hfm */
/* loaded from: classes8.dex */
public abstract class AbstractC36936Hfm {
    public static C36935Hfl A00(InterfaceC44583Kz3 interfaceC44583Kz3) {
        C36935Hfl c36935Hfl = new C36935Hfl();
        if (interfaceC44583Kz3.Cgt() != C0RG.A0C) {
            interfaceC44583Kz3.DB9();
            return null;
        }
        while (interfaceC44583Kz3.BlV() != C0RG.A0N) {
            String strCgs = interfaceC44583Kz3.Cgs();
            boolean z = AbstractC36527HXe.A00(strCgs) >= 32;
            interfaceC44583Kz3.BlV();
            if (!z && "components".equals(strCgs)) {
                ArrayList arrayList = null;
                if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                    arrayList = new ArrayList();
                    while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                        C40748JQs c40748JQsA00 = AbstractC36700Hbn.A00(null, interfaceC44583Kz3, null);
                        if (c40748JQsA00 != null) {
                            arrayList.add(c40748JQsA00);
                        }
                    }
                }
                c36935Hfl.A00 = arrayList;
            }
            interfaceC44583Kz3.DB9();
        }
        return c36935Hfl;
    }
}
