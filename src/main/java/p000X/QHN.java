package p000X;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QHN {
    public final InterfaceC56076RvQ A00;
    public final HashMap A01;

    public QHN(InterfaceC56076RvQ interfaceC56076RvQ, String str, Map map) {
        C24750yX.A0G(str, 2);
        this.A00 = interfaceC56076RvQ;
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A01 = mapA0w;
        mapA0w.put("waterfall_id", str);
        if (map != null) {
            mapA0w.putAll(map);
        }
    }
}
