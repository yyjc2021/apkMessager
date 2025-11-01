package p000X;

/* renamed from: X.02h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C056602h implements C0M4 {
    public Object A00;
    public InterfaceC12750aj A01;

    @Override // p000X.C0M4, p000X.InterfaceC12750aj
    public Object get() {
        if (this.A01 != null) {
            synchronized (this) {
                InterfaceC12750aj interfaceC12750aj = this.A01;
                if (interfaceC12750aj != null) {
                    this.A00 = interfaceC12750aj.get();
                    this.A01 = null;
                }
            }
        }
        return this.A00;
    }

    public C056602h(InterfaceC12750aj interfaceC12750aj) {
        this.A01 = interfaceC12750aj;
    }
}
