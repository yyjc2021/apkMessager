package p000X;

/* renamed from: X.6Ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130506Ce extends C0JW {
    public static final C130506Ce A02 = new C130506Ce(0, false);
    public final long A00;
    public final boolean A01;

    public C130506Ce(long j, boolean z) {
        this.A00 = j;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130506Ce) {
                C130506Ce c130506Ce = (C130506Ce) obj;
                if (this.A00 != c130506Ce.A00 || this.A01 != c130506Ce.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18O.A00(this.A00) * 31, this.A01);
    }
}
