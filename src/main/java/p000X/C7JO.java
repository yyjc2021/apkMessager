package p000X;

/* renamed from: X.7JO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JO extends C0JW implements InterfaceC21954AdD {
    public String A00;
    public boolean A01;

    @Override // p000X.InterfaceC21954AdD
    public int BS6() {
        return hashCode();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JO) {
                C7JO c7jo = (C7JO) obj;
                if (!C24750yX.areEqual(this.A00, c7jo.A00) || this.A01 != c7jo.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A03(this.A00), this.A01);
    }
}
