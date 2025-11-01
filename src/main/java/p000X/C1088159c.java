package p000X;

/* renamed from: X.59c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1088159c implements InterfaceC163557ke {
    public InterfaceC163557ke A00;
    public String A01;
    public String A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke == null || !C24750yX.areEqual(interfaceC163557ke.getClass(), C1088159c.class)) {
            return false;
        }
        C1088159c c1088159c = (C1088159c) interfaceC163557ke;
        return this.A00.Bak(c1088159c.A00) && C24750yX.areEqual(this.A01, c1088159c.A01) && C24750yX.areEqual(this.A02, c1088159c.A02);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00.getId();
    }
}
