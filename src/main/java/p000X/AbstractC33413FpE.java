package p000X;

import java.util.Iterator;

/* renamed from: X.FpE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33413FpE {
    public static final String A00(int i) {
        Object next;
        String strName;
        Iterator<E> it = EnumC165757of.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EnumC165757of) next).f393id == i) {
                break;
            }
        }
        EnumC165757of enumC165757of = (EnumC165757of) next;
        return (enumC165757of == null || (strName = enumC165757of.name()) == null) ? "" : strName;
    }
}
