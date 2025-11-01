package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;

/* renamed from: X.P5f, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51826P5f extends C7TT {
    public int A00;
    public final C116395db A02;
    public final Map A03 = new HashMap(0, 0.75f);
    public final PriorityQueue A01 = new PriorityQueue();

    public C51826P5f(C116395db c116395db, int i) {
        this.A00 = i;
        this.A02 = c116395db;
    }

    private RKI A00(Long l) {
        PriorityQueue priorityQueue = this.A01;
        if (!priorityQueue.isEmpty() && !this.A03.isEmpty()) {
            Iterator it = priorityQueue.iterator();
            while (it.hasNext()) {
                RKI rki = (RKI) it.next();
                if (rki.A02.equals(l)) {
                    return rki;
                }
            }
        }
        return null;
    }

    private void A01() {
        Map map = this.A03;
        int size = map.size();
        PriorityQueue priorityQueue = this.A01;
        if (size != priorityQueue.size()) {
            priorityQueue.clear();
            this.A02.A02("reset priority", -1L);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                priorityQueue.add(new RKI(EnumC132056Jj.IN_PLAY, (Long) AbstractC50864Ofz.A0x(itA12)));
            }
        }
    }

    public static void A02(EnumC132056Jj enumC132056Jj, C118845ii c118845ii, C116395db c116395db, String str, boolean z) {
        c118845ii.A0m(z);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("removed player priority: ");
        Object obj = enumC132056Jj;
        if (enumC132056Jj == null) {
            obj = StrictModeDI.empty;
        }
        sbA0k.append(obj);
        sbA0k.append(" evicted: ");
        sbA0k.append(z);
        c116395db.A02(C18P.A0n(" reason: ", str, sbA0k), c118845ii.A0y);
    }

    @Override // p000X.C7TT
    public synchronized int A03() {
        return this.A00;
    }

    @Override // p000X.C7TT
    public synchronized int A04() {
        return this.A03.size();
    }

    @Override // p000X.C7TT
    public C118845ii A05(Long l) {
        synchronized (this) {
            C118845ii c118845ii = (C118845ii) this.A03.get(l);
            if (c118845ii == null) {
                return null;
            }
            RKI rkiA00 = A00(l);
            if (rkiA00 != null) {
                PriorityQueue priorityQueue = this.A01;
                priorityQueue.remove(rkiA00);
                priorityQueue.add(new RKI(rkiA00.A01, l));
            }
            return c118845ii;
        }
    }

    @Override // p000X.C7TT
    public synchronized Map A06() {
        return AbstractC50863Ofy.A12(this.A03);
    }

    @Override // p000X.C7TT
    public void A07() {
        A09(0);
    }

    @Override // p000X.C7TT
    public void A08(int i) {
        synchronized (this) {
            if (this.A00 <= 0) {
                this.A02.A02(AbstractC10760Rg.A0V("Pool resize with maxSize: ", i), -1L);
            }
            this.A00 = i;
        }
        A09(i);
    }

    @Override // p000X.C7TT
    public void A09(int i) {
        RKI rki;
        C118845ii c118845ii;
        if (i < 0) {
            this.A02.A02(AbstractC10760Rg.A0V("Pool trimToSize with invalid maxSize: ", i), -1L);
            return;
        }
        while (true) {
            synchronized (this) {
                Map map = this.A03;
                if (!map.isEmpty()) {
                    if (map.size() <= i) {
                        break;
                    }
                    PriorityQueue priorityQueue = this.A01;
                    rki = (RKI) priorityQueue.peek();
                    if (rki == null) {
                        break;
                    }
                    c118845ii = (C118845ii) map.remove(rki.A02);
                    priorityQueue.remove(rki);
                } else {
                    this.A02.A02("TrimToSize on empty cache", -1L);
                    break;
                }
            }
            if (c118845ii != null) {
                A02(rki.A01, c118845ii, this.A02, AbstractC10760Rg.A0V("trim to size ", i), true);
            }
        }
    }

    @Override // p000X.C7TT
    public void A0A(EnumC132056Jj enumC132056Jj, C118845ii c118845ii, Long l) {
        C118845ii c118845ii2;
        C116395db c116395db;
        long j;
        RKI rkiA00;
        synchronized (this) {
            A01();
            c118845ii2 = (C118845ii) this.A03.put(l, c118845ii);
            c116395db = this.A02;
            String strA0Z = AbstractC10760Rg.A0Z("added with priority: ", enumC132056Jj.name());
            j = c118845ii.A0y;
            c116395db.A02(strA0Z, j);
            rkiA00 = A00(l);
            if (rkiA00 != null) {
                this.A01.remove(rkiA00);
            }
            this.A01.add(new RKI(enumC132056Jj, l));
        }
        if (c118845ii2 != null && c118845ii2.A0y != j) {
            A02(rkiA00 == null ? null : rkiA00.A01, c118845ii2, c116395db, "new player with same key added", false);
        }
        A09(this.A00);
    }

    @Override // p000X.C7TT
    public synchronized void A0B(EnumC132056Jj enumC132056Jj, Long l) {
        A01();
        RKI rkiA00 = A00(l);
        if (this.A03.containsKey(l) && rkiA00 != null) {
            PriorityQueue priorityQueue = this.A01;
            priorityQueue.remove(rkiA00);
            priorityQueue.add(new RKI(enumC132056Jj, l));
            this.A02.A02(AnonymousClass001.A0Z(enumC132056Jj, "updatedPlayerPriority to ", AnonymousClass001.A0k()), l.longValue());
        }
    }

    @Override // p000X.C7TT
    public void A0C(Long l, String str) {
        C118845ii c118845ii;
        RKI rkiA00;
        synchronized (this) {
            A01();
            c118845ii = (C118845ii) this.A03.remove(l);
            rkiA00 = A00(l);
            if (rkiA00 != null) {
                this.A01.remove(rkiA00);
            }
        }
        if (c118845ii != null) {
            A02(rkiA00 == null ? null : rkiA00.A01, c118845ii, this.A02, str, false);
        }
    }

    @Override // p000X.C7TT
    public synchronized String toString() {
        return String.format(Locale.US, "HeroPlayerPoolPriorityCache contains %d players, max capacity %d ", Integer.valueOf(this.A03.size()), Integer.valueOf(this.A00));
    }
}
