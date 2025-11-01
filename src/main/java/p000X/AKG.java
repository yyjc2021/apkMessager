package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AKG implements InterfaceC30531Og {
    public final C273418w A00;
    public final Context A01;
    public final C19p A02;

    @NeverInline
    public AKG(Context context) {
        this.A01 = context;
        C19p c19pA0L = AbstractC165627oS.A0L();
        this.A02 = c19pA0L;
        this.A00 = AbstractC29061Hl.A02(c19pA0L.A02(), 69324);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            throw C18P.A0c(str);
        }
        C1926696p c1926696p = (C1926696p) C273418w.A0D(this.A00);
        if (c1926696p.A00.isEmpty()) {
            return;
        }
        Map map = c1926696p.A00;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(map.size()));
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == C9YH.A02) {
                value = C9YH.A03;
            }
            linkedHashMap.put(key, value);
        }
        c1926696p.A00 = linkedHashMap;
        C197479Rv c197479Rv = new C197479Rv();
        c197479Rv.A00 = linkedHashMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1926696p.A06(c197479Rv);
        c1926696p.A03();
    }
}
