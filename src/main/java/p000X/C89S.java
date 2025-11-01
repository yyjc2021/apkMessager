package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.89S, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C89S {
    public C89D A00;
    public final Set A01;
    public final InterfaceC21896AcG A02;
    public final /* synthetic */ C89C A03;

    public C89S(InterfaceC21896AcG interfaceC21896AcG, C89C c89c, Set set) {
        this.A03 = c89c;
        this.A01 = set;
        this.A02 = interfaceC21896AcG;
        C89D c89d = c89c.A00;
        C186588qH c186588qH = new C186588qH(this, 7);
        Map map = c89d.A00;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            if (AnonymousClass001.A1U(c186588qH.invoke(entryA13.getKey()))) {
                AbstractC93754aD.A1P(linkedHashMap, entryA13);
            }
        }
        this.A00 = new C89D(linkedHashMap);
    }
}
