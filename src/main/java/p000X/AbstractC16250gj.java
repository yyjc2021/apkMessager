package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0gj */
/* loaded from: classes.dex */
public abstract class AbstractC16250gj extends AbstractC16950jO {
    public static final int A1B(Comparable comparable, List list, int i) {
        int i2 = 0;
        A1M(list.size(), i);
        int i3 = i - 1;
        while (i2 <= i3) {
            int i4 = (i2 + i3) >>> 1;
            int iA00 = C06B.A00((Comparable) list.get(i4), comparable);
            if (iA00 < 0) {
                i2 = i4 + 1;
            } else {
                if (iA00 <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int A1C(List list, Function1 function1, int i) {
        int i2 = 0;
        A1M(list.size(), i);
        int i3 = i - 1;
        while (i2 <= i3) {
            int i4 = (i2 + i3) >>> 1;
            int iA01 = AnonymousClass001.A01(function1.invoke(list.get(i4)));
            if (iA01 < 0) {
                i2 = i4 + 1;
            } else {
                if (iA01 <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final ArrayList A1D(Object... objArr) {
        C24750yX.A0G(objArr, 0);
        return objArr.length == 0 ? AnonymousClass001.A0t() : new ArrayList(new C05L(objArr, true));
    }

    public static final ArrayList A1E(Object... objArr) {
        return new ArrayList(new C05L(objArr, true));
    }

    public static final List A1G(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : C24750yX.A07(list.get(0)) : C17700kr.A00;
    }

    public static final List A1H(Object... objArr) {
        C24750yX.A0G(objArr, 0);
        if (objArr.length <= 0) {
            return C17700kr.A00;
        }
        List listAsList = Arrays.asList(objArr);
        C24750yX.A0C(listAsList);
        return listAsList;
    }

    public static final List A1I(Object... objArr) {
        C24750yX.A0G(objArr, 0);
        return AbstractC061004r.A0C(objArr);
    }

    public static final C066307b A1J(Collection collection) {
        C24750yX.A0G(collection, 0);
        return new C066307b(0, collection.size() - 1);
    }

    public static final void A1M(int i, int i2) {
        if (0 > i2) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0q("fromIndex (", ") is greater than toIndex (", ").", 0, i2));
        }
        if (i2 > i) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0q("toIndex (", ") is greater than size (", ").", i2, i));
        }
    }

    public static final List A1F(Object obj) {
        if (obj == null) {
            return C17700kr.A00;
        }
        List listSingletonList = Collections.singletonList(obj);
        C24750yX.A0C(listSingletonList);
        return listSingletonList;
    }

    public static final void A1K() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static final void A1L() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
