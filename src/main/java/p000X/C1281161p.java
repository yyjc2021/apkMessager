package p000X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.61p */
/* loaded from: classes4.dex */
public final class C1281161p implements HOW {
    public final InterfaceC165477o2 A00;
    public final AnonymousClass289 A04;
    public final CopyOnWriteArraySet A01 = new CopyOnWriteArraySet();
    public final AtomicReference A03 = new AtomicReference();
    public final AtomicBoolean A02 = new AtomicBoolean(false);

    public C1281161p(C5OI c5oi, InterfaceC165477o2 interfaceC165477o2) {
        this.A00 = interfaceC165477o2;
        this.A01.add(c5oi);
        this.A04 = interfaceC165477o2.Auy();
    }

    @Override // p000X.HOW
    public void CHP(Object obj) {
        boolean z;
        this.A03.set(obj);
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            C5OI c5oi = (C5OI) it.next();
            synchronized (c5oi) {
                z = c5oi.A01;
            }
            if (!z) {
                C5OI.A00(c5oi);
            }
        }
    }
}
