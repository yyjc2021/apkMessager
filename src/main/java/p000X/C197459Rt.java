package p000X;

/* renamed from: X.9Rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197459Rt extends C99J implements InterfaceC22329Ajq {
    public final long A00;

    public C197459Rt(long j, boolean z) {
        this.A00 = C0CV.A01(C197459Rt.class, Long.valueOf(j), Boolean.valueOf(z));
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A0C;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        return C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC22329Ajq, 0), C197459Rt.class);
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A0C == interfaceC22329Ajq.BBO() && C24750yX.areEqual(interfaceC22329Ajq.getClass(), C197459Rt.class) && this.A00 == ((C197459Rt) interfaceC22329Ajq).A00;
    }
}
