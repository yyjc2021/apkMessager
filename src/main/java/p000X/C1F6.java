package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.1F6 */
/* loaded from: classes2.dex */
public class C1F6 extends AbstractC63002tA {
    public int A00;
    public Object[] A01;

    public C1F6() {
        this.A02 = new Object[4];
        super.A00 = 0;
    }

    @Override // p000X.C1C4
    /* renamed from: A06 */
    public ImmutableSet build() {
        ImmutableSet immutableSetA0A;
        int i = super.A00;
        if (i == 0) {
            return RegularImmutableSet.A05;
        }
        if (i == 1) {
            Object obj = this.A02[0];
            obj.getClass();
            return new SingletonImmutableSet(obj);
        }
        if (this.A01 == null || ImmutableSet.A00(i) != this.A01.length) {
            immutableSetA0A = ImmutableSet.A0A(this.A02, super.A00);
            super.A00 = immutableSetA0A.size();
        } else {
            int i2 = super.A00;
            Object[] objArrCopyOf = this.A02;
            int length = objArrCopyOf.length;
            if (i2 < (length >> 1) + (length >> 2)) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i2);
            }
            int i3 = this.A00;
            immutableSetA0A = new RegularImmutableSet(objArrCopyOf, this.A01, i3, r6.length - 1, super.A00);
        }
        super.A01 = true;
        this.A01 = null;
        return immutableSetA0A;
    }

    public void A07(Iterable elements) {
        if (elements == null) {
            Preconditions.checkNotNull(elements);
            throw C0RU.createAndThrow();
        }
        if (this.A01 == null) {
            super.A05(elements);
            return;
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            A08(it.next());
        }
    }

    public void A08(Object element) {
        Preconditions.checkNotNull(element);
        if (this.A01 != null) {
            int iA00 = ImmutableSet.A00(super.A00);
            int length = this.A01.length;
            if (iA00 <= length) {
                int i = length - 1;
                int iHashCode = element.hashCode();
                int iA01 = C1AH.A01(iHashCode);
                while (true) {
                    int i2 = iA01 & i;
                    Object[] objArr = this.A01;
                    Object obj = objArr[i2];
                    if (obj == null) {
                        objArr[i2] = element;
                        this.A00 += iHashCode;
                        super.add(element);
                        return;
                    } else if (obj.equals(element)) {
                        return;
                    } else {
                        iA01 = i2 + 1;
                    }
                }
            }
        }
        this.A01 = null;
        super.add(element);
    }

    public void A09(Object... elements) {
        if (this.A01 == null) {
            super.add(elements);
            return;
        }
        for (Object obj : elements) {
            A08(obj);
        }
    }

    @Override // p000X.AbstractC63002tA, p000X.C1C4
    public /* bridge */ /* synthetic */ C1C4 add(Object element) {
        A08(element);
        return this;
    }

    @Override // p000X.AbstractC63002tA, p000X.C1C4
    public /* bridge */ /* synthetic */ C1C4 add(Object[] elements) {
        A09(elements);
        return this;
    }

    @Override // p000X.AbstractC63002tA, p000X.C1C4
    public /* bridge */ /* synthetic */ AbstractC63002tA add(Object element) {
        A08(element);
        return this;
    }
}
