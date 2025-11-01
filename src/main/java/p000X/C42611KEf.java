package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* renamed from: X.KEf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42611KEf implements InterfaceC44589Kz9 {
    public int A00;
    public C0L8 A01;
    public String A02;
    public List A03;

    @Override // p000X.InterfaceC44589Kz9
    public L02 A8p(L02 l02) {
        List list = this.A03;
        int i = this.A00;
        C0L8 c0l8 = this.A01;
        List listAeZ = l02.AeZ(i);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        boolean zA1U = AbstractC93754aD.A1U(listAeZ.size(), list.size());
        for (int i2 = 0; i2 < listAeZ.size(); i2++) {
            L02 l02A15 = AbstractC36435HSq.A15(listAeZ, i2);
            String string = l02A15.getString(131);
            if (!zA1U && string != null && !string.equals(list.get(i2))) {
                zA1U = true;
            }
            linkedHashMapA10.put(string, l02A15);
        }
        if (zA1U) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                Object obj2 = linkedHashMapA10.get(obj);
                if (obj2 == null) {
                    try {
                        obj2 = (L02) c0l8.apply(obj);
                    } catch (Exception e) {
                        throw C18N.A0r("Failed to reconcile keyed children.", e);
                    }
                }
                arrayListA0t.add(obj2);
            }
            Set setKeySet = linkedHashMapA10.keySet();
            setKeySet.removeAll(list);
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                L02 l022 = (L02) linkedHashMapA10.get(it.next());
                if (l022 != null) {
                    C118825ig c118825ig = (C118825ig) l022.BLy(51);
                    C0CO.A02(c118825ig);
                    AbstractC41936Js2.A02(l022, c118825ig);
                }
            }
            C42731KJe c42731KJeA00 = AbstractC41105JcE.A00(l02, arrayListA0t, i);
            if (c42731KJeA00 != null) {
                return c42731KJeA00;
            }
        }
        return l02;
    }

    @Override // p000X.InterfaceC44589Kz9
    public int BHt() {
        return 0;
    }

    @Override // p000X.InterfaceC44589Kz9
    public String BHv() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44589Kz9
    public Integer BI0() {
        return C0RG.A0C;
    }

    @Override // p000X.InterfaceC44589Kz9
    public void CxI(L02 l02) {
    }

    @Override // p000X.InterfaceC44589Kz9
    public void D2X(int i) {
    }
}
