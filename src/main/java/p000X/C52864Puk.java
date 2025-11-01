package p000X;

import android.util.LruCache;
import java.util.HashMap;

/* renamed from: X.Puk */
/* loaded from: classes10.dex */
public final class C52864Puk {
    public int A00;
    public int A01;
    public LruCache A02;
    public HashMap A03;

    public final synchronized InterfaceC56106Rw6 A00(C51725OzN c51725OzN) {
        InterfaceC56106Rw6 interfaceC56106Rw6;
        LruCache lruCache;
        interfaceC56106Rw6 = (InterfaceC56106Rw6) this.A02.get(c51725OzN);
        if (interfaceC56106Rw6 != null && (lruCache = (LruCache) this.A03.get(c51725OzN.A02)) != null) {
            lruCache.get(c51725OzN);
        }
        return interfaceC56106Rw6;
    }

    public final synchronized void A01(InterfaceC56106Rw6 interfaceC56106Rw6, C51725OzN c51725OzN) {
        HashMap map = this.A03;
        String str = c51725OzN.A02;
        LruCache c51370Orq = (LruCache) map.get(str);
        if (c51370Orq == null) {
            c51370Orq = new C51370Orq(this, this.A00, 1);
            if (str != null) {
                map.put(str, c51370Orq);
            }
        }
        c51370Orq.put(c51725OzN, interfaceC56106Rw6);
        this.A02.put(c51725OzN, interfaceC56106Rw6);
    }

    public final synchronized void A02(C51725OzN c51725OzN) {
        if (((InterfaceC56106Rw6) this.A02.remove(c51725OzN)) != null) {
            Object obj = this.A03.get(c51725OzN.A02);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            LruCache lruCache = (LruCache) obj;
            if (lruCache != null) {
                lruCache.remove(c51725OzN);
            }
        }
    }
}
