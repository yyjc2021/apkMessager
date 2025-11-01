package p000X;

/* renamed from: X.8WR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8WR extends C99J implements InterfaceC22329Ajq {
    public final int A00;
    public final long A01;
    public final long A02;
    public final int A03;

    public C8WR(long j, int i, long j2) {
        this.A02 = j;
        this.A00 = i;
        this.A01 = j2;
        this.A03 = C0CV.A00(C178098Yy.class, Long.valueOf(j));
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A0R;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC22329Ajq, 0), C8WR.class)) {
            return false;
        }
        C8WR c8wr = (C8WR) interfaceC22329Ajq;
        return c8wr.A02 == this.A02 && c8wr.A00 == this.A00;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return C24750yX.areEqual(interfaceC22329Ajq.getClass(), C8WR.class);
    }
}
