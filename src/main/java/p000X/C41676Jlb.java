package p000X;

import android.util.SparseArray;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Jlb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41676Jlb {
    public final Map A02 = new C06A(0);
    public final SparseArray A01 = AbstractC36435HSq.A0f();
    public boolean A00 = false;

    public static void A00(C41676Jlb c41676Jlb, C118825ig c118825ig) {
        C42033JuD.A08(C18O.A1W(AbstractC42032JuC.A03(c118825ig).A01, c41676Jlb));
        Iterator it = C40992JaM.A00(c118825ig).iterator();
        while (it.hasNext()) {
            AbstractC41936Js2.A03(new C42608KEc(c41676Jlb), AbstractC36435HSq.A14(it));
        }
    }

    public void A01(L02 l02) {
        String strA03 = L02.A03(l02);
        if (strA03 != null) {
            this.A02.put(strA03, l02);
        }
        int iAeo = l02.Aeo();
        if (iAeo != 0) {
            this.A01.put(iAeo, l02);
        }
    }
}
