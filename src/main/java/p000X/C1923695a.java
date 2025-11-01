package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.95a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1923695a {
    public static volatile C1290065y A04;
    public final int A00;
    public final boolean A01;
    public final C1290065y A02;
    public final Set A03;

    public C1923695a(C1290065y c1290065y, Set set, int i, boolean z) {
        this.A00 = i;
        this.A02 = c1290065y;
        this.A01 = z;
        this.A03 = Collections.unmodifiableSet(set);
    }

    public C1290065y A00() {
        if (this.A03.contains("corners")) {
            return this.A02;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = new C1290065y();
                }
            }
        }
        return A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1923695a) {
                C1923695a c1923695a = (C1923695a) obj;
                if (this.A00 != c1923695a.A00 || !C24750yX.areEqual(A00(), c1923695a.A00()) || this.A01 != c1923695a.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(A00(), (274815 + this.A00) * 31), this.A01);
    }
}
