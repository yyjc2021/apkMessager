package p000X;

import com.facebook.flexlayout.layoutoutput.LayoutOutput;

/* renamed from: X.Aqx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22748Aqx implements InterfaceC44614KzY {
    public final Integer[] A00;
    public final LayoutOutput A01;
    public final AbstractC89014Dc A02;

    public C22748Aqx(LayoutOutput layoutOutput, AbstractC89014Dc abstractC89014Dc, Integer[] numArr) {
        this.A01 = layoutOutput;
        this.A02 = abstractC89014Dc;
        this.A00 = numArr;
    }

    @Override // p000X.InterfaceC44614KzY
    public InterfaceC44614KzY AeS(int i) {
        LayoutOutput layoutOutput = this.A01;
        Integer[] numArr = this.A00;
        if (numArr != null && numArr.length > i) {
            i = numArr[i].intValue();
        }
        return (InterfaceC44614KzY) layoutOutput.measureResults[i];
    }

    @Override // p000X.InterfaceC44614KzY
    public int Aea() {
        return this.A01.measureResults.length;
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
        LayoutOutput layoutOutput = this.A01;
        Integer[] numArr = this.A00;
        if (numArr != null && numArr.length > i) {
            i = numArr[i].intValue();
        }
        return (int) layoutOutput.arr[C0RG.A00(3).length + (i * C0RG.A00(4).length)];
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPY(int i) {
        LayoutOutput layoutOutput = this.A01;
        Integer[] numArr = this.A00;
        if (numArr != null && numArr.length > i) {
            i = numArr[i].intValue();
        }
        return (int) layoutOutput.arr[C0RG.A00(3).length + (i * C0RG.A00(4).length) + 1];
    }

    @Override // p000X.InterfaceC44614KzY
    public int getHeight() {
        return (int) this.A01.arr[1];
    }

    @Override // p000X.InterfaceC44614KzY
    public int getWidth() {
        return (int) this.A01.arr[0];
    }
}
