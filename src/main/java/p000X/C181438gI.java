package p000X;

/* renamed from: X.8gI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181438gI extends C99J implements InterfaceC22329Ajq {
    public final int A00;
    public final EnumC181448gJ A01;

    public C181438gI(int i) {
        this.A00 = i;
        this.A01 = EnumC181448gJ.A0D;
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return C24750yX.areEqual(interfaceC22329Ajq.getClass(), C181438gI.class) && this.A00 == ((C181438gI) interfaceC22329Ajq).A00;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return this.A01 == interfaceC22329Ajq.BBO();
    }

    public String toString() {
        return "RowSpacerItem";
    }

    public C181438gI(int i, boolean z) {
        this.A00 = i;
        this.A01 = EnumC181448gJ.A0O;
    }

    public C181438gI() {
        this.A00 = -1;
        this.A01 = EnumC181448gJ.A0D;
    }
}
