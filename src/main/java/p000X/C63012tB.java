package p000X;

import java.util.Iterator;
import java.util.Map;

@Deprecated
/* renamed from: X.2tB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C63012tB extends C0ym {
    public C63012tB(Iterator it) {
        Map.Entry entry;
        C0SJ c0sj;
        C24750yX.A0G(it, 1);
        ((C0ym) this).A01 = new C0SJ(0);
        do {
            if (it.hasNext()) {
                entry = (Map.Entry) it.next();
                c0sj = ((C0ym) this).A01;
                if (c0sj != null) {
                }
            } else {
                C0SJ c0sj2 = ((C0ym) this).A01;
                if (c0sj2 != null) {
                    if (c0sj2.isEmpty()) {
                        throw AnonymousClass001.A0L("Must include an entry for at least one action");
                    }
                    return;
                }
            }
            C24750yX.A0O("actionMap");
            throw C0RU.createAndThrow();
        } while (c0sj.put(entry.getKey(), entry.getValue()) == null);
        throw C18O.A0S("action ", AnonymousClass001.A0j(entry), " found more than once in action map");
    }

    public C63012tB(InterfaceC09450Kv interfaceC09450Kv, String str) {
        C24750yX.A0G(interfaceC09450Kv, 2);
        C0SJ c0sj = new C0SJ(1);
        ((C0ym) this).A01 = c0sj;
        c0sj.put(str, interfaceC09450Kv);
    }

    public C63012tB(InterfaceC09450Kv interfaceC09450Kv, InterfaceC09450Kv interfaceC09450Kv2, String str, String str2) {
        C0SJ c0sj = new C0SJ(2);
        ((C0ym) this).A01 = c0sj;
        c0sj.put(str, interfaceC09450Kv);
        C0SJ c0sj2 = ((C0ym) this).A01;
        if (c0sj2 == null) {
            C24750yX.A0O("actionMap");
            throw C0RU.createAndThrow();
        }
        c0sj2.put(str2, interfaceC09450Kv2);
    }
}
