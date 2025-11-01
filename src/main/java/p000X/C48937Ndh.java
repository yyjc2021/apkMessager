package p000X;

import com.android.billingclient.api.Purchase;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.Ndh */
/* loaded from: classes9.dex */
public final class C48937Ndh implements InterfaceC50436OSp {
    public C104744vR A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC50436OSp
    public void CNS(NEj nEj, List list) {
        ?? A1R;
        BRR brrA04;
        C24750yX.A0G(nEj, 0);
        if (list != null) {
            A1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                A1R.add(new LxU((Purchase) it.next()));
            }
        } else {
            A1R = C17700kr.A00;
        }
        Nv2 nv2 = new Nv2(nEj);
        C104734vQ c104734vQ = this.A00.A00;
        C104524v2 c104524v2 = c104734vQ.A00;
        BRR brrA042 = c104734vQ.A04();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        for (C7TU c7tu : A1R) {
            String strA08 = c7tu.A08();
            LinkedHashMap linkedHashMapA04 = C05A.A04(C104524v2.A03(c104524v2, nv2, c7tu, false));
            if (brrA042 != null) {
                linkedHashMapA04.put(MJX.A0T.value, null);
            }
            linkedHashMapA10.put(strA08, linkedHashMapA04);
        }
        MGn mGn = nv2.A01;
        if (mGn == MGn.A0E) {
            Integer num = C0RG.A00;
            BRR brrA043 = c104734vQ.A04();
            if (brrA043 != null) {
                C24750yX.A0C(Collections.singletonList(brrA043.A07));
            }
            if (A1R.isEmpty()) {
                LinkedHashMap linkedHashMapA00 = C104734vQ.A00(c104734vQ, c104734vQ.A04(), null);
                linkedHashMapA00.put(MJX.A07.value, AbstractC157537aC.A01(num));
                ECG.A1T(MJX.A06.value, linkedHashMapA00, AbstractC157537aC.A00(num));
                AbstractC157517aA.A01(c104524v2, linkedHashMapA00);
            } else {
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    LinkedHashMap linkedHashMapA042 = C05A.A04((Map) C18P.A0g(itA10));
                    linkedHashMapA042.put(MJX.A07.value, AbstractC157537aC.A01(num));
                    ECG.A1T(MJX.A06.value, linkedHashMapA042, AbstractC157537aC.A00(num));
                    AbstractC157517aA.A01(c104524v2, linkedHashMapA042);
                }
            }
            c104734vQ.A03.A06(MI9.A0T, null);
            return;
        }
        if (mGn != MGn.A0A) {
            BRR brrA044 = c104734vQ.A04();
            MI9 mi9A00 = N6C.A00(mGn, MI9.A0V);
            if (brrA044 != null) {
                C24750yX.A0C(Collections.singletonList(brrA044.A07));
            }
            if (linkedHashMapA10.isEmpty()) {
                LinkedHashMap linkedHashMapA002 = C104734vQ.A00(c104734vQ, brrA044, null);
                AbstractC48715NMr.A01(nv2, linkedHashMapA002);
                c104524v2.A0O(nv2, linkedHashMapA002);
            } else {
                Iterator itA102 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA102.hasNext()) {
                    c104524v2.A0O(nv2, (Map) C18P.A0g(itA102));
                }
            }
            c104734vQ.A03.A06(mi9A00, null);
            return;
        }
        if (A1R.isEmpty()) {
            LinkedHashMap linkedHashMapA003 = C104734vQ.A00(c104734vQ, c104734vQ.A04(), "Received empty list of purchases from Google with OK response");
            AbstractC48715NMr.A01(nv2, linkedHashMapA003);
            AbstractC26547CfV.A00(c104524v2, C0RG.A04, linkedHashMapA003);
            if (!C18N.A1X(C104494uz.A00(), 36314262023708888L) || (brrA04 = c104734vQ.A04()) == null) {
                return;
            }
            c104734vQ.A01.A03(c104734vQ.A03(), brrA04.A0A, new C22667ApT(43, linkedHashMapA10, c104734vQ, brrA04), false);
            return;
        }
        if (C18N.A1X(C104494uz.A00(), 2342157271237533914L) && !C18N.A1X(C104494uz.A00(), 36314262024364255L)) {
            if ((A1R instanceof Collection) && A1R.isEmpty()) {
                return;
            }
            Iterator it2 = A1R.iterator();
            while (it2.hasNext()) {
                String strA0A = ((C7TU) it2.next()).A0A();
                BRR brrA045 = c104734vQ.A04();
                if (C24750yX.areEqual(strA0A, brrA045 != null ? brrA045.A07 : null)) {
                }
            }
            return;
        }
        C104734vQ.A01(c104734vQ, A1R, linkedHashMapA10);
    }
}
