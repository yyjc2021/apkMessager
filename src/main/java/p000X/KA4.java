package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class KA4 implements InterfaceC44551KyX {
    public int A00;
    public boolean A01;
    public final InterfaceC44551KyX A02;
    public final List A03 = AnonymousClass001.A0t();

    public KA4(InterfaceC44551KyX interfaceC44551KyX) {
        this.A02 = interfaceC44551KyX;
        interfaceC44551KyX.A6I(new KA6(this, 0));
    }

    @Override // p000X.InterfaceC44551KyX
    public void A6I(InterfaceC44257Kte interfaceC44257Kte) {
        C24750yX.A0G(interfaceC44257Kte, 0);
        List list = this.A03;
        if (list.contains(interfaceC44257Kte)) {
            return;
        }
        list.add(interfaceC44257Kte);
    }

    @Override // p000X.InterfaceC44551KyX
    public boolean BV1() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44551KyX
    public void cancel() {
        if (this.A01) {
            this.A01 = false;
            InterfaceC44551KyX interfaceC44551KyX = this.A02;
            if (interfaceC44551KyX.BV1()) {
                interfaceC44551KyX.cancel();
            }
            Iterator it = this.A03.iterator();
            while (it.hasNext()) {
                ((InterfaceC44257Kte) it.next()).C5o(true);
            }
            this.A01 = false;
            this.A00 = 0;
        }
    }

    @Override // p000X.InterfaceC44551KyX
    public void start() {
        if (this.A01) {
            throw AnonymousClass001.A0P("start() called more than once");
        }
        this.A01 = true;
        this.A02.start();
    }
}
