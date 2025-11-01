package p000X;

/* loaded from: classes10.dex */
public final class RDL implements InterfaceC55881Rrc {
    public static final RDL A00 = new RDL();

    public RDL(int i) {
    }

    private AbstractC38111ku A00(C38101kt c38101kt) {
        Class<?> cls = getClass();
        AbstractC38111ku abstractC38111kuA0K = c38101kt.A0A(cls).A0K(InterfaceC55881Rrc.class);
        if (abstractC38111kuA0K == null || ((C4F1) abstractC38111kuA0K)._bindings._types.length < 2) {
            throw C18O.A0W("Cannot find OUT type parameter for Converter of type ", cls.getName());
        }
        return abstractC38111kuA0K;
    }

    @Override // p000X.InterfaceC55881Rrc
    public /* bridge */ /* synthetic */ Object AIO(Object obj) {
        return obj;
    }

    @Override // p000X.InterfaceC55881Rrc
    public AbstractC38111ku AtO(C38101kt c38101kt) {
        return A00(c38101kt).A0G(0);
    }

    @Override // p000X.InterfaceC55881Rrc
    public AbstractC38111ku B3r(C38101kt c38101kt) {
        return A00(c38101kt).A0G(1);
    }

    public RDL() {
    }
}
