package p000X;

/* renamed from: X.1QW, reason: invalid class name */
/* loaded from: classes2.dex */
public class C1QW implements C48F, C44H {
    public final long A00;
    public final long A01;
    public final long A02;
    public final C48F A03;

    public C1QW(C48F c48f, long j, long j2, long j3) {
        this.A03 = c48f;
        this.A02 = j;
        this.A01 = j2;
        this.A00 = j3;
    }

    @Override // p000X.C44H
    public String Ak2(InterfaceC09780Mr interfaceC09780Mr) {
        return String.valueOf(BMa(interfaceC09780Mr));
    }

    @Override // p000X.C48F
    public long BMa(InterfaceC09780Mr interfaceC09780Mr) {
        return this.A03.BMa(interfaceC09780Mr) < this.A02 ? this.A01 : this.A00;
    }

    @Override // p000X.C4I0
    public String getName() {
        return this instanceof C30901Qj ? ((C30901Qj) this).A00 : AbstractC10760Rg.A0Y(this.A03.getName(), this.A02, ".if_less_than_");
    }
}
