package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.2tA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63002tA extends C1C4 {
    public int A00;
    public boolean A01;
    public Object[] A02;

    private void A04(int newElements) {
        Object[] objArr = this.A02;
        int length = objArr.length;
        int iA00 = C1C4.A00(length, this.A00 + newElements);
        if (iA00 > length || this.A01) {
            this.A02 = Arrays.copyOf(objArr, iA00);
            this.A01 = false;
        }
    }

    public void A05(Iterable elements) {
        if (elements instanceof Collection) {
            Collection collection = (Collection) elements;
            A04(collection.size());
            if (collection instanceof ImmutableCollection) {
                this.A00 = ((ImmutableCollection) collection).copyIntoArray(this.A02, this.A00);
                return;
            }
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    @Override // p000X.C1C4
    public AbstractC63002tA add(Object element) {
        if (element == null) {
            Preconditions.checkNotNull(element);
            throw C0RU.createAndThrow();
        }
        A04(1);
        Object[] objArr = this.A02;
        int i = this.A00;
        this.A00 = i + 1;
        objArr[i] = element;
        return this;
    }

    @Override // p000X.C1C4
    public C1C4 add(Object... elements) {
        int length = elements.length;
        C1AF.A00(elements, length);
        A04(length);
        System.arraycopy(elements, 0, this.A02, this.A00, length);
        this.A00 += length;
        return this;
    }

    @Override // p000X.C1C4
    public /* bridge */ /* synthetic */ C1C4 add(Object element) {
        throw C0RU.createAndThrow();
    }
}
