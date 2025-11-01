package p000X;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.OAt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50055OAt implements Runnable {
    public static final String __redex_internal_original_name = "VoltronManager$downloadVoltronModulesForEffect$1";
    public final /* synthetic */ C48134MuM A00;
    public final /* synthetic */ List A01;

    public RunnableC50055OAt(C48134MuM c48134MuM, List list) {
        this.A00 = c48134MuM;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48134MuM c48134MuM = this.A00;
        List list = this.A01;
        MS1 ms1 = c48134MuM.A02;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator itA0u = C18O.A0u(ms1.A02);
        while (itA0u.hasNext()) {
            hashSetA0x.addAll((Collection) itA0u.next());
        }
        LinkedList linkedList = new LinkedList(hashSetA0x);
        linkedList.removeAll(list);
        if (linkedList.isEmpty()) {
            return;
        }
        C2pS c2pS = new C2pS((C60842pM) C273418w.A0D(c48134MuM.A03.A00), EnumC60882pR.A08);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            c2pS.A01(AnonymousClass001.A0h(it));
        }
        c2pS.A00();
    }
}
