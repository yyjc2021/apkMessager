package p000X;

/* renamed from: X.5E2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5E2 implements InterfaceC162267iS {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    @Override // p000X.InterfaceC162267iS
    public boolean Bal(InterfaceC162267iS interfaceC162267iS) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC162267iS, 0), C5E2.class)) {
            return false;
        }
        C5E2 c5e2 = (C5E2) interfaceC162267iS;
        return this.A01 == c5e2.A01 && this.A03 == c5e2.A03 && this.A02 == c5e2.A02 && this.A00 == c5e2.A00;
    }
}
