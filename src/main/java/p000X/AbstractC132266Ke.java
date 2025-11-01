package p000X;

import java.util.Iterator;

/* renamed from: X.6Ke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC132266Ke {
    public static final EnumC116765eC A00(String str) {
        Object next;
        Iterator<E> it = EnumC116765eC.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((EnumC116765eC) next).value, str)) {
                break;
            }
        }
        return (EnumC116765eC) next;
    }
}
