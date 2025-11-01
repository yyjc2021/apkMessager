package p000X;

/* renamed from: X.0M7 */
/* loaded from: classes.dex */
public abstract class C0M7 extends AbstractC09620Lt {
    public final InterfaceC09530Lf _context;
    public transient InterfaceC09350Kg intercepted;

    @Override // p000X.InterfaceC09350Kg
    public InterfaceC09530Lf getContext() {
        InterfaceC09530Lf interfaceC09530Lf = this._context;
        if (interfaceC09530Lf != null) {
            return interfaceC09530Lf;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public final InterfaceC09350Kg intercepted() {
        InterfaceC09350Kg interfaceC09350KgInterceptContinuation = this.intercepted;
        if (interfaceC09350KgInterceptContinuation == null) {
            C17K c17k = (C17K) getContext().get(C17K.A00);
            interfaceC09350KgInterceptContinuation = c17k != null ? c17k.interceptContinuation(this) : this;
            this.intercepted = interfaceC09350KgInterceptContinuation;
        }
        return interfaceC09350KgInterceptContinuation;
    }

    @Override // p000X.AbstractC09620Lt
    public void releaseIntercepted() {
        InterfaceC09350Kg interfaceC09350Kg = this.intercepted;
        if (interfaceC09350Kg != null && interfaceC09350Kg != this) {
            C0LZ c0lz = getContext().get(C17K.A00);
            C24750yX.A0F(c0lz);
            ((C17K) c0lz).releaseInterceptedContinuation(interfaceC09350Kg);
        }
        this.intercepted = C0AZ.A00;
    }

    public C0M7(InterfaceC09350Kg interfaceC09350Kg, InterfaceC09530Lf interfaceC09530Lf) {
        super(interfaceC09350Kg);
        this._context = interfaceC09530Lf;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0M7(InterfaceC09350Kg interfaceC09350Kg) {
        InterfaceC09530Lf context;
        if (interfaceC09350Kg != null) {
            context = interfaceC09350Kg.getContext();
        } else {
            context = null;
        }
        this(interfaceC09350Kg, context);
    }
}
