package p000X;

/* loaded from: classes9.dex */
public final class LG5 implements InterfaceC50500OVr {
    public final InterfaceC50500OVr A00;
    public final Object A01;
    public final int A02;

    public LG5(InterfaceC50500OVr interfaceC50500OVr, Object obj) {
        this.A00 = interfaceC50500OVr;
        this.A01 = obj;
        this.A02 = interfaceC50500OVr.BC9();
    }

    @Override // p000X.InterfaceC50500OVr
    public Integer B6n() {
        return null;
    }

    @Override // p000X.InterfaceC50500OVr
    public int BC9() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LG5) {
                LG5 lg5 = (LG5) obj;
                if (!C24750yX.areEqual(this.A00, lg5.A00) || !C24750yX.areEqual(this.A01, lg5.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ConfigWithLayoutData(config=");
        sbA0k.append(this.A00);
        sbA0k.append(", layoutData=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
