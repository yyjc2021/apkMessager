package p000X;

import java.util.Comparator;

/* renamed from: X.7z2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC171267z2 {
    public static final Comparator A00;

    static {
        final C187398ri c187398ri = new C187398ri(13);
        final C10630Qr c10630Qr = C10630Qr.A00;
        C24750yX.A0G(c10630Qr, 0);
        final Comparator comparator = new Comparator() { // from class: X.0Qs
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Comparator comparator2 = c10630Qr;
                if (obj == obj2) {
                    return 0;
                }
                if (obj == null) {
                    return -1;
                }
                if (obj2 == null) {
                    return 1;
                }
                return comparator2.compare(obj, obj2);
            }
        };
        final C187428rm c187428rm = new C187428rm(new Comparator() { // from class: X.7z3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int iCompare = c187398ri.compare(obj, obj2);
                return iCompare == 0 ? comparator.compare(((AbstractC187088rA) ((InterfaceC164647mX) obj)).A07, ((AbstractC187088rA) ((InterfaceC164647mX) obj2)).A07) : iCompare;
            }
        }, 16);
        A00 = new Comparator() { // from class: X.0Qs
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Comparator comparator2 = c187428rm;
                if (obj == obj2) {
                    return 0;
                }
                if (obj == null) {
                    return -1;
                }
                if (obj2 == null) {
                    return 1;
                }
                return comparator2.compare(obj, obj2);
            }
        };
    }
}
