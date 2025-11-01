package p000X;

import android.util.SparseArray;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class JWX {
    public final Map A02 = AnonymousClass001.A0w();
    public final SparseArray A00 = AbstractC36435HSq.A0f();
    public final List A01 = AnonymousClass001.A0t();

    public void A00(InterfaceC44589Kz9 interfaceC44589Kz9) {
        int iIntValue = interfaceC44589Kz9.BI0().intValue();
        if (iIntValue == 0) {
            String strBHv = interfaceC44589Kz9.BHv();
            Map map = this.A02;
            List listA0t = (List) map.get(strBHv);
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
            }
            listA0t.add(interfaceC44589Kz9);
            map.put(strBHv, listA0t);
            return;
        }
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                throw AnonymousClass001.A0q("Unsupported target type.");
            }
            this.A01.add(interfaceC44589Kz9);
            return;
        }
        int iBHt = interfaceC44589Kz9.BHt();
        SparseArray sparseArray = this.A00;
        List listA0t2 = (List) sparseArray.get(iBHt);
        if (listA0t2 == null) {
            listA0t2 = AnonymousClass001.A0t();
        }
        listA0t2.add(interfaceC44589Kz9);
        sparseArray.put(iBHt, listA0t2);
    }
}
