package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K2K implements InterfaceC44635Kzu {
    public final C37394HpX A00;
    public final C37394HpX A01;
    public final C37395HpY A02;
    public final C37395HpY A03;
    public final InterfaceC44635Kzu[] A04;

    public K2K(InterfaceC44635Kzu[] interfaceC44635KzuArr) {
        this.A04 = interfaceC44635KzuArr;
        int length = interfaceC44635KzuArr.length;
        C37395HpY[] c37395HpYArr = new C37395HpY[length];
        for (int i = 0; i < length; i++) {
            c37395HpYArr[i] = interfaceC44635KzuArr[i].Avv();
        }
        HTW htw = new HTW(c37395HpYArr, 7);
        C37395HpY c37395HpY = new C37395HpY();
        c37395HpY.A00 = htw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c37395HpY;
        C37394HpX[] c37394HpXArr = new C37394HpX[length];
        for (int i2 = 0; i2 < length; i2++) {
            c37394HpXArr[i2] = interfaceC44635KzuArr[i2].BKH();
        }
        HTW htw2 = new HTW(c37394HpXArr, 2);
        C37394HpX c37394HpX = new C37394HpX();
        c37394HpX.A00 = htw2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c37394HpX;
        C37395HpY[] c37395HpYArr2 = new C37395HpY[length];
        for (int i3 = 0; i3 < length; i3++) {
            c37395HpYArr2[i3] = interfaceC44635KzuArr[i3].BB5();
        }
        HTW htw3 = new HTW(c37395HpYArr2, 8);
        C37395HpY c37395HpY2 = new C37395HpY();
        c37395HpY2.A00 = htw3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c37395HpY2;
        C37394HpX[] c37394HpXArr2 = new C37394HpX[length];
        for (int i4 = 0; i4 < length; i4++) {
            c37394HpXArr2[i4] = interfaceC44635KzuArr[i4].AcI();
        }
        HTW htw4 = new HTW(c37394HpXArr2, 3);
        C37394HpX c37394HpX2 = new C37394HpX();
        c37394HpX2.A00 = htw4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c37394HpX2;
    }

    @Override // p000X.InterfaceC44635Kzu
    public C37394HpX AcI() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44635Kzu
    public C37395HpY Avv() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44635Kzu
    public C37395HpY BB5() {
        return this.A03;
    }

    @Override // p000X.InterfaceC44635Kzu
    public C37394HpX BKH() {
        return this.A01;
    }

    public String toString() {
        return AbstractC061004r.A05(", ", "innermostOf(", ")", null, this.A04);
    }
}
