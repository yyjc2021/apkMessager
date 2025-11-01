package p000X;

/* renamed from: X.7bW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158247bW implements InterfaceC164057lV {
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
                C158247bW c158247bW = (C158247bW) obj;
                if (this.A00 != c158247bW.A00 || this.A01 != c158247bW.A01) {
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
        sbA0k.append("xyz: latitude=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC50862Ofx.A00(51));
        sbA0k.append(this.A01);
        return sbA0k.toString();
    }
}
