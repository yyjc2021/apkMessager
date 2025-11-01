package p000X;

import java.util.Random;

/* renamed from: X.15M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C15M implements C15K {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Random A04;

    @Override // p000X.C15K
    public C15O BG2() {
        return C15O.BACK_OFF;
    }

    @Override // p000X.C15K
    public boolean BRd(boolean z) {
        return this.A03 < Integer.MAX_VALUE;
    }

    @Override // p000X.C15K
    public int BlP(boolean z) {
        int i;
        this.A03++;
        int i2 = this.A00;
        if (!z && i2 < (i = this.A01)) {
            i2 = i;
        }
        int iNextFloat = (int) ((this.A04.nextFloat() + 0.5d) * Math.min(i2 * 2, this.A02));
        this.A00 = iNextFloat;
        return iNextFloat;
    }

    public String toString() {
        return AnonymousClass002.A08("BackoffRetryStrategy: attempt:%d/Infinite, delay:%d seconds", AnonymousClass001.A1a(Integer.valueOf(this.A03), this.A00));
    }
}
