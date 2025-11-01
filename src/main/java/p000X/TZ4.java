package p000X;

/* loaded from: classes11.dex */
public final class TZ4 implements U92 {
    @Override // p000X.U92
    public void A9W(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv, int[] iArr, int[] iArr2, int i) {
        if (enumC56738STv == EnumC56738STv.A02) {
            int i2 = 0;
            int length = iArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i2 < length) {
                int i5 = iArr[i2];
                iArr2[i3] = i4;
                i4 += i5;
                i2++;
                i3++;
            }
            return;
        }
        int length2 = iArr.length;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += i7;
        }
        int i8 = i - i6;
        for (int i9 = length2 - 1; -1 < i9; i9--) {
            int i10 = iArr[i9];
            iArr2[i9] = i8;
            i8 += i10;
        }
    }

    @Override // p000X.U92
    public /* synthetic */ float BF2() {
        return 0.0f;
    }

    public String toString() {
        return "Arrangement#Start";
    }
}
