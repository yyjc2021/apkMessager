package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.QIk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53461QIk {
    public long A00;
    public final InterfaceC56076RvQ A01;
    public final Map A02;

    public C53461QIk(InterfaceC56076RvQ interfaceC56076RvQ, Map map, long j) {
        C24750yX.A0G(interfaceC56076RvQ, 3);
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A02 = mapA0w;
        if (map != null) {
            mapA0w.putAll(map);
        }
        if (j != -1) {
            String strValueOf = String.valueOf(j);
            mapA0w.put("file_size", strValueOf);
            mapA0w.put(AbstractC93724aA.A00(209), strValueOf);
        }
        this.A01 = interfaceC56076RvQ;
    }
}
