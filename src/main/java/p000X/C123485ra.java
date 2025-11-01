package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.5ra */
/* loaded from: classes4.dex */
public final class C123485ra extends AbstractC56261RzD {
    public InterfaceC163547kd A03;
    public final int A05;
    public final UAp A06;
    public final C48Z A07;
    public final List A09;
    public final HashSet A08 = new HashSet();
    public int A02 = 0;
    public int A01 = 0;
    public boolean A04 = false;
    public boolean A00 = false;

    public C123485ra(List list, int i) {
        this.A05 = i;
        this.A09 = list;
        if (list.isEmpty()) {
            throw AnonymousClass001.A0L("Empty binding parallel");
        }
        this.A06 = new UAp() { // from class: X.5rb
            public C123495rb() {
            }

            @Override // p000X.UAp
            public void BtG(AbstractC56261RzD abstractC56261RzD) {
                C123485ra.A00(abstractC56261RzD, this.A00);
            }

            @Override // p000X.UAp
            public void C5k(AbstractC56261RzD abstractC56261RzD) {
                C123485ra.A00(abstractC56261RzD, this.A00);
            }

            @Override // p000X.UAp
            public void CRa(AbstractC56261RzD abstractC56261RzD) {
            }

            @Override // p000X.UAp
            public void Cet(AbstractC56261RzD abstractC56261RzD) {
            }

            @Override // p000X.UAp
            public boolean D8t(AbstractC56261RzD abstractC56261RzD) {
                return true;
            }
        };
        this.A07 = i == 0 ? null : new C64222vZ(this, 0);
    }

    public static void A00(AbstractC56261RzD abstractC56261RzD, C123485ra c123485ra) {
        HashSet hashSet = c123485ra.A08;
        if (hashSet.contains(abstractC56261RzD)) {
            throw AnonymousClass001.A0T("Binding unexpectedly completed twice");
        }
        hashSet.add(abstractC56261RzD);
        c123485ra.A01++;
        abstractC56261RzD.A01.remove(c123485ra.A06);
        if (c123485ra.A01 >= c123485ra.A09.size()) {
            c123485ra.A00 = false;
            c123485ra.A03();
        }
    }

    @NeverInline
    public static void A01(C123485ra c123485ra) {
        List list = c123485ra.A09;
        ((AbstractC56261RzD) list.get(c123485ra.A02)).A09(c123485ra.A03);
        int i = c123485ra.A02 + 1;
        c123485ra.A02 = i;
        if (i < list.size()) {
            C123435rV.A02.A02(c123485ra.A07, c123485ra.A05);
        }
    }

    @Override // p000X.AbstractC56261RzD
    public void A07() {
        A04();
        List list = this.A09;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC56261RzD) list.get(i)).A07();
        }
    }

    @Override // p000X.AbstractC56261RzD
    public void A08() {
        if (this.A00) {
            this.A00 = false;
            this.A03 = null;
            List list = this.A09;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                AbstractC56261RzD abstractC56261RzD = (AbstractC56261RzD) list.get(i);
                if (abstractC56261RzD.A0B()) {
                    abstractC56261RzD.A08();
                }
            }
        }
    }

    @Override // p000X.AbstractC56261RzD
    public void A09(InterfaceC163547kd interfaceC163547kd) {
        if (this.A04) {
            throw AnonymousClass001.A0T("Starting binding multiple times");
        }
        this.A04 = true;
        this.A03 = interfaceC163547kd;
        if (!A06()) {
            A02();
            return;
        }
        A05();
        this.A00 = true;
        List<AbstractC56261RzD> list = this.A09;
        for (AbstractC56261RzD abstractC56261RzD : list) {
            abstractC56261RzD.A01.add(this.A06);
        }
        int i = this.A05;
        int size = list.size();
        if (i != 0) {
            for (int i2 = 1; i2 < size; i2++) {
                ((AbstractC56261RzD) list.get(i2)).A07();
            }
            A01(this);
            return;
        }
        for (int i3 = 0; i3 < size; i3++) {
            ((AbstractC56261RzD) list.get(i3)).A09(this.A03);
        }
        this.A02 = list.size();
    }

    @Override // p000X.AbstractC56261RzD
    public void A0A(ArrayList arrayList) {
        List list = this.A09;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC56261RzD) list.get(i)).A0A(arrayList);
        }
    }

    @Override // p000X.AbstractC56261RzD
    public boolean A0B() {
        return this.A00;
    }
}
