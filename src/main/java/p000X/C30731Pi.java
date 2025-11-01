package p000X;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1Pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30731Pi implements C48c {
    public Set A01;
    public final C19F A02;
    public final Map A03 = new HashMap(4);
    public Predicate A00 = Predicates.ObjectPredicate.ALWAYS_TRUE;

    public C30731Pi(C19F c19f) {
        this.A02 = c19f;
    }

    private final void A00(C28051Cd c28051Cd, Object obj) {
        this.A03.put(c28051Cd, obj);
        Set set = this.A01;
        if (set != null) {
            set.remove(c28051Cd);
        }
    }

    private final void A01(boolean z) {
        Predicate predicate;
        synchronized (this) {
            predicate = this.A00;
        }
        C19F c19f = this.A02;
        if (predicate.apply(c19f)) {
            synchronized (this) {
                if (predicate != this.A00) {
                    return;
                }
                HashMap map = new HashMap(this.A03);
                Set set = this.A01;
                C19F.A05(c19f, map, set == null ? C18170lm.A00 : new HashSet(set), z, false, true);
            }
        }
    }

    @Override // p000X.C48c
    public synchronized void Ck3(C28051Cd c28051Cd, double d) {
        C24750yX.A0G(c28051Cd, 0);
        A00(c28051Cd, Double.valueOf(d));
    }

    @Override // p000X.C48c
    public synchronized void Ck6(C28051Cd c28051Cd, float f) {
        C24750yX.A0G(c28051Cd, 0);
        A00(c28051Cd, Float.valueOf(f));
    }

    @Override // p000X.C48c
    public synchronized void Ck8(C28051Cd c28051Cd, int i) {
        C24750yX.A0G(c28051Cd, 0);
        A00(c28051Cd, Integer.valueOf(i));
    }

    @Override // p000X.C48c
    public synchronized void CkB(C28051Cd c28051Cd, long j) {
        C24750yX.A0G(c28051Cd, 0);
        A00(c28051Cd, Long.valueOf(j));
    }

    @Override // p000X.C48c
    public synchronized void CkF(C28051Cd c28051Cd, String str) {
        C24750yX.A0G(c28051Cd, 0);
        if (str == null) {
            Co4(c28051Cd);
        } else {
            A00(c28051Cd, str);
        }
    }

    @Override // p000X.C48c
    public synchronized void CkH(C28051Cd c28051Cd, Object obj) {
        C24750yX.A0G(c28051Cd, 0);
        if (obj == null) {
            Co4(c28051Cd);
        } else if (obj instanceof String) {
            CkF(c28051Cd, (String) obj);
        } else if (obj instanceof Boolean) {
            putBoolean(c28051Cd, AnonymousClass001.A1U(obj));
        } else if (obj instanceof Integer) {
            Ck8(c28051Cd, AnonymousClass001.A01(obj));
        } else if (obj instanceof Long) {
            CkB(c28051Cd, AnonymousClass001.A07(obj));
        } else if (obj instanceof Float) {
            Ck6(c28051Cd, C18N.A00(obj));
        } else if (obj instanceof Double) {
            Ck3(c28051Cd, ((Number) obj).doubleValue());
        }
    }

    @Override // p000X.C48c
    public synchronized void Co4(C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        Set hashSet = this.A01;
        if (hashSet == null) {
            hashSet = new HashSet(4);
            this.A01 = hashSet;
        }
        hashSet.add(c28051Cd);
        this.A03.remove(c28051Cd);
    }

    @Override // p000X.C48c
    public synchronized void Cph(C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        Iterator it = this.A02.AvC(c28051Cd).iterator();
        while (it.hasNext()) {
            Co4((C28051Cd) it.next());
        }
    }

    @Override // p000X.C48c
    public void commit() {
        A01(false);
    }

    @Override // p000X.C48c
    public void commitImmediately() {
        A01(true);
    }

    @Override // p000X.C48c
    public synchronized C48c putBoolean(C28051Cd c28051Cd, boolean z) {
        C24750yX.A0G(c28051Cd, 0);
        A00(c28051Cd, Boolean.valueOf(z));
        return this;
    }
}
