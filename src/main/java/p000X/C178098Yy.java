package p000X;

/* renamed from: X.8Yy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178098Yy extends C99J implements InterfaceC22329Ajq {
    public final long A00;
    public final long A01;

    public C178098Yy(long j) {
        this.A00 = j;
        this.A01 = C0CV.A00(C178098Yy.class, Long.valueOf(j));
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A0P;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return C24750yX.areEqual(interfaceC22329Ajq.getClass(), C178098Yy.class) && this.A00 / 60000 == ((C178098Yy) interfaceC22329Ajq).A00 / 60000;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return C24750yX.areEqual(interfaceC22329Ajq.getClass(), C178098Yy.class) && Math.abs(this.A00 - ((C178098Yy) interfaceC22329Ajq).A00) < 600000;
    }

    public String toString() {
        return AbstractC10760Rg.A0S("RowTimestampDividerItem{timestamp=", '}', this.A00);
    }
}
