package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class AND implements InterfaceC165467o1 {
    public InterfaceC21901AcL A00;
    public Map A01;

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93754aD.A1K(c44101wk, c1gb);
        Map map = this.A01;
        if (map.isEmpty()) {
            return c1gb;
        }
        C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, c44101wk);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c2goA0e.A20((AnonymousClass277) entryA13.getKey(), ((InterfaceC22037AeZ) entryA13.getValue()).Cs9(C18N.A0F(c44101wk.A0C)));
        }
        return c2goA0e.A2N();
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
