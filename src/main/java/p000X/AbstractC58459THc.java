package p000X;

import java.util.List;

/* renamed from: X.THc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58459THc {
    public static final void A00(List list, int i) {
        int size = list.size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0q("Index ", " is out of bounds. The list has ", " elements.", i, size));
        }
    }

    public static final void A01(List list, int i, int i2) {
        if (i > i2) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0q("Indices are out of order. fromIndex (", ") is greater than toIndex (", ").", i, i2));
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0i("fromIndex (", ") is less than 0.", i));
        }
        if (i2 > list.size()) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0g("toIndex (", ") is more than than the list size (", ')', i2, list.size()));
        }
    }
}
