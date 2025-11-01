package p000X;

/* renamed from: X.Aqz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22749Aqz implements InterfaceC44614KzY {
    public final Object A00;
    public final int A01;
    public final int A02;
    public final AbstractC89014Dc A03;

    public C22749Aqz(AbstractC89014Dc abstractC89014Dc, Object obj, int i, int i2) {
        this.A03 = abstractC89014Dc;
        this.A02 = i;
        this.A01 = i2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44614KzY
    public InterfaceC44614KzY AeS(int i) {
        throw AnonymousClass001.A0L("A MountableLayoutResult has no children");
    }

    @Override // p000X.InterfaceC44614KzY
    public int Aea() {
        return 0;
    }

    @Override // p000X.InterfaceC44614KzY
    public Object Avo() {
        return this.A00;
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
        return this.A03;
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPA(int i) {
        throw AnonymousClass001.A0L("A MountableLayoutResult has no children");
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPY(int i) {
        throw AnonymousClass001.A0L("A MountableLayoutResult has no children");
    }

    @Override // p000X.InterfaceC44614KzY
    public int getHeight() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44614KzY
    public int getWidth() {
        return this.A02;
    }
}
