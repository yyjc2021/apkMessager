package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.RegularImmutableMultiset;

/* renamed from: X.63h */
/* loaded from: classes4.dex */
public class C1284663h extends C1C4 {
    public C1284763i A00;
    public boolean A01;

    public C1284663h(int estimatedDistinct) {
        this.A01 = false;
        C1284763i c1284763i = new C1284763i();
        c1284763i.A09(estimatedDistinct);
        this.A00 = c1284763i;
    }

    @Override // p000X.C1C4
    /* renamed from: A00 */
    public ImmutableMultiset build() {
        if (this instanceof C63j) {
            return ((C63j) this).build();
        }
        this.A00.getClass();
        C1284763i c1284763i = this.A00;
        if (c1284763i.A01 == 0) {
            return RegularImmutableMultiset.A03;
        }
        this.A01 = true;
        return new RegularImmutableMultiset(c1284763i);
    }

    public void A01(Object element, int occurrences) {
        if (this instanceof C63j) {
            ((C63j) this).A06(element, occurrences);
            return;
        }
        this.A00.getClass();
        if (occurrences != 0) {
            if (this.A01) {
                C1284763i c1284763i = this.A00;
                C1284763i c1284763i2 = new C1284763i();
                c1284763i2.A09(c1284763i.A01);
                for (int iA03 = c1284763i.A03(); iA03 != -1; iA03 = c1284763i.A04(iA03)) {
                    Preconditions.checkElementIndex(iA03, c1284763i.A01);
                    Object obj = c1284763i.A05[iA03];
                    Preconditions.checkElementIndex(iA03, c1284763i.A01);
                    c1284763i2.A0C(obj, c1284763i.A03[iA03]);
                }
                this.A00 = c1284763i2;
            }
            this.A01 = false;
            Preconditions.checkNotNull(element);
            C1284763i c1284763i3 = this.A00;
            int iA06 = c1284763i3.A06(element);
            c1284763i3.A0C(element, occurrences + (iA06 == -1 ? 0 : c1284763i3.A03[iA06]));
        }
    }

    public void A02(Object... elements) {
        if (!(this instanceof C63j)) {
            super.add(elements);
            return;
        }
        C63j c63j = (C63j) this;
        for (Object obj : elements) {
            c63j.A06(obj, 1);
        }
    }

    @Override // p000X.C1C4
    public /* bridge */ /* synthetic */ C1C4 add(Object element) {
        if (this instanceof C63j) {
            ((C63j) this).A06(element, 1);
            return this;
        }
        A01(element, 1);
        return this;
    }

    public C1284663h() {
        this(4);
    }

    @Override // p000X.C1C4
    public /* bridge */ /* synthetic */ C1C4 add(Object[] elements) {
        A02(elements);
        return this;
    }
}
