package p000X;

import java.util.Comparator;

/* renamed from: X.0Qr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10630Qr implements Comparator {
    public static final C10630Qr A00 = new C10630Qr();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        C24750yX.A0G(comparable, 0);
        C24750yX.A0G(obj2, 1);
        return comparable.compareTo(obj2);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return C0DJ.A00;
    }
}
