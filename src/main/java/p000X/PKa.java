package p000X;

/* loaded from: classes10.dex */
public final class PKa extends AbstractC91894Qr {
    public AbstractC38141kx A00;
    public boolean A01;

    @Override // p000X.C47o
    public /* bridge */ /* synthetic */ C47o A01() {
        return ((AbstractC91894Qr) this).A02;
    }

    @Override // p000X.AbstractC91894Qr
    public EnumC39391nP A06() {
        if (this.A01) {
            this.A00 = null;
            return null;
        }
        ((C47o) this).A00++;
        this.A01 = true;
        return this.A00.AAH();
    }

    @Override // p000X.AbstractC91894Qr
    public AbstractC38141kx A07() {
        if (this.A01) {
            return this.A00;
        }
        return null;
    }

    @Override // p000X.AbstractC91894Qr
    public PKZ A08() {
        AbstractC38141kx abstractC38141kx = this.A00;
        PKZ pkz = new PKZ(this, 1);
        pkz.A00 = abstractC38141kx.A0O();
        return pkz;
    }

    @Override // p000X.AbstractC91894Qr
    public PKb A09() {
        AbstractC38141kx abstractC38141kx = this.A00;
        PKb pKb = new PKb(this, 2);
        pKb.A00 = abstractC38141kx.A0Q();
        pKb.A01 = true;
        return pKb;
    }
}
