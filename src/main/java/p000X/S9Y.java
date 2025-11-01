package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class S9Y extends AbstractC59568Tsb {
    public Map A00;

    public boolean A8D() {
        try {
            Iterator itA0u = C18O.A0u(this.A00);
            while (itA0u.hasNext()) {
                try {
                    if (!((InterfaceC60211UDq) itA0u.next()).A8D()) {
                        return false;
                    }
                } catch (C56839SYc unused) {
                    return false;
                }
            }
            return true;
        } finally {
            clear();
        }
    }

    @Override // p000X.AbstractC59568Tsb, p000X.InterfaceC60211UDq, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Map map = this.A00;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            ((InterfaceC60211UDq) itA0u.next()).close();
        }
        map.clear();
        super.close();
    }
}
