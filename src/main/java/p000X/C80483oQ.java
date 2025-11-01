package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3oQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80483oQ implements InterfaceC19490o9 {
    public C1P1 A00;

    @NeverInline
    public C80483oQ() {
        this.A00 = null;
        synchronized (this) {
            if (this.A00 == null) {
                this.A00 = new C1P1(40);
                C19510oB.A03(this);
            }
        }
    }

    public synchronized void A00(StringBuilder sb) {
        C1P1 c1p1 = this.A00;
        if (c1p1 != null) {
            boolean z = true;
            int i = 0;
            while (i < c1p1.A00()) {
                if (!z) {
                    sb.append(',');
                }
                sb.append((String) c1p1.A02(i));
                i++;
                z = false;
            }
        }
    }

    public boolean A01() {
        long j;
        C19440o4 c19440o4 = C19510oB.A04 == null ? null : C19510oB.A04.A02;
        if (c19440o4 == null) {
            return false;
        }
        synchronized (c19440o4) {
            j = c19440o4.A02;
        }
        return j > 0;
    }

    @Override // p000X.InterfaceC19490o9
    public /* synthetic */ void C2z(String str) {
        synchronized (this) {
            C1P1 c1p1 = this.A00;
            if (c1p1 != null) {
                c1p1.A04(str);
            }
        }
    }
}
