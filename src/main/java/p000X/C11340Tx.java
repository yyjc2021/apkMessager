package p000X;

/* renamed from: X.0Tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11340Tx implements InterfaceC09350Kg, C0Mb {
    public InterfaceC09350Kg A00;
    public InterfaceC09530Lf A01;

    @Override // p000X.C0Mb
    public C0Mb getCallerFrame() {
        InterfaceC09350Kg interfaceC09350Kg = this.A00;
        if (interfaceC09350Kg instanceof C0Mb) {
            return (C0Mb) interfaceC09350Kg;
        }
        return null;
    }

    @Override // p000X.InterfaceC09350Kg
    public InterfaceC09530Lf getContext() {
        return this.A01;
    }

    @Override // p000X.InterfaceC09350Kg
    public void resumeWith(Object obj) {
        this.A00.resumeWith(obj);
    }
}
