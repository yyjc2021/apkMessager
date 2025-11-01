package p000X;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public final class TsG implements Closeable {
    public final AtomicBoolean A00 = AbstractC93744aC.A10();
    public final /* synthetic */ C57334SlY A01;
    public final /* synthetic */ String A02;

    public TsG(C57334SlY c57334SlY, String str) {
        this.A01 = c57334SlY;
        this.A02 = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.A00.compareAndSet(false, true)) {
            C57334SlY c57334SlY = this.A01;
            String str = this.A02;
            synchronized (c57334SlY) {
                Map map = c57334SlY.A02;
                if (map.containsKey(str)) {
                    int iA02 = AnonymousClass001.A02(map.get(str));
                    if (iA02 == 1) {
                        map.remove(str);
                        c57334SlY.A01.remove(str);
                        HashMap map2 = c57334SlY.A00.A03;
                        synchronized (map2) {
                            map2.clear();
                        }
                    } else {
                        C18N.A1N(str, map, iA02 - 1);
                    }
                } else {
                    C18960nH.A04(C57334SlY.class, "Decreasing session count of a closed session");
                }
            }
        }
    }

    public void finalize() {
        int iA03 = C0DX.A03(-210839563);
        if (!this.A00.get()) {
            close();
        }
        C0DX.A09(278638475, iA03);
    }
}
