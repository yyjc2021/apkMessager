package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.81z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1721681z implements InterfaceC30531Og {
    public final C273418w A00;
    public final ThreadKey A01;
    public final C19p A02;

    @NeverInline
    public C1721681z(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A01 = threadKey;
        C19p c19p = (C19p) C272118f.A01(66011);
        this.A02 = c19p;
        this.A00 = AbstractC29061Hl.A02(c19p.A02(), 68560);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            throw C18P.A0c(str);
        }
        C5O2 c5o2Aid = ((C1280361h) this.A00.A00.get()).Aid(this.A01);
        C6CX c6cx = (C6CX) c5o2Aid.A02.get();
        if (c6cx != null) {
            Map map = c6cx.A00;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(map.size()));
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entry = (Map.Entry) itA12.next();
                Object key = entry.getKey();
                C6Ed c6Ed = (C6Ed) entry.getValue();
                if (c6Ed.A00 == C0RG.A0Y) {
                    Integer num = C0RG.A00;
                    String str2 = c6Ed.A01;
                    String str3 = c6Ed.A02;
                    C24750yX.A0G(num, 2);
                    c6Ed = new C6Ed(str2, num, str3);
                }
                linkedHashMap.put(key, c6Ed);
            }
            c5o2Aid.A01.A00(new C6CX(linkedHashMap));
        }
    }
}
