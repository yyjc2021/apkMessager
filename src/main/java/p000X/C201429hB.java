package p000X;

/* renamed from: X.9hB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201429hB {
    public EnumC131616Hn A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C201429hB) {
                C201429hB c201429hB = (C201429hB) obj;
                if (this.A02 != c201429hB.A02 || this.A00 != c201429hB.A00 || !C24750yX.areEqual(this.A01, c201429hB.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, (C2N6.A05(this.A02) * 31) + AbstractC165647oU.A08(this.A00));
    }
}
