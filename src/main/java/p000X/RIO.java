package p000X;

/* loaded from: classes10.dex */
public final class RIO implements InterfaceC55891Rrs {
    public final long A00;
    public final /* synthetic */ C54675RHz A01;

    public RIO(C54675RHz c54675RHz, long j) {
        this.A01 = c54675RHz;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        C54675RHz c54675RHz = this.A01;
        C53740Qa6 c53740Qa6A00 = c54675RHz.A08[0].A00(j);
        int i = 1;
        while (true) {
            C52800Pta[] c52800PtaArr = c54675RHz.A08;
            if (i >= c52800PtaArr.length) {
                return c53740Qa6A00;
            }
            C53740Qa6 c53740Qa6A002 = c52800PtaArr[i].A00(j);
            if (c53740Qa6A002.A00.A00 < c53740Qa6A00.A00.A00) {
                c53740Qa6A00 = c53740Qa6A002;
            }
            i++;
        }
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return true;
    }
}
