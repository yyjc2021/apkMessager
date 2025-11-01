package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class PKZ extends AbstractC91894Qr {
    public Iterator A00;
    public AbstractC38141kx A01;

    @Override // p000X.C47o
    public /* bridge */ /* synthetic */ C47o A01() {
        return ((AbstractC91894Qr) this).A02;
    }

    @Override // p000X.AbstractC91894Qr
    public EnumC39391nP A06() {
        Iterator it = this.A00;
        if (!it.hasNext()) {
            this.A01 = null;
            return EnumC39391nP.A01;
        }
        ((C47o) this).A00++;
        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) it.next();
        this.A01 = abstractC38141kx;
        return abstractC38141kx.AAH();
    }

    @Override // p000X.AbstractC91894Qr
    public AbstractC38141kx A07() {
        return this.A01;
    }

    @Override // p000X.AbstractC91894Qr
    public PKZ A08() {
        AbstractC38141kx abstractC38141kx = this.A01;
        PKZ pkz = new PKZ(this, 1);
        pkz.A00 = abstractC38141kx.A0O();
        return pkz;
    }

    @Override // p000X.AbstractC91894Qr
    public PKb A09() {
        AbstractC38141kx abstractC38141kx = this.A01;
        PKb pKb = new PKb(this, 2);
        pKb.A00 = abstractC38141kx.A0Q();
        pKb.A01 = true;
        return pKb;
    }
}
