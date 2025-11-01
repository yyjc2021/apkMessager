package p000X;

/* renamed from: X.70l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1509270l implements InterfaceC21900AcK {
    public final InterfaceC164647mX A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;

    public C1509270l(InterfaceC164647mX interfaceC164647mX, String str, boolean z, boolean z2) {
        this.A01 = str;
        this.A02 = z;
        this.A03 = z2;
        this.A00 = interfaceC164647mX;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1509270l) {
                C1509270l c1509270l = (C1509270l) obj;
                if (!C24750yX.areEqual(this.A01, c1509270l.A01) || this.A02 != c1509270l.A02 || this.A03 != c1509270l.A03 || !C24750yX.areEqual(this.A00, c1509270l.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A03(this.A01), this.A02), this.A03));
    }
}
