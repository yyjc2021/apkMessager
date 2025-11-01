package p000X;

/* renamed from: X.95w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1925195w extends C0JW {
    public static final C1925195w A03 = new C1925195w(EnumC177648We.A02, "", 0);
    public final int A00;
    public final EnumC177648We A01;
    public final String A02;

    public C1925195w(EnumC177648We enumC177648We, String str, int i) {
        this.A00 = i;
        this.A01 = enumC177648We;
        this.A02 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1925195w) {
                C1925195w c1925195w = (C1925195w) obj;
                if (this.A00 != c1925195w.A00 || this.A01 != c1925195w.A01 || !C24750yX.areEqual(this.A02, c1925195w.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass002.A03(this.A01, this.A00 * 31));
    }

    public C1925195w() {
        this(EnumC177648We.A02, "", 0);
    }
}
