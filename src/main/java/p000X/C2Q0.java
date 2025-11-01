package p000X;

import com.facebook.litho.ComponentsSystrace;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2Q0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Q0 extends AbstractC874845h {
    public C89744Gn A00;
    public C89744Gn A01;
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A05;

    public C2Q0() {
        super("DataDiffSection");
    }

    public static C2Q1 A00(C44101wk c44101wk) {
        return new C2Q1(c44101wk, new C2Q0());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static String A01(C2QC c2qc, String str, List list) {
        String str2;
        ListIterator listIterator = list.listIterator();
        int i = 0;
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex() + 1;
            Object next = listIterator.next();
            ListIterator listIterator2 = list.listIterator(iNextIndex);
            while (listIterator2.hasNext()) {
                Object next2 = listIterator2.next();
                if (C2QC.A00(c2qc, next, next2)) {
                    String strA0Y = StrictModeDI.empty;
                    String string = next != null ? next.toString() : StrictModeDI.empty;
                    String string2 = next2 != null ? next2.toString() : StrictModeDI.empty;
                    String strA0k = AbstractC10760Rg.A0k("<cls>", next != null ? AnonymousClass001.A0Y(next) : StrictModeDI.empty, "</cls>");
                    if (next2 != null) {
                        strA0Y = AnonymousClass001.A0Y(next2);
                    }
                    String strA0k2 = AbstractC10760Rg.A0k("<cls>", strA0Y, "</cls>");
                    Function0 function0 = AbstractC82123rU.A00;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1HA c1ha = C1HA.A02;
                    if (c1ha.compareTo(C1H9.A00()) >= 0) {
                        Set set = C1H9.A00;
                        if (!set.isEmpty()) {
                            Iterator it = set.iterator();
                            ?? A0q = 0;
                            while (true) {
                                str2 = "Litho.DebugInfo";
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next3 = it.next();
                                String[] strArr = ((AnonymousClass493) next3).A00;
                                if (AbstractC061004r.A0I("Litho.DebugInfo", strArr) || AbstractC061004r.A0I("*", strArr)) {
                                    A0q = C18O.A0q(A0q);
                                    A0q.add(next3);
                                }
                            }
                            if (A0q == 0) {
                                A0q = C17700kr.A00;
                            }
                            if (!A0q.isEmpty()) {
                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                linkedHashMapA10.put("section", str);
                                linkedHashMapA10.put("size", Integer.valueOf(list.size()));
                                linkedHashMapA10.put("item", string);
                                linkedHashMapA10.put("item-type", strA0k);
                                linkedHashMapA10.put("other-item", string2);
                                linkedHashMapA10.put("other-item-type", strA0k2);
                                C18N.A1N("index", linkedHashMapA10, i);
                                C18N.A1N("next-index", linkedHashMapA10, iNextIndex);
                                linkedHashMapA10.put("name", "DuplicateItemsInSection");
                                C81993rC c81993rC = new C81993rC(c1ha, str2, (String) function0.invoke(), linkedHashMapA10, jCurrentTimeMillis);
                                Iterator it2 = A0q.iterator();
                                while (it2.hasNext()) {
                                    C18O.A1J(c81993rC, it2);
                                }
                            }
                        }
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Duplicates are [type:");
                    sbA0k.append(strA0k);
                    sbA0k.append(" hash:");
                    sbA0k.append(System.identityHashCode(next));
                    sbA0k.append(" position:");
                    sbA0k.append(i);
                    sbA0k.append("] and [type:");
                    sbA0k.append(strA0k2);
                    sbA0k.append(" hash:");
                    sbA0k.append(System.identityHashCode(next2));
                    sbA0k.append(" position:");
                    sbA0k.append(iNextIndex);
                    return AnonymousClass001.A0e("]", sbA0k);
                }
                iNextIndex++;
            }
            i++;
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public String A0T(C44101wk c44101wk) {
        List list = this.A05;
        if (list != null) {
            return A01(new C2QC(c44101wk, null, list), c44101wk.A0V() != null ? c44101wk.A0V().A0D : StrictModeDI.empty, list);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01dc  */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.2QA] */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0W(C45181ye c45181ye, AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2, final C44101wk c44101wk) {
        Boolean bool;
        boolean z;
        C45181ye c45181ye2;
        C2Q9 c2q9;
        C4Ln c4Ln;
        C4Ln c4Ln2;
        C2Q0 c2q0 = (C2Q0) abstractC874845h;
        C2Q0 c2q02 = (C2Q0) abstractC874845h2;
        Boolean bool2 = null;
        List list = c2q0 == null ? null : c2q0.A05;
        List list2 = c2q02 == null ? null : c2q02.A05;
        if (c2q02 == null) {
            bool = null;
        } else {
            bool = c2q02.A04;
            bool2 = c2q02.A03;
        }
        final C89744Gn c89744Gn = c44101wk.A0V() == null ? null : ((C2Q0) c44101wk.A0V()).A02;
        ?? r9 = new Object(c89744Gn, c44101wk) { // from class: X.2QA
            public final C89744Gn A00;
            public final C44101wk A01;

            {
                this.A00 = c89744Gn;
                this.A01 = c44101wk;
            }

            @NeverInline
            public C4Ln A00(Object obj, int i) {
                C89744Gn c89744Gn2 = this.A00;
                C2QO c2qo = new C2QO();
                c2qo.A00 = i;
                c2qo.A01 = obj;
                C4Ln c4Ln3 = (C4Ln) c89744Gn2.A00(c2qo);
                if (c4Ln3 != null) {
                    return c4Ln3;
                }
                C2Nt.A00(C0RG.A01, "DataDiffSection:RenderInfoNull", "RenderInfo has returned null. Returning ComponentRenderInfo.createEmpty() as default.");
                return C2Q6.A02.A00();
            }
        };
        C2QB c2qb = new C2QB(c45181ye);
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        C2QC c2qc = new C2QC(c44101wk, list, list2);
        if (list2 != null && bool2 != null && bool2.booleanValue()) {
            AbstractC874845h abstractC874845h3 = c45181ye.A02;
            A01(c2qc, abstractC874845h3 != null ? abstractC874845h3.A0D : StrictModeDI.empty, list2);
        }
        if (zBc3) {
            ComponentsSystrace.A01("DiffUtil.calculateDiff");
        }
        if (bool != null) {
            z = bool.booleanValue();
        }
        C2QH c2qhA00 = C2QF.A00(c2qc, z);
        if (zBc3) {
            ComponentsSystrace.A00();
        }
        C2QJ c2qj = new C2QJ(r9, c2qb, list, list2);
        c2qhA00.A01(c2qj);
        boolean zBc32 = ComponentsSystrace.A00.Bc3();
        List list3 = c2qj.A05;
        int i = 0;
        if (list3 != null) {
            int size = list3.size();
            List list4 = c2qj.A06;
            if (size != list4.size()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Inconsistent size between mPlaceholders(");
                sbA0k.append(list4.size());
                sbA0k.append(") and mNextData(");
                sbA0k.append(Integer.valueOf(list3.size()));
                sbA0k.append("); ");
                sbA0k.append("mOperations: [");
                List list5 = c2qj.A03;
                int size2 = list5.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    C2QN c2qn = (C2QN) list5.get(i2);
                    sbA0k.append("[type=");
                    sbA0k.append(c2qn.A02);
                    sbA0k.append(", index=");
                    sbA0k.append(c2qn.A00);
                    sbA0k.append(", toIndex=");
                    sbA0k.append(c2qn.A01);
                    if (c2qn.A03 != null) {
                        sbA0k.append(", count=");
                        sbA0k.append(c2qn.A03.size());
                    }
                    sbA0k.append("], ");
                }
                sbA0k.append("]; ");
                sbA0k.append("mNextData: [");
                int size3 = list3.size();
                while (i < size3) {
                    sbA0k.append("[");
                    sbA0k.append(list3.get(i));
                    sbA0k.append("], ");
                    i++;
                }
                sbA0k.append("]");
                C2Nt.A01(C0RG.A01, "RecyclerBinderUpdateCallback:InconsistentSize", C24750yX.A03(sbA0k));
                list5.clear();
                List list6 = c2qj.A04;
                list6.clear();
                list4.clear();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int i3 = c2qj.A00;
                for (int i4 = 0; i4 < i3; i4++) {
                    List list7 = c2qj.A07;
                    arrayListA0t.add(new C2QM(list7 != null ? list7.get(i4) : null, null));
                }
                list6.addAll(arrayListA0t);
                list5.add(new C2QN(null, arrayListA0t, 2, 0, i3));
                int size4 = list3.size();
                ArrayList arrayListA0u = AnonymousClass001.A0u(size4);
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(size4);
                for (int i5 = 0; i5 < size4; i5++) {
                    Object obj = list3.get(i5);
                    if (zBc32) {
                        ComponentsSystrace.A01(AbstractC10760Rg.A0Z("renderInfo:", obj == null ? "" : obj instanceof C181668gp ? ((C181668gp) obj).A03 : AbstractC10760Rg.A0k("<cls>", AnonymousClass001.A0Y(obj), "</cls>")));
                    }
                    C4Ln c4LnA00 = c2qj.A01.A00(obj, i5);
                    if (zBc32) {
                        ComponentsSystrace.A00();
                    }
                    C2QL c2ql = new C2QL();
                    c2ql.A00 = c4LnA00;
                    c2ql.A01 = false;
                    arrayListA0u.add(i5, c2ql);
                    arrayListA0u2.add(new C2QM(null, obj));
                }
                list4.addAll(arrayListA0u);
                list6.addAll(arrayListA0u2);
                list5.add(new C2QN(arrayListA0u, arrayListA0u2, 0, 0, -1));
            } else {
                List list8 = c2qj.A06;
                int size5 = list8.size();
                while (i < size5) {
                    if (((C2QL) list8.get(i)).A01) {
                        Object obj2 = list3 != null ? list3.get(i) : null;
                        if (zBc32) {
                            ComponentsSystrace.A01(AbstractC10760Rg.A0Z("renderInfo:", obj2 == null ? "" : obj2 instanceof C181668gp ? ((C181668gp) obj2).A03 : AbstractC10760Rg.A0k("<cls>", AnonymousClass001.A0Y(obj2), "</cls>")));
                        }
                        ((C2QL) list8.get(i)).A00 = obj2 != null ? c2qj.A01.A00(obj2, i) : null;
                        if (zBc32) {
                            ComponentsSystrace.A00();
                        }
                        ((C2QM) c2qj.A04.get(i)).A00 = obj2;
                    }
                    i++;
                }
            }
        }
        if (zBc32) {
            ComponentsSystrace.A01("executeOperations");
        }
        C2QB c2qb2 = c2qj.A02;
        List list9 = c2qj.A03;
        int size6 = list9.size();
        for (int i6 = 0; i6 < size6; i6++) {
            C2QN c2qn2 = (C2QN) list9.get(i6);
            List<C2QL> list10 = c2qn2.A03;
            List list11 = c2qn2.A04;
            int size7 = list10 == null ? 1 : list10.size();
            int i7 = c2qn2.A02;
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 != 2) {
                        c45181ye2 = c2qb2.A00;
                        int i8 = c2qn2.A00;
                        int i9 = c2qn2.A01;
                        Object obj3 = ((C2QM) list11.get(0)).A00;
                        List listSingletonList = obj3 != null ? Collections.singletonList(obj3) : null;
                        c2q9 = new C2Q9(null, null, listSingletonList, listSingletonList, 0, i8, i9, 1);
                    } else {
                        int i10 = c2qn2.A01;
                        c45181ye2 = c2qb2.A00;
                        if (i10 == 1) {
                            c2q9 = C2Q9.A00(C2Q6.A02.A00(), ((C2QM) list11.get(0)).A01, null, 3, c2qn2.A00);
                        } else {
                            int i11 = c2qn2.A00;
                            ArrayList arrayList = new ArrayList(list11.size());
                            Iterator it = list11.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((C2QM) it.next()).A01);
                            }
                            c2q9 = new C2Q9(null, C2Q9.A08, arrayList, null, -3, i11, -1, i10);
                        }
                    }
                } else if (size7 != 1) {
                    ArrayList arrayList2 = new ArrayList(size7);
                    int i12 = 0;
                    for (C2QL c2ql2 : list10) {
                        int i13 = i12 + 1;
                        if (i12 == size7) {
                            break;
                        }
                        arrayList2.add(c2ql2.A00);
                        i12 = i13;
                    }
                    c45181ye2 = c2qb2.A00;
                    int i14 = c2qn2.A00;
                    C45111yW c45111yW = c44101wk.A07;
                    C45111yW c45111yWA00 = c45111yW == null ? null : AbstractC45101yV.A00(c45111yW);
                    ArrayList arrayList3 = new ArrayList(list11.size());
                    Iterator it2 = list11.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((C2QM) it2.next()).A01);
                    }
                    ArrayList arrayList4 = new ArrayList(list11.size());
                    Iterator it3 = list11.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(((C2QM) it3.next()).A00);
                    }
                    if (c45111yWA00 != null) {
                        ArrayList arrayList5 = new ArrayList(arrayList2.size());
                        for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                            arrayList5.add(new C2Q8(c45111yWA00, (C4Ln) arrayList2.get(i15)));
                        }
                        arrayList2 = arrayList5;
                    }
                    c2q9 = new C2Q9(null, arrayList2, arrayList3, arrayList4, -2, i14, -1, size7);
                } else if (list10 != null && !list10.isEmpty() && (c4Ln2 = ((C2QL) list10.get(0)).A00) != null) {
                    c45181ye2 = c2qb2.A00;
                    int i16 = c2qn2.A00;
                    C45111yW c45111yW2 = c44101wk.A07;
                    c2q9 = C2Q9.A00(new C2Q8(c45111yW2 == null ? null : AbstractC45101yV.A00(c45111yW2), c4Ln2), ((C2QM) list11.get(0)).A01, ((C2QM) list11.get(0)).A00, 2, i16);
                }
                c45181ye2.A01(c2q9);
            } else {
                if (size7 != 1) {
                    ArrayList arrayList6 = new ArrayList(size7);
                    int i17 = 0;
                    for (C2QL c2ql3 : list10) {
                        int i18 = i17 + 1;
                        if (i17 == size7) {
                            break;
                        }
                        arrayList6.add(c2ql3.A00);
                        i17 = i18;
                    }
                    c45181ye2 = c2qb2.A00;
                    int i19 = c2qn2.A00;
                    C45111yW c45111yW3 = c44101wk.A07;
                    C45111yW c45111yWA002 = c45111yW3 == null ? null : AbstractC45101yV.A00(c45111yW3);
                    ArrayList arrayList7 = new ArrayList(list11.size());
                    Iterator it4 = list11.iterator();
                    while (it4.hasNext()) {
                        arrayList7.add(((C2QM) it4.next()).A00);
                    }
                    if (c45111yWA002 != null) {
                        ArrayList arrayList8 = new ArrayList(arrayList6.size());
                        for (int i20 = 0; i20 < arrayList6.size(); i20++) {
                            arrayList8.add(new C2Q8(c45111yWA002, (C4Ln) arrayList6.get(i20)));
                        }
                        arrayList6 = arrayList8;
                    }
                    c2q9 = new C2Q9(null, arrayList6, null, arrayList7, -1, i19, -1, size7);
                } else if (list10 != null && !list10.isEmpty() && (c4Ln = ((C2QL) list10.get(0)).A00) != null) {
                    c45181ye2 = c2qb2.A00;
                    int i21 = c2qn2.A00;
                    C45111yW c45111yW4 = c44101wk.A07;
                    c2q9 = C2Q9.A00(new C2Q8(c45111yW4 == null ? null : AbstractC45101yV.A00(c45111yW4), c4Ln), null, ((C2QM) list11.get(0)).A00, 1, i21);
                }
                c45181ye2.A01(c2q9);
            }
        }
        if (zBc32) {
            ComponentsSystrace.A00();
        }
    }

    @Override // p000X.AbstractC90174Ip
    public boolean A0g() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C2Q0 c2q0 = (C2Q0) abstractC874845h;
                Boolean bool = this.A03;
                Boolean bool2 = c2q0.A03;
                if (bool == null) {
                    if (bool2 != null) {
                        return false;
                    }
                }
                List list = this.A05;
                List list2 = c2q0.A05;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
                Boolean bool3 = this.A04;
                Boolean bool4 = c2q0.A04;
                if (bool3 != null) {
                    if (!bool3.equals(bool4)) {
                        return false;
                    }
                } else if (bool4 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
