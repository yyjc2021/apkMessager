package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nuw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49712Nuw implements OYR {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;

    @Override // p000X.OYR
    public boolean AIG() {
        return this.A04 <= this.A01;
    }

    @Override // p000X.OYR
    public OYR AIb() {
        long j = this.A03;
        long j2 = this.A02;
        long j3 = this.A01;
        C49712Nuw c49712Nuw = new C49712Nuw();
        c49712Nuw.A03 = j;
        c49712Nuw.A02 = j2;
        c49712Nuw.A01 = j3;
        c49712Nuw.A04 = j;
        c49712Nuw.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49712Nuw;
    }

    @Override // p000X.OYR
    public long An9() {
        return this.A04;
    }

    @Override // p000X.OYR
    public Map Ax8() {
        int i = this.A00;
        return AbstractC165637oT.A0z(MJX.A03.value, String.valueOf(i == 1 ? 0L : this.A04), C18N.A17(MJX.A04.value, ECE.A00(52)), C18N.A17(MJX.A02.value, String.valueOf(i)));
    }

    @Override // p000X.OYR
    public void ClO() {
        this.A04 *= this.A02;
        this.A00++;
    }
}
