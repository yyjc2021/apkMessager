package p000X;

import android.os.Bundle;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes9.dex */
public final class N2G {
    public C0M4 A00;
    public LinkedList A01;
    public Map A02;
    public ConcurrentLinkedQueue A03;

    private C1EZ A00(C1ER c1er) {
        C1EZ c1ezA0E = AbstractC44810L6p.A0E(c1er);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.A03;
        long jA0D = C18P.A0D(this.A00);
        String str = c1er.A0N;
        C46930MWu c46930MWu = new C46930MWu();
        c46930MWu.A00 = jA0D;
        c46930MWu.A01 = str;
        concurrentLinkedQueue.offer(c46930MWu);
        c1ezA0E.addListener(new RunnableC50073OBl(c1er, this), C1E5.A01);
        return c1ezA0E;
    }

    public synchronized C47g A01(C1ER c1er) {
        C47g c47gA00;
        LinkedList linkedList = this.A01;
        if (linkedList.isEmpty()) {
            linkedList.add(c1er);
            c47gA00 = A00(c1er);
        } else {
            c47gA00 = new C45217La1();
            linkedList.add(c1er);
            this.A02.put(c1er, c47gA00);
        }
        return c47gA00;
    }

    public synchronized void A02(Bundle bundle) {
        LinkedList linkedList = this.A01;
        if (!linkedList.isEmpty()) {
            C1ER c1er = (C1ER) linkedList.peek();
            C24750yX.A0G(bundle, 0);
            String strA00 = AbstractC93724aA.A00(436);
            if (bundle.getLong(strA00) == new Bundle(c1er.A0D).getLong(strA00)) {
                LinkedList linkedList2 = this.A01;
                if (!linkedList2.isEmpty()) {
                    C1ER c1er2 = (C1ER) linkedList2.pop();
                    Map map = this.A02;
                    map.remove(c1er2);
                    if (!linkedList2.isEmpty()) {
                        C1ER c1er3 = (C1ER) linkedList2.peek();
                        ((C45217La1) map.get(c1er3)).A02(A00(c1er3));
                    }
                }
            }
        }
    }
}
