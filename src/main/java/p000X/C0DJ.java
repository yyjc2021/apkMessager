package p000X;

import java.util.Comparator;

/* renamed from: X.0DJ */
/* loaded from: classes.dex */
public final class C0DJ implements Comparator {
    public static final C0DJ A00 = new C0DJ();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj2;
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(comparable, 1);
        return comparable.compareTo(obj);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return C10630Qr.A00;
    }
}
