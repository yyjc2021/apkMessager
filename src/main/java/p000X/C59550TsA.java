package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.TsA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59550TsA implements InterfaceC60122U8z, UA2 {
    public List A00;
    public volatile boolean A01;

    @Override // p000X.UA2
    public boolean A56(InterfaceC60122U8z interfaceC60122U8z) {
        if (!this.A01) {
            synchronized (this) {
                if (!this.A01) {
                    List linkedList = this.A00;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.A00 = linkedList;
                    }
                    linkedList.add(interfaceC60122U8z);
                    return true;
                }
            }
        }
        interfaceC60122U8z.dispose();
        return false;
    }

    @Override // p000X.UA2
    public boolean ANW(InterfaceC60122U8z interfaceC60122U8z) {
        List list;
        if (this.A01) {
            return false;
        }
        synchronized (this) {
            return (this.A01 || (list = this.A00) == null || !list.remove(interfaceC60122U8z)) ? false : true;
        }
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() throws Throwable {
        if (this.A01) {
            return;
        }
        synchronized (this) {
            try {
            } catch (Throwable th) {
                th = th;
            }
            if (this.A01) {
                return;
            }
            this.A01 = true;
            List list = this.A00;
            this.A00 = null;
            if (list != null) {
                Iterator it = list.iterator();
                ArrayList arrayListA0t = null;
                while (it.hasNext()) {
                    try {
                        ((InterfaceC60122U8z) it.next()).dispose();
                    } catch (Throwable th2) {
                        AbstractC47457MiR.A00(th2);
                        if (arrayListA0t == null) {
                            arrayListA0t = AnonymousClass001.A0t();
                        }
                        arrayListA0t.add(th2);
                    }
                }
                if (arrayListA0t != null) {
                    if (arrayListA0t.size() != 1) {
                        throw new OKR(arrayListA0t);
                    }
                    th = (Throwable) arrayListA0t.get(0);
                    Throwable th3 = TKI.A00;
                    if (!(th instanceof Error)) {
                        if (!(th instanceof RuntimeException)) {
                            throw new RuntimeException(th);
                        }
                        throw th;
                    }
                    throw th;
                }
            }
        }
    }
}
