package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.2QJ */
/* loaded from: classes2.dex */
public final class C2QJ implements InterfaceC89544Fr {
    public final int A00;
    public final C2QA A01;
    public final C2QB A02;
    public final List A03;
    public final List A04;
    public final List A05;
    public final List A06;
    public final List A07;

    public C2QJ(C2QA c2qa, C2QB c2qb, List list, List list2) {
        this.A07 = list;
        this.A05 = list2;
        this.A01 = c2qa;
        this.A02 = c2qb;
        int size = list != null ? list.size() : 0;
        this.A00 = size;
        this.A03 = new ArrayList();
        this.A06 = new ArrayList();
        this.A04 = new ArrayList();
        for (int i = 0; i < size; i++) {
            List list3 = this.A06;
            C2QL c2ql = new C2QL();
            c2ql.A00 = null;
            c2ql.A01 = false;
            list3.add(c2ql);
            List list4 = this.A04;
            List list5 = this.A07;
            list4.add(new C2QM(list5 != null ? list5.get(i) : null, null));
        }
    }

    @Override // p000X.InterfaceC89544Fr
    public void Bu1(int i, int i2, Object obj) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            C2QL c2ql = (C2QL) this.A06.get(i4);
            c2ql.A01 = true;
            arrayList.add(c2ql);
            arrayList2.add(this.A04.get(i4));
        }
        this.A03.add(new C2QN(arrayList, arrayList2, 1, i, -1));
    }

    @Override // p000X.InterfaceC89544Fr
    public void C9c(int i, int i2) {
        ArrayList arrayList = new ArrayList(i2);
        ArrayList arrayList2 = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            C2QL c2ql = new C2QL();
            c2ql.A00 = null;
            c2ql.A01 = true;
            this.A06.add(i4, c2ql);
            arrayList.add(c2ql);
            C2QM c2qm = new C2QM(null, null);
            this.A04.add(i4, c2qm);
            arrayList2.add(c2qm);
        }
        this.A03.add(new C2QN(arrayList, arrayList2, 0, i, -1));
    }

    @Override // p000X.InterfaceC89544Fr
    public void CG3(int i, int i2) {
        ArrayList arrayList = new ArrayList(1);
        List list = this.A06;
        list.add(i2, list.remove(i));
        List list2 = this.A04;
        Object objRemove = list2.remove(i);
        arrayList.add(objRemove);
        list2.add(i2, objRemove);
        this.A03.add(new C2QN(null, arrayList, 3, i, i2));
    }

    @Override // p000X.InterfaceC89544Fr
    public void CPA(int i, int i2) {
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.A06.remove(i);
            arrayList.add(this.A04.remove(i));
        }
        this.A03.add(new C2QN(null, arrayList, 2, i, i2));
    }
}
