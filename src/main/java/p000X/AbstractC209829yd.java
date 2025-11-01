package p000X;

import java.util.Iterator;

/* renamed from: X.9yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC209829yd {
    public static final EnumC198219Yb A00(int i) {
        Object next;
        Iterator<E> it = EnumC198219Yb.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EnumC198219Yb) next).modeId == i) {
                break;
            }
        }
        return (EnumC198219Yb) next;
    }

    public static final EnumC198219Yb A01(String str) {
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1848957518) {
            if (str.equals("SIMPLE")) {
                return EnumC198219Yb.A04;
            }
            return null;
        }
        if (iHashCode == 77867646) {
            if (str.equals("RETRO")) {
                return EnumC198219Yb.A03;
            }
            return null;
        }
        if (iHashCode == 320532812 && str.equals("MESSAGES")) {
            return EnumC198219Yb.A02;
        }
        return null;
    }
}
