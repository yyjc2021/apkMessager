package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class DUC implements InterfaceC36354HPf {
    public final /* synthetic */ C104494uz A00;
    public final /* synthetic */ C27255CrT A01;
    public final /* synthetic */ C104724vP A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ Map A05;
    public final /* synthetic */ boolean A06;

    public DUC(C104494uz c104494uz, C27255CrT c27255CrT, C104724vP c104724vP, Integer num, List list, Map map, boolean z) {
        this.A02 = c104724vP;
        this.A04 = list;
        this.A00 = c104494uz;
        this.A01 = c27255CrT;
        this.A03 = num;
        this.A05 = map;
        this.A06 = z;
    }

    @Override // p000X.InterfaceC36354HPf
    public void C4j(Throwable th) {
        C104724vP c104724vP = this.A02;
        C104524v2 c104524v2 = c104724vP.A00;
        List list = this.A04;
        c104524v2.A0T(this.A03, th, list, null);
        if (!this.A06) {
            C104494uz c104494uz = this.A00;
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36314262023381203L)) {
                c104724vP.A06(c104494uz, this.A01, list, true);
                return;
            }
        }
        C157947at c157947at = ((AbstractC22714AqG) c104724vP).A00.A01;
        if (c157947at != null) {
            c157947at.A00(list);
        }
        C27255CrT c27255CrT = this.A01;
        c27255CrT.A00.A06(MI9.A0J, th);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0108  */
    @Override // p000X.InterfaceC36354HPf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CYJ(List list, List list2) {
        Boolean bool;
        InterfaceC30130E9q interfaceC30130E9q;
        Object next;
        C104724vP c104724vP = this.A02;
        C157947at c157947at = ((AbstractC22714AqG) c104724vP).A00.A01;
        if (c157947at != null) {
            c157947at.A00(this.A04);
        }
        if (list == null || list.isEmpty()) {
            if (list2 != null) {
            }
            C104524v2 c104524v2 = c104724vP.A00;
            List list3 = this.A04;
            c104524v2.A0T(this.A03, null, list3, list2);
            String strA0k = AbstractC10760Rg.A0k(AbstractC10760Rg.A0V("purchases size=", list3.size()), AbstractC10760Rg.A0V(", internalPurchases size=", AbstractC22359AkK.A05(list)), AbstractC10760Rg.A0R(", purchaseErrors size=", ' ', list2 != null ? list2.size() : 0));
            C27255CrT c27255CrT = this.A01;
            MI9 mi9 = MI9.A0N;
            c27255CrT.A00.A06(mi9, new C28970Djo(mi9, strA0k));
        }
        if (list2 == null || list2.isEmpty()) {
            C104524v2 c104524v22 = c104724vP.A00;
            List list4 = this.A04;
            Map map = this.A05;
            Integer num = this.A03;
            C24750yX.A0J(map, num);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BTM btm = (BTM) it.next();
                Iterator it2 = list4.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        if (C24750yX.areEqual(((C7TU) next).A06(), btm.A03)) {
                            break;
                        }
                    }
                }
                C7TU c7tu = (C7TU) next;
                Map mapA0E = (Map) map.get(c7tu != null ? c7tu.A08() : null);
                if (mapA0E == null) {
                    mapA0E = C05A.A0E();
                }
                LinkedHashMap linkedHashMapA04 = C05A.A04(mapA0E);
                linkedHashMapA04.put("dcp_order_id", btm.A01);
                AbstractC157527aB.A01(c104524v22, num, linkedHashMapA04);
            }
            C27255CrT c27255CrT2 = this.A01;
            boolean z = c27255CrT2.A02;
            C104704vN c104704vN = c27255CrT2.A00;
            if (!z) {
                c104704vN.A04.A06(new C27469Cvd(c104704vN), c27255CrT2.A01, list, map);
                return;
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                BTM btm2 = (BTM) it3.next();
                C7RR c7rr = ((AbstractC22714AqG) c104704vN).A00.A04;
                if (c7rr != null && (interfaceC30130E9q = c7rr.A01) != null) {
                    interfaceC30130E9q.CNR(btm2);
                }
            }
            c104704vN.A01.ARL();
            return;
        }
        C31735Era c31735Era = (C31735Era) AbstractC12100Xa.A0V(list2);
        if (c31735Era != null && (bool = c31735Era.A02) != null && bool.booleanValue()) {
            C104494uz c104494uz = this.A00;
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36314262023381203L)) {
                c104724vP.A06(c104494uz, this.A01, this.A04, true);
                return;
            }
        }
        C104524v2 c104524v23 = c104724vP.A00;
        List list32 = this.A04;
        c104524v23.A0T(this.A03, null, list32, list2);
        String strA0k2 = AbstractC10760Rg.A0k(AbstractC10760Rg.A0V("purchases size=", list32.size()), AbstractC10760Rg.A0V(", internalPurchases size=", AbstractC22359AkK.A05(list)), AbstractC10760Rg.A0R(", purchaseErrors size=", ' ', list2 != null ? list2.size() : 0));
        C27255CrT c27255CrT3 = this.A01;
        MI9 mi92 = MI9.A0N;
        c27255CrT3.A00.A06(mi92, new C28970Djo(mi92, strA0k2));
    }
}
