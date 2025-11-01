package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class KA3 implements InterfaceC44551KyX {
    public int A00;
    public List A01;
    public boolean A02;
    public InterfaceC44551KyX[] A03;

    @Override // p000X.InterfaceC44551KyX
    public void A6I(InterfaceC44257Kte interfaceC44257Kte) {
        C24750yX.A0G(interfaceC44257Kte, 0);
        List list = this.A01;
        if (list.contains(interfaceC44257Kte)) {
            return;
        }
        list.add(interfaceC44257Kte);
    }

    @Override // p000X.InterfaceC44551KyX
    public boolean BV1() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44551KyX
    public void cancel() {
        if (this.A02) {
            this.A02 = false;
            for (InterfaceC44551KyX interfaceC44551KyX : this.A03) {
                if (interfaceC44551KyX.BV1()) {
                    interfaceC44551KyX.cancel();
                }
            }
            Iterator it = this.A01.iterator();
            while (it.hasNext()) {
                ((InterfaceC44257Kte) it.next()).C5o(true);
            }
            this.A02 = false;
            this.A00 = 0;
        }
    }

    @Override // p000X.InterfaceC44551KyX
    public void start() {
        if (this.A02) {
            throw AnonymousClass001.A0P("start() called more than once");
        }
        InterfaceC44551KyX[] interfaceC44551KyXArr = this.A03;
        int length = interfaceC44551KyXArr.length;
        if (length == 0) {
            throw AnonymousClass001.A0L("Empty animators collection");
        }
        this.A02 = true;
        int i = 0;
        do {
            interfaceC44551KyXArr[i].start();
            i++;
        } while (i < length);
    }
}
