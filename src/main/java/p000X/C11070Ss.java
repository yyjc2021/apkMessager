package p000X;

/* renamed from: X.0Ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11070Ss extends AbstractC11050Sp {
    @Override // p000X.AbstractC11050Sp
    public boolean A02(C0I7 c0i7, C0I7 c0i72, C0St c0St) {
        synchronized (c0St) {
            if (c0St.listeners != c0i7) {
                return false;
            }
            c0St.listeners = c0i72;
            return true;
        }
    }

    @Override // p000X.AbstractC11050Sp
    public boolean A03(C0I6 c0i6, C0I6 c0i62, C0St c0St) {
        synchronized (c0St) {
            if (c0St.waiters != c0i6) {
                return false;
            }
            c0St.waiters = c0i62;
            return true;
        }
    }

    @Override // p000X.AbstractC11050Sp
    public boolean A04(C0St c0St, Object obj) {
        synchronized (c0St) {
            if (c0St.value != null) {
                return false;
            }
            c0St.value = obj;
            return true;
        }
    }

    @Override // p000X.AbstractC11050Sp
    public void A00(C0I6 c0i6, C0I6 c0i62) {
        c0i6.next = c0i62;
    }

    @Override // p000X.AbstractC11050Sp
    public void A01(C0I6 c0i6, Thread thread) {
        c0i6.thread = thread;
    }
}
