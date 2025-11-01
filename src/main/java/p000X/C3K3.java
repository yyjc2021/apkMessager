package p000X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.lang.ref.Reference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* renamed from: X.3K3 */
/* loaded from: classes2.dex */
public abstract class C3K3 {
    public List A00;

    public static int A01(Predicate predicate, Collection collection, List list) {
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (predicate.apply(next)) {
                i++;
                list.add(next);
                it.remove();
            }
        }
        return i;
    }

    public int A02(Predicate predicate, List list) {
        if (this instanceof C19e) {
            return A01(predicate, ((C19e) this).A04, list);
        }
        C275519z c275519z = (C275519z) this;
        PriorityQueue priorityQueue = c275519z.A01;
        int iA01 = priorityQueue != null ? A01(predicate, priorityQueue, list) : 0;
        int size = list.size();
        int iA02 = c275519z.A06.A02(predicate, list);
        for (int i = size; i < size + iA02; i++) {
            c275519z.A08.A01((C1AQ) list.get(i));
        }
        C274219h c274219h = c275519z.A07;
        int i2 = c274219h.A00;
        Preconditions.checkState(C18O.A1U(i2, iA02));
        c274219h.A00 = i2 - iA02;
        return iA02 + iA01;
    }

    public C1AQ A03(Predicate predicate) {
        C1AQ c1aq;
        if (this instanceof C19e) {
            C19e c19e = (C19e) this;
            C1AQ c1aq2 = (C1AQ) AbstractC53412Zr.A04(predicate, c19e.A04);
            return c1aq2 == null ? (C1AQ) AbstractC53412Zr.A04(predicate, c19e.A05) : c1aq2;
        }
        C275519z c275519z = (C275519z) this;
        PriorityQueue priorityQueue = c275519z.A01;
        return (priorityQueue == null || (c1aq = (C1AQ) AbstractC53412Zr.A04(predicate, priorityQueue)) == null) ? c275519z.A06.A03(predicate) : c1aq;
    }

    public abstract void A04();

    public abstract void A05();

    public abstract void A06(C1AQ c1aq);

    public abstract void A07(C1AQ c1aq);

    public abstract void A08(C1AQ c1aq);

    public abstract void A09(C1AQ c1aq);

    public void A0A(List list) {
        List list2 = this.A00;
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                C3K3 c3k3 = (C3K3) ((Reference) it.next()).get();
                if (c3k3 == null) {
                    it.remove();
                } else {
                    list.add(c3k3);
                    c3k3.A0A(list);
                }
            }
        }
    }

    public abstract boolean A0B();

    public boolean A0C(C1AQ c1aq) {
        if (!(this instanceof C275519z)) {
            return AnonymousClass001.A1N(((C19e) this).A04.remove(c1aq) ? 1 : 0);
        }
        C275519z c275519z = (C275519z) this;
        PriorityQueue priorityQueue = c275519z.A01;
        if (priorityQueue != null && priorityQueue.remove(c1aq)) {
            return true;
        }
        if (!c275519z.A06.A0C(c1aq)) {
            return false;
        }
        c275519z.A08.A01(c1aq);
        C274219h c274219h = c275519z.A07;
        int i = c274219h.A00;
        if (i >= 1) {
            c274219h.A00 = i - 1;
            return true;
        }
        Preconditions.checkState(false);
        throw C0RU.createAndThrow();
    }
}
