package p000X;

import androidx.media3.common.util.Util;
import redex.C$StoreFenceHelper;

/* renamed from: X.RIl */
/* loaded from: classes10.dex */
public final class C54687RIl implements InterfaceC55893Rru {
    public long A00;
    public long A01;
    public C52502PoU A02;
    public Qj0 A03;

    @Override // p000X.InterfaceC55893Rru
    public InterfaceC55891Rrs ALm() {
        long j = this.A00;
        AbstractC116205dI.A06(AnonymousClass001.A1N((j > (-1L) ? 1 : (j == (-1L) ? 0 : -1))));
        Qj0 qj0 = this.A03;
        RIK rik = new RIK();
        rik.A01 = qj0;
        rik.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rik;
    }

    @Override // p000X.InterfaceC55893Rru
    public long Ckl(InterfaceC56108Rw8 interfaceC56108Rw8) {
        long j = this.A01;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.A01 = -1L;
        return j2;
    }

    @Override // p000X.InterfaceC55893Rru
    public void DCk(long j) {
        long[] jArr = this.A02.A01;
        this.A01 = jArr[Util.A07(jArr, j, true)];
    }
}
