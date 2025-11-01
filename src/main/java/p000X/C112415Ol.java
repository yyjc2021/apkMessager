package p000X;

/* renamed from: X.5Ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112415Ol extends C0JW {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final InterfaceC165077nI A04;

    public C112415Ol(InterfaceC165077nI interfaceC165077nI, int i, int i2, long j, long j2) {
        this.A04 = interfaceC165077nI;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = j;
        this.A02 = j2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C112415Ol) {
                C112415Ol c112415Ol = (C112415Ol) obj;
                if (!C24750yX.areEqual(this.A04, c112415Ol.A04) || this.A01 != c112415Ol.A01 || this.A00 != c112415Ol.A00 || this.A03 != c112415Ol.A03 || this.A02 != c112415Ol.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        InterfaceC165077nI interfaceC165077nI = this.A04;
        int iHashCode = (((((interfaceC165077nI == null ? 0 : interfaceC165077nI.hashCode()) * 31) + this.A01) * 31) + this.A00) * 31;
        long j = this.A03;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.A02;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }
}
