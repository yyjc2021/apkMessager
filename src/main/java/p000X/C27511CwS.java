package p000X;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.CwS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27511CwS {
    public CQ9 A00;
    public ConcurrentHashMap A01;

    public C27511CwS() {
        C25862CHi c25862CHi = C25862CHi.A00;
        C24750yX.A0G(c25862CHi, 1);
        this.A00 = c25862CHi;
        this.A01 = new ConcurrentHashMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00() {
        ConcurrentHashMap concurrentHashMap = this.A01;
        Iterator it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC880948m) C18N.A0o(it)).ADv(null);
        }
        concurrentHashMap.clear();
    }
}
