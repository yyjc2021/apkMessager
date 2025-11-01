package p000X;

import java.util.List;

/* renamed from: X.AtN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22890AtN implements InterfaceC44614KzY {
    public final int A00;
    public final int A01;
    public final AbstractC89014Dc A02;
    public final List A03;

    public C22890AtN(AbstractC89014Dc abstractC89014Dc, List list, int i, int i2) {
        this.A03 = list;
        this.A02 = abstractC89014Dc;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.InterfaceC44614KzY
    public InterfaceC44614KzY AeS(int i) {
        return (InterfaceC44614KzY) this.A03.get(i);
    }

    @Override // p000X.InterfaceC44614KzY
    public int Aea() {
        return this.A03.size();
    }

    @Override // p000X.InterfaceC44614KzY
    public Object Avo() {
        return null;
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
        return this.A02;
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPA(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPY(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC44614KzY
    public int getHeight() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44614KzY
    public int getWidth() {
        return this.A01;
    }
}
