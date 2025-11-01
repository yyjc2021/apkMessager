package p000X;

import android.util.Pair;
import android.util.SparseArray;
import com.facebook.litho.ComponentsSystrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1yd */
/* loaded from: classes2.dex */
public abstract class AbstractC45171yd {
    public static final List A00 = new ArrayList();

    public static C45181ye A00(C44531xW c44531xW, AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2, C44101wk c44101wk, String str, String str2, String str3, String str4, List list) {
        int iIntValue;
        int i;
        List list2;
        boolean z = abstractC874845h == null;
        boolean z2 = abstractC874845h2 == null;
        if (z) {
            if (z2) {
                throw AnonymousClass001.A0P("Both currentRoot and newRoot are null.");
            }
        } else if (z2) {
            int i2 = abstractC874845h.A00;
            list.add(abstractC874845h);
            int i3 = abstractC874845h.A00;
            C45181ye c45181ye = new C45181ye();
            c45181ye.A00 = i3;
            c45181ye.A02 = abstractC874845h2;
            c45181ye.A01 = null;
            for (int i4 = 0; i4 < i2; i4++) {
                c45181ye.A01(C2Q9.A00(C2Q6.A02.A00(), null, null, 3, 0));
            }
            return c45181ye;
        }
        String simpleName = abstractC874845h != null ? abstractC874845h.A04 == null ? abstractC874845h.getClass().getSimpleName() : AbstractC10760Rg.A0k(str2, "->", abstractC874845h.getClass().getSimpleName()) : "";
        String simpleName2 = abstractC874845h2 != null ? abstractC874845h2.A04 == null ? abstractC874845h2.getClass().getSimpleName() : AbstractC10760Rg.A0k(str3, "->", abstractC874845h2.getClass().getSimpleName()) : "";
        if (!z && abstractC874845h.A00 == abstractC874845h2.A00 && !abstractC874845h2.A0A && !abstractC874845h2.A0h(abstractC874845h, abstractC874845h2)) {
            int i5 = abstractC874845h.A00;
            C45181ye c45181ye2 = new C45181ye();
            c45181ye2.A00 = i5;
            c45181ye2.A02 = abstractC874845h2;
            c45181ye2.A01 = null;
            abstractC874845h2.A00 = i5;
            c44531xW.A00(false, abstractC874845h, abstractC874845h2, str, simpleName, simpleName2, str4);
            return c45181ye2;
        }
        c44531xW.A00(true, abstractC874845h, abstractC874845h2, str, simpleName, simpleName2, str4);
        if (abstractC874845h2.A0g()) {
            boolean zBc3 = ComponentsSystrace.A00.Bc3();
            if (zBc3) {
                C4Lt c4LtABL = ComponentsSystrace.A00.ABL("generateChangeSet");
                c4LtABL.A9T(z ? "<null>" : abstractC874845h.A07, "current_root");
                c4LtABL.A9T(simpleName, "update_prefix");
                c4LtABL.flush();
            }
            i = z ? 0 : abstractC874845h.A00;
            C45181ye c45181ye3 = new C45181ye();
            c45181ye3.A00 = i;
            c45181ye3.A02 = abstractC874845h2;
            c45181ye3.A01 = null;
            abstractC874845h2.A0W(c45181ye3, abstractC874845h, abstractC874845h2, abstractC874845h2.A05);
            abstractC874845h2.A00 = c45181ye3.A00;
            if (!zBc3) {
                return c45181ye3;
            }
            ComponentsSystrace.A00();
            return c45181ye3;
        }
        C45181ye c45181ye4 = new C45181ye();
        c45181ye4.A00 = 0;
        c45181ye4.A02 = abstractC874845h2;
        c45181ye4.A01 = null;
        HashMap mapA03 = AbstractC874845h.A03(abstractC874845h);
        HashMap mapA032 = AbstractC874845h.A03(abstractC874845h2);
        List<AbstractC874845h> arrayList = (abstractC874845h == null || (list2 = abstractC874845h.A08) == null) ? A00 : new ArrayList(list2);
        List list3 = abstractC874845h2.A08;
        if (list3 == null) {
            list3 = A00;
        }
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < list3.size(); i8++) {
            String str5 = ((AbstractC874845h) list3.get(i8)).A06;
            if (mapA03.containsKey(str5)) {
                Pair pair = (Pair) mapA03.get(str5);
                AbstractC874845h abstractC874845h3 = (AbstractC874845h) pair.first;
                int iIntValue2 = ((Number) pair.second).intValue();
                if (i6 > iIntValue2) {
                    for (int i9 = 0; i9 < abstractC874845h3.A00; i9++) {
                        for (AbstractC874845h abstractC874845h4 : arrayList) {
                            i = abstractC874845h4.A06.equals(str5) ? 0 : i + abstractC874845h4.A00;
                        }
                        c45181ye4.A01(new C2Q9(null, null, null, null, 0, i, i7, 1));
                    }
                    arrayList.remove(iIntValue2);
                    arrayList.add(i6, abstractC874845h3);
                    int size = arrayList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        AbstractC874845h abstractC874845h5 = (AbstractC874845h) arrayList.get(i10);
                        Pair pair2 = (Pair) mapA03.get(abstractC874845h5.A06);
                        if (AnonymousClass001.A01(pair2.second) != i10) {
                            mapA03.put(abstractC874845h5.A06, C18O.A09(pair2.first, i10));
                        }
                    }
                } else if (iIntValue2 > i6) {
                    int i11 = 0;
                    for (AbstractC874845h abstractC874845h6 : arrayList) {
                        if (abstractC874845h6.A06.equals(str5)) {
                            break;
                        }
                        i11 += abstractC874845h6.A00;
                    }
                    i7 = (i11 + ((AbstractC874845h) arrayList.get(iIntValue2)).A00) - 1;
                    i6 = iIntValue2;
                }
            }
        }
        SparseArray sparseArray = new SparseArray();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            String str6 = ((AbstractC874845h) arrayList.get(i12)).A06;
            AbstractC874845h abstractC874845h7 = (AbstractC874845h) arrayList.get(i12);
            if (mapA032.get(str6) == null) {
                sparseArray.put(i12, A00(c44531xW, abstractC874845h7, null, c44101wk, str, simpleName, simpleName2, str4, list));
            }
        }
        for (int i13 = 0; i13 < list3.size(); i13++) {
            AbstractC874845h abstractC874845h8 = (AbstractC874845h) list3.get(i13);
            Pair pair3 = (Pair) mapA03.get(abstractC874845h8.A06);
            if (pair3 == null || (iIntValue = ((Number) pair3.second).intValue()) < 0) {
                sparseArray.put(i, C45181ye.A00((C45181ye) sparseArray.get(i), A00(c44531xW, null, abstractC874845h8, c44101wk, str, simpleName, simpleName2, str4, list)));
            } else {
                sparseArray.put(iIntValue, C45181ye.A00((C45181ye) sparseArray.get(iIntValue), A00(c44531xW, (AbstractC874845h) arrayList.get(iIntValue), abstractC874845h8, c44101wk, str, simpleName, simpleName2, str4, list)));
                i = iIntValue;
            }
        }
        int size2 = sparseArray.size();
        for (int i14 = 0; i14 < size2; i14++) {
            c45181ye4 = C45181ye.A00(c45181ye4, (C45181ye) sparseArray.valueAt(i14));
        }
        abstractC874845h2.A00 = c45181ye4.A00;
        return c45181ye4;
    }
}
