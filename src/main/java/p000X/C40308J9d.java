package p000X;

import java.util.Map;

/* renamed from: X.J9d */
/* loaded from: classes8.dex */
public final class C40308J9d {
    public InterfaceC44416KwK A00;
    public Map A01;
    public InterfaceC44416KwK A02;

    public final void A00(InterfaceC44416KwK interfaceC44416KwK, InterfaceC44416KwK interfaceC44416KwK2, Object obj) {
        AbstractC93754aD.A1K(interfaceC44416KwK, interfaceC44416KwK2);
        Map map = this.A01;
        Map mapA12 = C18N.A12(interfaceC44416KwK, map);
        if (mapA12 == null) {
            mapA12 = AnonymousClass001.A0w();
            map.put(interfaceC44416KwK, mapA12);
        }
        if (!mapA12.containsKey(obj)) {
            mapA12.put(obj, interfaceC44416KwK2);
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("The event ");
        sbA0k.append(obj);
        sbA0k.append(" was already added to the state ");
        throw new C79303mM(AnonymousClass001.A0b(this.A00, sbA0k));
    }

    public final void A01(Object obj) throws C79303mM {
        if (A02(obj)) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Cannot transition from state ");
        sbA0k.append(this.A00);
        throw new C79303mM(AnonymousClass001.A0Z(obj, " with event ", sbA0k));
    }

    public final boolean A02(Object obj) {
        InterfaceC44416KwK interfaceC44416KwK;
        Map mapA12 = C18N.A12(this.A00, this.A01);
        if (mapA12 == null || (interfaceC44416KwK = (InterfaceC44416KwK) mapA12.get(obj)) == null) {
            return false;
        }
        InterfaceC44416KwK interfaceC44416KwK2 = this.A00;
        this.A02 = interfaceC44416KwK2;
        this.A00 = interfaceC44416KwK;
        if (interfaceC44416KwK2 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC44416KwK2.CbU();
        this.A00.CbY();
        return true;
    }
}
