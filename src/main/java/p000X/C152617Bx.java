package p000X;

/* renamed from: X.7Bx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C152617Bx extends C0JW implements InterfaceC30085E7w {
    public int A00;
    public int A01;
    public C22995Av6 A02;

    @Override // p000X.InterfaceC30085E7w
    public boolean BbU() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C152617Bx) {
                C152617Bx c152617Bx = (C152617Bx) obj;
                if (!C24750yX.areEqual(this.A02, c152617Bx.A02) || this.A00 != c152617Bx.A00 || this.A01 != c152617Bx.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A06(this.A02) + this.A00) * 31) + this.A01;
    }
}
