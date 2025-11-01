package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Txy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59806Txy implements InterfaceC12750aj {
    public InterfaceC12750aj A00;
    public InterfaceC12750aj A01;
    public InterfaceC12750aj A02;
    public InterfaceC12750aj A03;
    public InterfaceC12750aj A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.U8n] */
    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        C59814Ty6 c59814Ty6;
        InterfaceC60115U8q interfaceC60115U8q = (InterfaceC60115U8q) this.A04.get();
        InterfaceC60115U8q interfaceC60115U8q2 = (InterfaceC60115U8q) this.A00.get();
        Object obj = this.A01.get();
        Object obj2 = this.A03.get();
        InterfaceC12750aj interfaceC12750aj = this.A02;
        if (interfaceC12750aj instanceof InterfaceC60112U8n) {
            c59814Ty6 = (InterfaceC60112U8n) interfaceC12750aj;
        } else {
            if (interfaceC12750aj == null) {
                throw new NullPointerException();
            }
            C59814Ty6 c59814Ty62 = new C59814Ty6();
            c59814Ty62.A00 = C59814Ty6.A02;
            c59814Ty62.A01 = interfaceC12750aj;
            c59814Ty6 = c59814Ty62;
        }
        C59371TnB c59371TnB = new C59371TnB();
        c59371TnB.A02 = (C56347S2c) obj2;
        c59371TnB.A04 = interfaceC60115U8q;
        c59371TnB.A03 = interfaceC60115U8q2;
        c59371TnB.A01 = (T88) obj;
        c59371TnB.A00 = c59814Ty6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59371TnB;
    }
}
