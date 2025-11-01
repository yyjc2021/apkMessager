package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class PKb extends AbstractC91894Qr {
    public Iterator A00;
    public boolean A01;
    public Map.Entry A02;

    @Override // p000X.C47o
    public /* bridge */ /* synthetic */ C47o A01() {
        return ((AbstractC91894Qr) this).A02;
    }

    @Override // p000X.AbstractC91894Qr
    public EnumC39391nP A06() {
        if (!this.A01) {
            this.A01 = true;
            return ((AbstractC38141kx) this.A02.getValue()).AAH();
        }
        Iterator it = this.A00;
        if (!it.hasNext()) {
            ((AbstractC91894Qr) this).A01 = null;
            this.A02 = null;
            return EnumC39391nP.A02;
        }
        ((C47o) this).A00++;
        this.A01 = false;
        Map.Entry entryA13 = AnonymousClass001.A13(it);
        this.A02 = entryA13;
        ((AbstractC91894Qr) this).A01 = entryA13 != null ? (String) entryA13.getKey() : null;
        return EnumC39391nP.A03;
    }

    @Override // p000X.AbstractC91894Qr
    public AbstractC38141kx A07() {
        Map.Entry entry = this.A02;
        if (entry == null) {
            return null;
        }
        return (AbstractC38141kx) entry.getValue();
    }

    @Override // p000X.AbstractC91894Qr
    public PKZ A08() {
        AbstractC38141kx abstractC38141kxA07 = A07();
        PKZ pkz = new PKZ(this, 1);
        pkz.A00 = abstractC38141kxA07.A0O();
        return pkz;
    }

    @Override // p000X.AbstractC91894Qr
    public PKb A09() {
        AbstractC38141kx abstractC38141kxA07 = A07();
        PKb pKb = new PKb(this, 2);
        pKb.A00 = abstractC38141kxA07.A0Q();
        pKb.A01 = true;
        return pKb;
    }
}
