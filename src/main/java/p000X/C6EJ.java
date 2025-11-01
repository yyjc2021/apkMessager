package p000X;

/* renamed from: X.6EJ */
/* loaded from: classes4.dex */
public final class C6EJ extends C0JW implements InterfaceC21909AcT {
    public final String A00;
    public final String A01;
    public final String A02;
    public final int A03;

    public C6EJ(String str, String str2, int i, String str3) {
        this.A01 = str;
        this.A02 = str2;
        this.A03 = i;
        this.A00 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6EJ) {
                C6EJ c6ej = (C6EJ) obj;
                if (!C24750yX.areEqual(this.A01, c6ej.A01) || !C24750yX.areEqual(this.A02, c6ej.A02) || this.A03 != c6ej.A03 || !C24750yX.areEqual(this.A00, c6ej.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01)) + this.A03) * 31) + C18P.A05(this.A00);
    }
}
