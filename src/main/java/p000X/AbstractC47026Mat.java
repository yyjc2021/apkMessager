package p000X;

import java.util.Iterator;

/* renamed from: X.Mat, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47026Mat {
    public static final EnumC46579MGi A00(String str) {
        Object next;
        Iterator<E> it = EnumC46579MGi.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((EnumC46579MGi) next).name(), str)) {
                break;
            }
        }
        EnumC46579MGi enumC46579MGi = (EnumC46579MGi) next;
        return enumC46579MGi == null ? EnumC46579MGi.A07 : enumC46579MGi;
    }
}
