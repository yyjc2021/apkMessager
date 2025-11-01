package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.9gH */
/* loaded from: classes5.dex */
public final class C201049gH {
    public C61Y A00;
    public C5O2 A01;

    public final void A00(InterfaceC164647mX interfaceC164647mX, Integer num) {
        C24750yX.A0I(interfaceC164647mX, num);
        C6CX c6cx = (C6CX) this.A01.A02.get();
        if (c6cx == null) {
            c6cx = C6CX.A01;
        }
        Map map = c6cx.A00;
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        String str = abstractC187088rA.A08;
        C6Ed c6Ed = (C6Ed) map.get(str);
        if (c6Ed == null) {
            c6Ed = new C6Ed(str, C0RG.A00, abstractC187088rA.A0A);
        }
        C6Ed c6Ed2 = new C6Ed(c6Ed.A01, num, c6Ed.A02);
        LinkedHashMap linkedHashMapA0x = AbstractC165637oT.A0x(map);
        if (str != null) {
            linkedHashMapA0x.put(str, c6Ed2);
        }
        this.A00.A00(new C6CX(C05A.A0A(linkedHashMapA0x)));
    }
}
