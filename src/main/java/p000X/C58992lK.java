package p000X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import redex.C$StoreFenceHelper;

/* renamed from: X.2lK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58992lK implements InterfaceC76103eV {
    public final Map A00 = new ConcurrentHashMap();
    public final LinkedBlockingQueue A01 = new LinkedBlockingQueue();

    @Override // p000X.InterfaceC76103eV
    public synchronized InterfaceC75513dB Ax2(String str) {
        C74373b0 c74373b0;
        Map map = this.A00;
        c74373b0 = (C74373b0) map.get(str);
        if (c74373b0 == null) {
            LinkedBlockingQueue linkedBlockingQueue = this.A01;
            c74373b0 = new C74373b0();
            c74373b0.A00 = str;
            c74373b0.A01 = linkedBlockingQueue;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(str, c74373b0);
        }
        return c74373b0;
    }
}
