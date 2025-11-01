package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1Zd, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1Zd implements C4KH {
    public static AtomicReference A00 = new AtomicReference();

    @Override // p000X.C4KH
    public void Bqz(boolean z) {
        synchronized (C32301Zf.A09) {
            Iterator it = new ArrayList(C32301Zf.A0A.values()).iterator();
            while (it.hasNext()) {
                C32301Zf c32301Zf = (C32301Zf) it.next();
                if (c32301Zf.A07.get()) {
                    Iterator it2 = c32301Zf.A05.iterator();
                    if (it2.hasNext()) {
                        it2.next();
                        throw AnonymousClass001.A0R("onBackgroundStateChanged");
                    }
                }
            }
        }
    }
}
