package p000X;

/* renamed from: X.0V5, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0V5 extends AbstractC09620Lt {
    @Override // p000X.InterfaceC09350Kg
    public InterfaceC09530Lf getContext() {
        return C0AR.A00;
    }

    public C0V5(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        if (interfaceC09350Kg != null && interfaceC09350Kg.getContext() != C0AR.A00) {
            throw AnonymousClass001.A0L("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }
}
