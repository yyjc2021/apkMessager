package p000X;

import java.util.Map;

/* renamed from: X.RvQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC56076RvQ {
    static long A00(InterfaceC56076RvQ interfaceC56076RvQ, long j) {
        C24750yX.A0G(interfaceC56076RvQ, 0);
        return interfaceC56076RvQ.now() - j;
    }

    void logEvent(String str, Map map);

    long now();
}
