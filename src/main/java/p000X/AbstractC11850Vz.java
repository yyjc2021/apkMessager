package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC11850Vz extends C0VB {
    @NeverInline
    public static final Object A04(List list) {
        C24750yX.A0G(list, 0);
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(AnonymousClass001.A05(list));
    }

    public static final void A05(Iterable iterable, Collection collection) {
        C24750yX.A0G(collection, 0);
        C24750yX.A0G(iterable, 1);
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static final boolean A08(List list, Function1 function1) {
        C24750yX.A0G(list, 0);
        if (!(list instanceof RandomAccess)) {
            if (!(list instanceof C0SI) || (list instanceof C0SK)) {
                return A07(list, function1, true);
            }
            C07260Aa.A05(list, "kotlin.collections.MutableIterable");
            throw C0RU.createAndThrow();
        }
        int iA05 = AnonymousClass001.A05(list);
        int i = 0;
        if (iA05 >= 0) {
            int i2 = 0;
            while (true) {
                Object obj = list.get(i2);
                if (!((Boolean) function1.invoke(obj)).booleanValue()) {
                    if (i != i2) {
                        list.set(i, obj);
                    }
                    i++;
                }
                if (i2 == iA05) {
                    break;
                }
                i2++;
            }
        }
        if (i >= list.size()) {
            return false;
        }
        int iA052 = AnonymousClass001.A05(list);
        if (i <= iA052) {
            while (true) {
                list.remove(iA052);
                if (iA052 == i) {
                    break;
                }
                iA052--;
            }
        }
        return true;
    }

    @NeverInline
    public static final Object A03(List list) {
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(list.size() - 1);
    }

    public static final void A06(Collection collection, Object[] objArr) {
        List listAsList = Arrays.asList(objArr);
        C24750yX.A0C(listAsList);
        collection.addAll(listAsList);
    }

    public static final boolean A07(Iterable iterable, Function1 function1, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (AnonymousClass001.A1U(function1.invoke(it.next())) == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }
}
