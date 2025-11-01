package p000X;

/* renamed from: X.60Q */
/* loaded from: classes4.dex */
public final class C60Q extends C0JW {
    public static final C60Q A03 = new C60Q(null, null, null);
    public final Number A00;
    public final Number A01;
    public final Number A02;

    public C60Q(Number number, Number number2, Number number3) {
        this.A01 = number;
        this.A00 = number2;
        this.A02 = number3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C60Q) {
                C60Q c60q = (C60Q) obj;
                if (!C24750yX.areEqual(this.A01, c60q.A01) || !C24750yX.areEqual(this.A00, c60q.A00) || !C24750yX.areEqual(this.A02, c60q.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public C60Q() {
        this(null, null, null);
    }
}
