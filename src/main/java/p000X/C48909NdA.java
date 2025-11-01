package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.NdA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48909NdA implements InterfaceC165537oA {
    public final /* synthetic */ InterfaceC165537oA A00;
    public final /* synthetic */ InterfaceC165537oA A01;

    public C48909NdA(InterfaceC165537oA interfaceC165537oA) {
        this.A00 = interfaceC165537oA;
        this.A01 = interfaceC165537oA;
    }

    @Override // p000X.InterfaceC165537oA
    public InterfaceC165557oC BP6() {
        try {
            InterfaceC165557oC interfaceC165557oCBP6 = this.A00.BP6();
            C24750yX.A0G(interfaceC165557oCBP6, 1);
            C48907Nd8 c48907Nd8 = new C48907Nd8();
            c48907Nd8.A00 = interfaceC165557oCBP6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c48907Nd8;
        } catch (Exception unused) {
            return this.A00.BP6();
        }
    }

    @Override // p000X.InterfaceC165537oA
    public void D6t(boolean z) {
        this.A01.D6t(z);
    }

    @Override // p000X.InterfaceC165537oA, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A01.close();
    }
}
