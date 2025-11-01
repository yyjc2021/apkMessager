package p000X;

/* renamed from: X.2YN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2YN {
    public static final C2YN A02;
    public final InterfaceC88934Cs A00;
    public final InterfaceC90404Ju A01;

    static {
        InterfaceC90404Ju interfaceC90404Ju = C2YO.A00;
        C24750yX.A0G(interfaceC90404Ju, 0);
        InterfaceC88934Cs interfaceC88934Cs = C2YL.A00;
        C24750yX.A0G(interfaceC88934Cs, 0);
        A02 = new C2YN(interfaceC88934Cs, interfaceC90404Ju);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2YN(C112945Re c112945Re) {
        InterfaceC90404Ju interfaceC90404Ju = c112945Re.A01;
        if (interfaceC90404Ju == null) {
            throw AnonymousClass001.A0P("Must provide RenderMap");
        }
        InterfaceC88934Cs interfaceC88934Cs = c112945Re.A00;
        if (interfaceC88934Cs == null) {
            throw AnonymousClass001.A0P("Must provide DecoratorMap");
        }
        this(interfaceC88934Cs, interfaceC90404Ju);
    }

    public C2YN(InterfaceC88934Cs interfaceC88934Cs, InterfaceC90404Ju interfaceC90404Ju) {
        this.A01 = interfaceC90404Ju;
        this.A00 = interfaceC88934Cs;
    }
}
