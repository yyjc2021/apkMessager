package p000X;

import android.util.Pair;
import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableEntry;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: X.19z */
/* loaded from: classes2.dex */
public final class C275519z extends C3K3 {
    public C19o A00;
    public PriorityQueue A01;
    public boolean A02;
    public boolean A03;
    public final int A05;
    public final C3K3 A06;
    public final C274219h A07;
    public final C1AJ A08;
    public final C19e A09;
    public final String A0A;
    public boolean A04 = true;
    public volatile C1AC A0B = C1AC.RUNNING;

    public C275519z(C3K3 c3k3, C19e c19e, String str, int i, int i2) {
        this.A09 = c19e;
        this.A06 = c3k3;
        this.A07 = new C274219h(i);
        this.A0A = str;
        this.A08 = new C1AJ(i);
        this.A05 = i2;
        if (i2 == 0 || i == Integer.MAX_VALUE) {
            this.A03 = true;
        }
    }

    public static void A00(C275519z c275519z, Predicate predicate, List list) {
        int iA02 = c275519z.A02(predicate, list);
        if (iA02 > 0) {
            C19e c19e = c275519z.A09;
            int i = c19e.A00;
            Preconditions.checkState(C18O.A1U(i, iA02));
            c19e.A00 = i - iA02;
            c275519z.A05();
        }
        C3K3.A01(predicate, c275519z.A09.A05, list);
    }

    @Override // p000X.C3K3
    public void A04() {
        if (this.A04) {
            this.A04 = false;
            C3K3 c3k3 = this.A06;
            List list = c3k3.A00;
            if (list == null) {
                c3k3.A00 = new ArrayList();
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Reference) it.next()).get() == null) {
                        it.remove();
                    }
                }
            }
            c3k3.A00.add(new WeakReference(this));
            c3k3.A04();
        }
    }

    @Override // p000X.C3K3
    public void A05() {
        C1AQ c1aq;
        if (this.A01 != null) {
            while (true) {
                C274219h c274219h = this.A07;
                if (c274219h.A00 >= c274219h.A01 || (c1aq = (C1AQ) this.A01.poll()) == null) {
                    break;
                }
                c274219h.A00();
                this.A08.A00(c1aq);
                this.A06.A07(c1aq);
            }
        }
        this.A06.A05();
    }

    @Override // p000X.C3K3
    public void A06(C1AQ c1aq) {
        if (this.A0B.compareTo(C1AC.SHUTTING_DOWN) >= 0) {
            throw new RejectedExecutionException(StringFormatUtil.formatStrLocaleSafe("Task %s rejected because %s is no longer running (%s).", c1aq.CtG(), c1aq.ASg().A0A, this.A0B));
        }
        if (!this.A03) {
            PriorityQueue priorityQueue = this.A01;
            int size = priorityQueue != null ? priorityQueue.size() : 0;
            C1AJ c1aj = this.A08;
            if (size + c1aj.A00 >= this.A05) {
                this.A03 = true;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(this);
                A0A(arrayListA0t);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                Iterator itA12 = AnonymousClass001.A12(this.A09.A03);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    ArrayList arrayList = arrayListA0t3;
                    if (arrayListA0t.contains(((C1AQ) entryA13.getKey()).ASg())) {
                        arrayList = arrayListA0t2;
                    }
                    arrayList.add(new ImmutableEntry(((C1AQ) entryA13.getKey()).CtF(), entryA13.getValue()));
                }
                Pair pairCreate = Pair.create(arrayListA0t2, arrayListA0t3);
                String str = this.A0A;
                int i = this.A07.A01;
                List list = (List) pairCreate.first;
                int i2 = c1aj.A00;
                PriorityQueue priorityQueue2 = this.A01;
                ArrayList arrayListA0u = AnonymousClass001.A0u(i2 + (priorityQueue2 != null ? priorityQueue2.size() : 0));
                PriorityQueue priorityQueue3 = c1aj.A01;
                Preconditions.checkNotNull(priorityQueue3);
                Iterator it = Collections.unmodifiableCollection(priorityQueue3).iterator();
                while (it.hasNext()) {
                    arrayListA0u.add(((C1AQ) it.next()).CtF());
                }
                PriorityQueue priorityQueue4 = this.A01;
                if (priorityQueue4 != null) {
                    Iterator it2 = priorityQueue4.iterator();
                    while (it2.hasNext()) {
                        arrayListA0u.add(((C1AQ) it2.next()).CtF());
                    }
                }
                C117015ee.A00("Combined Thread Pool Full", null, AbstractC125115ug.A01(str, arrayListA0u, list, (List) pairCreate.second, i));
            }
        }
        this.A06.A06(c1aq);
    }

    @Override // p000X.C3K3
    public void A07(C1AQ c1aq) {
        C274219h c274219h = this.A07;
        if (c274219h.A00 < c274219h.A01) {
            c274219h.A00();
            PriorityQueue priorityQueue = this.A01;
            if (priorityQueue != null && !priorityQueue.isEmpty()) {
                this.A01.offer(c1aq);
                c1aq = (C1AQ) this.A01.poll();
            }
            this.A08.A00(c1aq);
            this.A06.A07(c1aq);
            return;
        }
        C1AJ c1aj = this.A08;
        PriorityQueue priorityQueue2 = c1aj.A01;
        if (priorityQueue2 == null) {
            throw AnonymousClass001.A0P("Peek should not be called");
        }
        C1AQ c1aq2 = (C1AQ) priorityQueue2.peek();
        if (c1aq2 != null && C19g.A00(c1aq, c1aq2) < 0) {
            Preconditions.checkState(A0C(c1aq2));
            c1aj.A00(c1aq);
            c274219h.A00();
            this.A06.A07(c1aq);
            c1aq = c1aq2;
        }
        PriorityQueue priorityQueue3 = this.A01;
        if (priorityQueue3 == null) {
            priorityQueue3 = new PriorityQueue(16, C19g.A00);
            this.A01 = priorityQueue3;
        }
        priorityQueue3.offer(c1aq);
    }

    @Override // p000X.C3K3
    public void A08(C1AQ c1aq) {
        C274219h c274219h = this.A07;
        int i = c274219h.A00;
        if (i >= 1) {
            c274219h.A00 = i - 1;
            this.A06.A08(c1aq);
            if (this.A00 == null) {
                return;
            }
            int i2 = c274219h.A00 - this.A08.A00;
            if (i2 >= 0) {
                if (i2 > 0 || A03(new C110425Fp(this, this)) != null) {
                    return;
                }
                this.A0B = C1AC.TERMINATED;
                this.A00.A02();
                return;
            }
        }
        Preconditions.checkState(false);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C3K3
    public void A09(C1AQ c1aq) {
        this.A08.A01(c1aq);
        this.A06.A09(c1aq);
    }

    @Override // p000X.C3K3
    public boolean A0B() {
        if (this.A0B.compareTo(C1AC.SHUTTING_DOWN) >= 0) {
            return true;
        }
        return this.A06.A0B();
    }

    public ArrayList A0D() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        arrayListA0t2.add(this);
        A0A(arrayListA0t2);
        Iterator it = arrayListA0t2.iterator();
        while (it.hasNext()) {
            C275519z c275519z = (C275519z) it.next();
            A00(c275519z, new C110425Fp(c275519z, c275519z), arrayListA0t);
        }
        return arrayListA0t;
    }

    public void A0E(C274819n c274819n) {
        C1AC c1ac = this.A0B;
        C1AC c1ac2 = C1AC.SHUTTING_DOWN;
        if (c1ac.compareTo(c1ac2) < 0) {
            c1ac = c1ac2;
        }
        this.A0B = c1ac;
        if (this.A00 == null) {
            this.A00 = new C19o(c274819n);
        }
        int i = this.A07.A00 - this.A08.A00;
        if (i < 0) {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
        if (i > 0 || A03(new C110425Fp(this, this)) != null) {
            return;
        }
        this.A0B = C1AC.TERMINATED;
        this.A00.A02();
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("mName:", this.A0A);
        int i = this.A07.A00;
        C1AJ c1aj = this.A08;
        int i2 = i - c1aj.A00;
        if (i2 < 0) {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
        stringHelper.add("active", i2);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(this);
        A0A(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        int size = 0;
        while (it.hasNext()) {
            PriorityQueue priorityQueue = ((C275519z) it.next()).A01;
            size += priorityQueue != null ? priorityQueue.size() : 0;
        }
        stringHelper.add("pending", size + c1aj.A00);
        PriorityQueue priorityQueue2 = this.A01;
        stringHelper.add("exclusive", priorityQueue2 == null ? "(null)" : Integer.valueOf(priorityQueue2.size()));
        stringHelper.add("delayed", "(null)");
        stringHelper.add("parentPend", c1aj.A00);
        return stringHelper.toString();
    }
}
