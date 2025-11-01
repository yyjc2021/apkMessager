package p000X;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists$TransformingRandomAccessList;
import com.google.common.collect.Lists$TransformingSequentialList;
import dalvik.annotation.optimization.NeverInline;
import java.math.RoundingMode;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: X.1Ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC29301Ir {
    public static ArrayList A00(int initialArraySize) {
        if (initialArraySize >= 0) {
            return new ArrayList(initialArraySize);
        }
        L76.A00(initialArraySize, "initialArraySize");
        throw C0RU.createAndThrow();
    }

    public static ArrayList A01(int estimatedSize) {
        if (estimatedSize >= 0) {
            return new ArrayList(C1TD.A01(estimatedSize + 5 + (estimatedSize / 10)));
        }
        L76.A00(estimatedSize, "arraySize");
        throw C0RU.createAndThrow();
    }

    public static ArrayList A02(Iterable elements) {
        if (elements == null) {
            Preconditions.checkNotNull(elements);
            throw C0RU.createAndThrow();
        }
        if (elements instanceof Collection) {
            return new ArrayList((Collection) elements);
        }
        Iterator it = elements.iterator();
        ArrayList arrayList = new ArrayList();
        AbstractC29311Iu.A04(arrayList, it);
        return arrayList;
    }

    @NeverInline
    public static ArrayList A03(Object... elements) {
        Preconditions.checkNotNull(elements);
        ArrayList arrayListA0u = AnonymousClass001.A0u(C1TD.A01(elements.length + 5 + (r4 / 10)));
        Collections.addAll(arrayListA0u, elements);
        return arrayListA0u;
    }

    public static List A04(Function fromList, List function) {
        return function instanceof RandomAccess ? new Lists$TransformingRandomAccessList(fromList, function) : new Lists$TransformingSequentialList(fromList, function);
    }

    public static List A05(List list) {
        return list instanceof ImmutableList ? ((ImmutableList) list).reverse() : list instanceof C181518gS ? ((C181518gS) list).A00 : list instanceof RandomAccess ? new C181528gT(list) : new C181518gS(list);
    }

    public static List A06(final List list, final int size) {
        Preconditions.checkNotNull(list);
        Preconditions.checkArgument(C18O.A1T(size));
        return list instanceof RandomAccess ? new C678437g(list, size) : new AbstractList<List<T>>(list, size) { // from class: X.3bY
            public final int A00;
            public final List A01;

            {
                this.A01 = list;
                this.A00 = size;
            }

            @Override // java.util.AbstractList, java.util.List
            public /* bridge */ /* synthetic */ Object get(int index) {
                Preconditions.checkElementIndex(index, size());
                int i = this.A00;
                int i2 = index * i;
                List list2 = this.A01;
                return list2.subList(i2, Math.min(i + i2, list2.size()));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public boolean isEmpty() {
                return this.A01.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return AbstractC29171Hy.A02(RoundingMode.CEILING, this.A01.size(), this.A00);
            }
        };
    }
}
