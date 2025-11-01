package p000X;

/* renamed from: X.9gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201369gx {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C201369gx) {
                C201369gx c201369gx = (C201369gx) obj;
                if (!C24750yX.areEqual(this.A00, c201369gx.A00) || !C24750yX.areEqual(this.A01, c201369gx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }
}
