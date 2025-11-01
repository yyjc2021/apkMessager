package p000X;

/* renamed from: X.59a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1087959a implements InterfaceC163557ke {
    public final C118825ig A00;
    public final HTZ A01;
    public final InterfaceC44543KyP A02;

    public C1087959a(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP) {
        this.A01 = htz;
        this.A00 = c118825ig;
        this.A02 = interfaceC44543KyP;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke == null || !C24750yX.areEqual(interfaceC163557ke.getClass(), C1087959a.class)) {
            return false;
        }
        C1087959a c1087959a = (C1087959a) interfaceC163557ke;
        return C24750yX.areEqual(this.A01, c1087959a.A01) && C24750yX.areEqual(this.A00, c1087959a.A00) && C24750yX.areEqual(this.A02, c1087959a.A02);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return 0L;
    }
}
