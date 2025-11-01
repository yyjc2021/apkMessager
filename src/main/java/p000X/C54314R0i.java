package p000X;

import androidx.media3.common.util.Util;
import redex.C$StoreFenceHelper;

/* renamed from: X.R0i */
/* loaded from: classes10.dex */
public final class C54314R0i implements InterfaceC55854Rr6 {
    public long A00;
    public long A01;
    public C52429PnA A02;
    public C52707Prz A03;

    @Override // p000X.InterfaceC55854Rr6
    public InterfaceC164077lX ALk() {
        long j = this.A00;
        AbstractC116205dI.A06(AnonymousClass001.A1N((j > (-1L) ? 1 : (j == (-1L) ? 0 : -1))));
        C52707Prz c52707Prz = this.A03;
        R0Y r0y = new R0Y();
        r0y.A01 = c52707Prz;
        r0y.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r0y;
    }

    @Override // p000X.InterfaceC55854Rr6
    public long Ckj(InterfaceC56107Rw7 interfaceC56107Rw7) {
        long j = this.A01;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.A01 = -1L;
        return j2;
    }

    @Override // p000X.InterfaceC55854Rr6
    public void DCk(long j) {
        long[] jArr = this.A02.A01;
        this.A01 = jArr[Util.A07(jArr, j, true)];
    }
}
