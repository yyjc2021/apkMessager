package p000X;

/* loaded from: classes9.dex */
public final class MC9 extends O6K {
    public boolean A00;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        O6K o6k = (O6K) obj;
        int iA01 = o6k.A01();
        if (7 != iA01) {
            return 7 - iA01;
        }
        return (true != this.A00 ? 20 : 21) - (true == ((MC9) o6k).A00 ? 21 : 20);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj != null && getClass() == obj.getClass() && this.A00 == ((MC9) obj).A00);
    }

    public final int hashCode() {
        return AbstractC93744aC.A03(7, Boolean.valueOf(this.A00));
    }

    public final String toString() {
        return Boolean.toString(this.A00);
    }
}
