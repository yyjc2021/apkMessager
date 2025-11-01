package p000X;

/* renamed from: X.91l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1916991l implements Comparable {
    public int A00;
    public int A01;
    public InterfaceC22268Aio A02;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C1916991l c1916991l = (C1916991l) obj;
        C24750yX.A0G(c1916991l, 0);
        if (C24750yX.areEqual(this.A02, c1916991l.A02)) {
            return 0;
        }
        int i = this.A01;
        int i2 = c1916991l.A01;
        if (i == i2) {
            if (this.A00 >= c1916991l.A00) {
                return -1;
            }
        } else if (i > i2) {
            return -1;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1916991l) {
            return C24750yX.areEqual(this.A02, ((C1916991l) obj).A02);
        }
        return false;
    }

    public int hashCode() {
        return this.A02.hashCode();
    }
}
