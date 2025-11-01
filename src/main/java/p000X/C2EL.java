package p000X;

/* renamed from: X.2EL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2EL implements InterfaceC88864Cj {
    public final InterfaceC88864Cj A00;
    public final C4FS A01;

    public C2EL(InterfaceC88864Cj interfaceC88864Cj, C4FS c4fs) {
        this.A00 = interfaceC88864Cj;
        this.A01 = c4fs;
    }

    @Override // p000X.InterfaceC88864Cj
    public C2D2 ACv(C2D2 c2d2, Object obj) {
        this.A01.BsU();
        return this.A00.ACv(c2d2, obj);
    }

    @Override // p000X.InterfaceC88864Cj
    public boolean AI2(InterfaceC75593dJ interfaceC75593dJ) {
        return this.A00.AI2(interfaceC75593dJ);
    }

    @Override // p000X.InterfaceC88864Cj
    public C2D2 AW5(Object obj) {
        C2D2 c2d2AW5 = this.A00.AW5(obj);
        C4FS c4fs = this.A01;
        if (c2d2AW5 == null) {
            c4fs.BsT();
            return c2d2AW5;
        }
        c4fs.BsS();
        return c2d2AW5;
    }

    @Override // p000X.InterfaceC88864Cj
    public int Co9(InterfaceC75593dJ interfaceC75593dJ) {
        return this.A00.Co9(interfaceC75593dJ);
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
        this.A00.DG0(c4k0);
    }

    @Override // p000X.InterfaceC88864Cj
    public boolean contains(Object obj) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC88864Cj
    public int getCount() {
        return this.A00.getCount();
    }

    @Override // p000X.InterfaceC88864Cj
    public int getSizeInBytes() {
        return this.A00.getSizeInBytes();
    }
}
