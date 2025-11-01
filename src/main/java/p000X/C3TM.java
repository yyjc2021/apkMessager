package p000X;

/* renamed from: X.3TM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3TM implements C48F {
    public C48F A00;
    public C48F A01;
    public C48F A02;
    public C48F A03;

    @Override // p000X.C48F
    public long BMa(InterfaceC09780Mr interfaceC09780Mr) {
        long jBMa = this.A01.BMa(interfaceC09780Mr);
        long jBMa2 = this.A00.BMa(interfaceC09780Mr);
        long jBMa3 = this.A03.BMa(interfaceC09780Mr);
        long jBMa4 = this.A02.BMa(interfaceC09780Mr);
        if (jBMa <= 0 || jBMa2 <= 0 || jBMa3 <= 0 || jBMa4 <= 0) {
            return 0L;
        }
        long j = jBMa2 * jBMa;
        long j2 = jBMa4 * jBMa3;
        return (j <= 0 || j2 <= 0 || (((double) j) * 1.0d) / ((double) j2) < 1.75d) ? 0L : 1L;
    }

    @Override // p000X.C4I0
    public String getName() {
        return "is_overfetched";
    }
}
