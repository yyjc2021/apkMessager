package p000X;

import java.util.AbstractCollection;

/* renamed from: X.TcR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58773TcR implements UAk {
    public void A01() {
        if (this instanceof C56461S8p) {
            C56460S8l c56460S8l = ((C56461S8p) this).A00;
            if (c56460S8l.A04) {
                return;
            }
            c56460S8l.A0N();
            c56460S8l.A04 = true;
            return;
        }
        if (this instanceof S8u) {
            S8u s8u = (S8u) this;
            Object obj = s8u.A01;
            if (obj != null) {
                s8u.A00.A0P(obj, s8u.A03, null);
            }
            Object obj2 = s8u.A02;
            if (obj2 != null) {
                s8u.A00.A0P(obj2, s8u.A04, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.UAk
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public void CbT(AbstractC59561TsQ abstractC59561TsQ) {
        C56461S8p c56461S8p;
        if (this instanceof S8q) {
            S8q s8q = (S8q) this;
            boolean z = s8q.A01;
            c56461S8p = s8q;
            if (!z) {
                TKX.A01(s8q.A00, false);
                c56461S8p = s8q;
            }
        } else if (this instanceof S8t) {
            S8t s8t = (S8t) this;
            if (s8t.f3314$t != 0) {
                ((AbstractC59561TsQ) s8t.A01).A0L();
                c56461S8p = s8t;
            } else {
                ((AbstractCollection) ((C0SJ) s8t.A01).get(((TY3) s8t.A00).A00)).remove(abstractC59561TsQ);
                c56461S8p = s8t;
            }
        } else {
            if (!(this instanceof C56461S8p)) {
                if (this instanceof S8u) {
                    abstractC59561TsQ.A0d(this);
                    return;
                }
                return;
            }
            C56461S8p c56461S8p2 = (C56461S8p) this;
            C56460S8l c56460S8l = c56461S8p2.A00;
            int i = c56460S8l.A01 - 1;
            c56460S8l.A01 = i;
            c56461S8p = c56461S8p2;
            if (i == 0) {
                c56460S8l.A04 = false;
                c56460S8l.A0I();
                c56461S8p = c56461S8p2;
            }
        }
        abstractC59561TsQ.A0d(c56461S8p);
    }

    @Override // p000X.UAk
    public void CbS(AbstractC59561TsQ abstractC59561TsQ) {
        if (!(this instanceof S8s)) {
            if (this instanceof S8q) {
                S8q s8q = (S8q) this;
                TKX.A01(s8q.A00, false);
                s8q.A01 = true;
                return;
            }
            return;
        }
        C56460S8l c56460S8l = ((S8s) this).A00;
        c56460S8l.A02.remove(abstractC59561TsQ);
        if (c56460S8l.A0i()) {
            return;
        }
        AbstractC59561TsQ.A09(UBI.A00, c56460S8l, c56460S8l, false);
        c56460S8l.A0M = true;
        AbstractC59561TsQ.A09(UBI.A01, c56460S8l, c56460S8l, false);
    }

    @Override // p000X.UAk
    public void CbV() {
        if (this instanceof S8q) {
            TKX.A01(((S8q) this).A00, false);
        } else if (this instanceof S8r) {
            ((S8r) this).A01.setVisibility(4);
        }
    }

    @Override // p000X.UAk
    public void CbW() {
        if (this instanceof S8q) {
            TKX.A01(((S8q) this).A00, true);
        } else if (this instanceof S8r) {
            ((S8r) this).A01.setVisibility(0);
        }
    }

    @Override // p000X.UAk
    public /* synthetic */ void CbX(AbstractC59561TsQ abstractC59561TsQ) {
        A01();
    }
}
