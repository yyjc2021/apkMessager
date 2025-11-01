package p000X;

/* renamed from: X.7pW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7pW extends C0JW implements InterfaceC21909AcT {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7pW) {
                C7pW c7pW = (C7pW) obj;
                if (!C24750yX.areEqual(this.A01, c7pW.A01) || !C24750yX.areEqual(this.A00, c7pW.A00) || !C24750yX.areEqual(this.A02, c7pW.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A00, AbstractC93734aB.A03(this.A01)) + C18P.A05(this.A02);
    }
}
