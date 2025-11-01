package p000X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2Tk */
/* loaded from: classes2.dex */
public final class C52302Tk {
    public Map A00 = new HashMap();

    public synchronized C2CF A00(InterfaceC90034Hy interfaceC90034Hy) {
        Map map = this.A00;
        C2CF c2cfA01 = (C2CF) map.get(interfaceC90034Hy);
        if (c2cfA01 != null) {
            synchronized (c2cfA01) {
                if (!c2cfA01.A09()) {
                    map.remove(interfaceC90034Hy);
                    AbstractC17300kB.A04(C52302Tk.class, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(c2cfA01)), interfaceC90034Hy.BMF(), Integer.valueOf(System.identityHashCode(interfaceC90034Hy)));
                    return null;
                }
                c2cfA01 = C2CF.A01(c2cfA01);
            }
        }
        return c2cfA01;
    }

    public void A01() {
        ArrayList arrayListA0v;
        synchronized (this) {
            Map map = this.A00;
            arrayListA0v = AnonymousClass001.A0v(map.values());
            map.clear();
        }
        for (int i = 0; i < arrayListA0v.size(); i++) {
            C2CF c2cf = (C2CF) arrayListA0v.get(i);
            if (c2cf != null) {
                c2cf.close();
            }
        }
    }

    public void A02(InterfaceC90034Hy interfaceC90034Hy) {
        C2CF c2cf;
        C0CO.A02(interfaceC90034Hy);
        synchronized (this) {
            c2cf = (C2CF) this.A00.remove(interfaceC90034Hy);
        }
        if (c2cf != null) {
            try {
                c2cf.A09();
            } finally {
                c2cf.close();
            }
        }
    }

    public synchronized void A03(InterfaceC90034Hy interfaceC90034Hy, C2CF c2cf) {
        C0CO.A01(Boolean.valueOf(c2cf.A09()));
        Map map = this.A00;
        C2CF c2cf2 = (C2CF) map.put(interfaceC90034Hy, C2CF.A01(c2cf));
        if (c2cf2 != null) {
            c2cf2.close();
        }
        map.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x004c A[Catch: all -> 0x0069, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:45:0x0004, B:49:0x000d, B:51:0x001e, B:57:0x003b, B:69:0x0068, B:68:0x005f, B:63:0x004c, B:66:0x0057, B:54:0x002e, B:56:0x0038), top: B:75:0x0002, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A04(InterfaceC90034Hy interfaceC90034Hy, C2CF c2cf) {
        if (c2cf == null) {
            C0CO.A02(c2cf);
            throw C0RU.createAndThrow();
        }
        C0CO.A01(Boolean.valueOf(c2cf.A09()));
        Map map = this.A00;
        C2CF c2cf2 = (C2CF) map.get(interfaceC90034Hy);
        if (c2cf2 != null) {
            C2D2 c2d2A02 = C2D2.A02(c2cf2.A0C);
            C2D2 c2d2A022 = C2D2.A02(c2cf.A0C);
            if (c2d2A02 == null || c2d2A022 == null) {
                C2D2.A04(c2d2A022);
                C2D2.A04(c2d2A02);
                c2cf2.close();
            } else {
                try {
                    if (c2d2A02.A09() == c2d2A022.A09()) {
                        map.remove(interfaceC90034Hy);
                        c2d2A022.close();
                        c2d2A02.close();
                        c2cf2.close();
                        try {
                            map.size();
                        } catch (Throwable th) {
                        }
                    }
                } catch (Throwable th2) {
                    c2d2A022.close();
                    c2d2A02.close();
                    c2cf2.close();
                    throw th2;
                }
            }
        }
    }
}
