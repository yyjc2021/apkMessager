package p000X;

/* renamed from: X.1m3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38821m3 {
    public static final C38821m3 A02 = new C38821m3(0, 0);
    public final int A00;
    public final int A01;

    public C38821m3(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C38821m3 c38821m3 = (C38821m3) obj;
                if (c38821m3.A01 != this.A01 || c38821m3.A00 != this.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A00 + this.A01;
    }

    public String toString() {
        return this == A02 ? "EMPTY" : String.format("(enabled=0x%x,disabled=0x%x)", AnonymousClass001.A1a(Integer.valueOf(this.A01), this.A00));
    }
}
