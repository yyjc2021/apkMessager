package p000X;

import java.util.Iterator;

/* renamed from: X.7Lo, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7Lo extends AbstractC36482HUz {
    public InterfaceC44137Krh A00;

    public void A0i(InterfaceC44137Krh interfaceC44137Krh) {
        if (!(this instanceof AbstractC131866Ip)) {
            this.A00 = interfaceC44137Krh;
            return;
        }
        AbstractC131866Ip abstractC131866Ip = (AbstractC131866Ip) this;
        ((C7Lo) abstractC131866Ip).A00 = interfaceC44137Krh;
        Iterator it = abstractC131866Ip.A01.iterator();
        while (it.hasNext()) {
            AbstractC36482HUz abstractC36482HUzA0s = AbstractC93734aB.A0s(it);
            if (abstractC36482HUzA0s instanceof C7Lo) {
                ((C7Lo) abstractC36482HUzA0s).A0i(interfaceC44137Krh);
            }
        }
    }
}
