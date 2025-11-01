package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Hgq */
/* loaded from: classes8.dex */
public final class C37001Hgq implements InterfaceC44614KzY {
    public final InterfaceC44614KzY A00;
    public final boolean A01;
    public final float[] A02;

    @NeverInline
    public C37001Hgq(InterfaceC44614KzY interfaceC44614KzY, float[] fArr, boolean z) {
        this.A00 = interfaceC44614KzY;
        this.A02 = fArr;
        this.A01 = z;
    }

    @Override // p000X.InterfaceC44614KzY
    public InterfaceC44614KzY AeS(int i) {
        return this.A00.AeS(i);
    }

    @Override // p000X.InterfaceC44614KzY
    public int Aea() {
        return this.A00.Aea();
    }

    @Override // p000X.InterfaceC44614KzY
    public Object Avo() {
        return this.A00.Avo();
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4A() {
        return this.A00.B4A();
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4B() {
        return this.A00.B4B();
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4C() {
        return this.A00.B4C();
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4E() {
        return this.A00.B4E();
    }

    @Override // p000X.InterfaceC44614KzY
    public AbstractC89014Dc B9f() {
        return this.A00.B9f();
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPA(int i) {
        return this.A00.BPA(i);
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPY(int i) {
        return this.A00.BPY(i);
    }

    @Override // p000X.InterfaceC44614KzY
    public int getHeight() {
        int height = this.A00.getHeight();
        float[] fArr = this.A02;
        float f = fArr[0];
        if (Float.isNaN(f)) {
            f = 0.0f;
        }
        int iRound = height + Math.round(f);
        float f2 = fArr[3];
        if (Float.isNaN(f2)) {
            f2 = 0.0f;
        }
        return iRound + Math.round(f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0036  */
    @Override // p000X.InterfaceC44614KzY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getWidth() {
        float f;
        float f2;
        int width = this.A00.getWidth();
        float[] fArr = this.A02;
        boolean z = this.A01;
        if (!z) {
            f = fArr[5];
            if (Float.isNaN(f)) {
                f = fArr[1];
                if (Float.isNaN(f)) {
                    f = 0.0f;
                }
            }
        }
        int iRound = width + Math.round(f);
        if (z) {
            f2 = fArr[5];
            if (Float.isNaN(f2)) {
                f2 = fArr[2];
                if (Float.isNaN(f2)) {
                    f2 = 0.0f;
                }
            }
        }
        return iRound + Math.round(f2);
    }
}
