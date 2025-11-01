package p000X;

/* renamed from: X.1uH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC42781uH extends AbstractC63382tr {
    public long A00;
    public C06E A01;
    public boolean A02;

    public final void A02(C4GW c4gw) {
        C06E c06e = this.A01;
        if (c06e == null) {
            c06e = new C06E();
            this.A01 = c06e;
        }
        c06e.addLast(c4gw);
    }

    public final void A03(boolean z) {
        long j = this.A00 - (z ? 4294967296L : 1L);
        this.A00 = j;
        if (j > 0 || !this.A02) {
            return;
        }
        A06();
    }

    public final boolean A04() {
        C4GW c4gw;
        C06E c06e = this.A01;
        if (c06e == null || (c4gw = (C4GW) c06e.A0T()) == null) {
            return false;
        }
        c4gw.run();
        return true;
    }

    public abstract long A05();

    public abstract void A06();

    @Override // p000X.AbstractC63382tr
    public final AbstractC63382tr limitedParallelism(int i, String str) {
        C8RW.A01(i);
        return C8RW.A00(str, this);
    }
}
