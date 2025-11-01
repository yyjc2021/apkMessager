package p000X;

import android.util.SparseArray;

/* renamed from: X.2uL */
/* loaded from: classes2.dex */
public abstract class AbstractC63602uL extends AbstractC89014Dc {
    public final int A00;
    public final long A01;
    public final SparseArray A02;
    public final C1GB A03;
    public final C41681s6 A04;
    public final C42051so A05;
    public final int A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC63602uL(SparseArray sparseArray, C1GB c1gb, C41681s6 c41681s6, C42051so c42051so, Integer num, int i, int i2, long j) {
        super(num);
        C24750yX.A0G(num, 7);
        this.A01 = j;
        this.A03 = c1gb;
        this.A02 = sparseArray;
        this.A05 = c42051so;
        this.A00 = i;
        this.A04 = c41681s6;
        this.A06 = i2 == 8 ? 1 : i2;
    }

    @Override // p000X.AbstractC89014Dc
    public String A08() {
        return this.A04.A0O();
    }

    @Override // p000X.AbstractC89014Dc
    public long A0M() {
        return this.A01;
    }

    public final boolean A0O() {
        if (this.A06 == 2) {
            return false;
        }
        C42051so c42051so = this.A05;
        if (c42051so == null || !c42051so.A03()) {
            C1GB c1gb = this.A03;
            if (!(c1gb instanceof AbstractC63432tz) || !((AbstractC63432tz) c1gb).A0d()) {
                return false;
            }
        }
        return true;
    }
}
