package p000X;

/* renamed from: X.QyC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54198QyC implements InterfaceC164057lV {
    public float A00;
    public int A01;

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ byte[] BP2() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ C132756Mc BP3() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ void Chk(C132536Lg c132536Lg) {
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C54198QyC c54198QyC = (C54198QyC) obj;
                if (this.A00 != c54198QyC.A00 || this.A01 != c54198QyC.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(Float.valueOf(this.A00), 527) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC93724aA.A00(1604));
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC93724aA.A00(545));
        return AbstractC93734aB.A1A(sbA0k, this.A01);
    }
}
