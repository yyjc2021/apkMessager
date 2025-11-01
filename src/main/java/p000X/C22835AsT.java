package p000X;

/* renamed from: X.AsT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22835AsT implements InterfaceC44614KzY {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final InterfaceC44614KzY A04;
    public final AbstractC89014Dc A05;
    public final Object A06;

    public C22835AsT(InterfaceC44614KzY interfaceC44614KzY, AbstractC89014Dc abstractC89014Dc) {
        this(interfaceC44614KzY, abstractC89014Dc, null, interfaceC44614KzY.getWidth(), interfaceC44614KzY.getHeight(), 0, 0);
    }

    @Override // p000X.InterfaceC44614KzY
    public InterfaceC44614KzY AeS(int i) {
        return this.A04;
    }

    @Override // p000X.InterfaceC44614KzY
    public int Aea() {
        return 1;
    }

    @Override // p000X.InterfaceC44614KzY
    public Object Avo() {
        return this.A06;
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4A() {
        return 0;
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4B() {
        return 0;
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4C() {
        return 0;
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4E() {
        return 0;
    }

    @Override // p000X.InterfaceC44614KzY
    public AbstractC89014Dc B9f() {
        return this.A05;
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPA(int i) {
        return this.A00;
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPY(int i) {
        return this.A01;
    }

    @Override // p000X.InterfaceC44614KzY
    public int getHeight() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44614KzY
    public int getWidth() {
        return this.A03;
    }

    public C22835AsT(InterfaceC44614KzY interfaceC44614KzY, AbstractC89014Dc abstractC89014Dc, Object obj, int i, int i2, int i3, int i4) {
        this.A05 = abstractC89014Dc;
        this.A04 = interfaceC44614KzY;
        this.A03 = i;
        this.A02 = i2;
        this.A00 = i3;
        this.A01 = i4;
        this.A06 = obj;
    }
}
