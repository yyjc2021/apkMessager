package p000X;

/* loaded from: classes11.dex */
public final class TZ6 implements InterfaceC60161UBr {
    @Override // p000X.U93
    public void A9V(InterfaceC60178UCi interfaceC60178UCi, int[] iArr, int[] iArr2, int i) {
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float fA01 = AbstractC36435HSq.A01(i - i3);
        int i5 = 0;
        while (i2 < length) {
            int i6 = iArr[i2];
            iArr2[i5] = Math.round(fA01);
            fA01 += i6;
            i2++;
            i5++;
        }
    }

    @Override // p000X.U92
    public void A9W(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv, int[] iArr, int[] iArr2, int i) {
        boolean z = enumC56738STv != EnumC56738STv.A02;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float fA01 = AbstractC36435HSq.A01(i - i3);
        if (z) {
            for (int i5 = length - 1; -1 < i5; i5--) {
                int i6 = iArr[i5];
                iArr2[i5] = Math.round(fA01);
                fA01 += i6;
            }
            return;
        }
        int i7 = 0;
        while (i2 < length) {
            int i8 = iArr[i2];
            iArr2[i7] = Math.round(fA01);
            fA01 += i8;
            i2++;
            i7++;
        }
    }

    @Override // p000X.U92
    public float BF2() {
        return 0.0f;
    }

    public String toString() {
        return "Arrangement#Center";
    }
}
