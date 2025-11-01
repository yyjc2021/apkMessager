package p000X;

/* renamed from: X.QyB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54197QyB implements InterfaceC164057lV {
    public float A00;
    public float A01;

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
                C54197QyB c54197QyB = (C54197QyB) obj;
                if (this.A00 != c54197QyB.A00 || this.A01 != c54197QyB.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(Float.valueOf(this.A01), AnonymousClass002.A03(Float.valueOf(this.A00), 527));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC93724aA.A00(1730));
        sbA0k.append(this.A00);
        sbA0k.append(", longitude=");
        sbA0k.append(this.A01);
        return sbA0k.toString();
    }
}
