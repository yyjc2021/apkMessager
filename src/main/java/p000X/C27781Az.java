package p000X;

/* renamed from: X.1Az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C27781Az implements InterfaceC12750aj {
    public final InterfaceC12750aj A00;
    public volatile Object A01 = null;

    public C27781Az(InterfaceC12750aj interfaceC12750aj) {
        this.A00 = interfaceC12750aj;
    }

    @Override // p000X.InterfaceC12750aj
    public Object get() {
        if (this.A01 != null) {
            return this.A01;
        }
        synchronized (this) {
            if (this.A01 != null) {
                return this.A01;
            }
            this.A01 = this.A00.get();
            return this.A01;
        }
    }
}
