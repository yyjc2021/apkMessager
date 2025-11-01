package p000X;

import android.util.SparseArray;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KK2 implements InterfaceC44486KxS {
    public int A00;
    public C36598Ha9 A01;
    public InterfaceC44310KuV A02;
    public C40992JaM A03;
    public JWX A04;
    public L00 A05;
    public String A06;
    public AtomicInteger A07;
    public boolean A08;

    public static L02 A00(C41676Jlb c41676Jlb, JWX jwx, L02 l02) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String id = l02.getId();
        Map map = jwx.A02;
        Collection collection = (Collection) map.get(id);
        if (collection != null) {
            arrayListA0t.addAll(collection);
            map.remove(id);
        }
        int iAeo = l02.Aeo();
        SparseArray sparseArray = jwx.A00;
        Collection collection2 = (Collection) sparseArray.get(iAeo);
        if (collection2 != null) {
            arrayListA0t.addAll(collection2);
            sparseArray.remove(iAeo);
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        List<InterfaceC44589Kz9> list = jwx.A01;
        for (InterfaceC44589Kz9 interfaceC44589Kz9 : list) {
            C42033JuD.A08(C18O.A1W(interfaceC44589Kz9.BI0(), C0RG.A0C));
            int iBGX = l02.BGX();
            String strBHv = interfaceC44589Kz9.BHv();
            KJZ kjz = new KJZ();
            kjz.A00 = iBGX;
            kjz.A02 = strBHv;
            kjz.A01 = interfaceC44589Kz9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (l02.DFs(kjz)) {
                arrayListA0t.add(interfaceC44589Kz9);
                arrayListA0t2.add(interfaceC44589Kz9);
            }
        }
        Iterator it = arrayListA0t2.iterator();
        while (it.hasNext()) {
            list.remove(it.next());
        }
        Iterator it2 = arrayListA0t.iterator();
        L02 l02A8p = l02;
        while (it2.hasNext()) {
            l02A8p = ((InterfaceC44589Kz9) it2.next()).A8p(l02A8p);
        }
        if (!map.isEmpty() || sparseArray.size() != 0 || !list.isEmpty()) {
            SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
            int iBGX2 = l02A8p.BGX();
            KJa kJa = new KJa();
            kJa.A00 = iBGX2;
            kJa.A01 = sparseArrayA0f;
            kJa.A03 = jwx;
            kJa.A02 = c41676Jlb;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            l02A8p.DFs(kJa);
            if (sparseArrayA0f.size() > 0) {
                InterfaceC44369KvX interfaceC44369KvXACq = l02A8p.ACq();
                for (int i = 0; i < sparseArrayA0f.size(); i++) {
                    Object objValueAt = sparseArrayA0f.valueAt(i);
                    C0CO.A02(objValueAt);
                    interfaceC44369KvXACq.put(sparseArrayA0f.keyAt(i), objValueAt);
                }
                l02A8p = (C42731KJe) interfaceC44369KvXACq;
            }
        }
        if (l02 != l02A8p) {
            C42033JuD.A08(((C42731KJe) l02).A02);
            String strA03 = L02.A03(l02);
            if (strA03 != null) {
                c41676Jlb.A02.remove(strA03);
            }
            int iAeo2 = l02.Aeo();
            if (iAeo2 > 0) {
                c41676Jlb.A01.remove(iAeo2);
            }
            C42033JuD.A08(((C42731KJe) l02A8p).A02);
            c41676Jlb.A01(l02A8p);
        }
        return l02A8p;
    }

    @Override // p000X.InterfaceC44486KxS
    public void ABS(String str) {
        if (this.A07.getAndIncrement() == 0) {
            L00 l00 = this.A05;
            int i = this.A00;
            l00.ASO(105, i);
            l00.ASI(105, i, Property.SYMBOL_Z_ORDER_SOURCE, str);
        }
    }

    @Override // p000X.InterfaceC44486KxS
    public void ARZ() throws JSONException {
        L00 l00;
        int i;
        if (this.A07.decrementAndGet() == 0) {
            C40992JaM c40992JaM = this.A03;
            L02 l02A01 = c40992JaM.A01();
            L02 l02A00 = l02A01;
            while (true) {
                try {
                    JWX jwx = this.A04;
                    if (jwx.A02.isEmpty() && jwx.A00.size() == 0 && jwx.A01.isEmpty()) {
                        break;
                    }
                    JWX jwx2 = this.A04;
                    this.A04 = new JWX();
                    l02A00 = A00(c40992JaM.A01, jwx2, l02A00);
                } catch (Exception e) {
                    this.A01.A02.A02().BQM(e, this.A06);
                    L00 l002 = this.A05;
                    int i2 = this.A00;
                    l002.ASI(105, i2, "reason", e.getMessage());
                    l002.ASL(105, i2);
                    return;
                }
            }
            if (l02A01 != l02A00) {
                this.A08 = true;
            }
            if (this.A08) {
                this.A08 = false;
                c40992JaM.A06(l02A00);
                InterfaceC44310KuV interfaceC44310KuV = this.A02;
                if (interfaceC44310KuV != null) {
                    interfaceC44310KuV.BkP(c40992JaM.A04());
                    this.A05.ASM(105, this.A00);
                    return;
                } else {
                    l00 = this.A05;
                    i = this.A00;
                    l00.ASI(105, i, "reason", "listener_null");
                }
            } else {
                l00 = this.A05;
                i = this.A00;
                l00.ASI(105, i, "reason", "no_changes_to_mutate");
            }
            l00.ASL(105, i);
        }
    }
}
