package p000X;

/* renamed from: X.9Rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197429Rq extends C99J implements InterfaceC22329Ajq {
    public long A00;
    public C2U3 A01;

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A0K;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        return C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC22329Ajq, 0), C197429Rq.class) && this.A01 == ((C197429Rq) interfaceC22329Ajq).A01;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A0K == interfaceC22329Ajq.BBO() && this.A00 == interfaceC22329Ajq.Auf();
    }
}
