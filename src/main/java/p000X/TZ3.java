package p000X;

/* loaded from: classes11.dex */
public final class TZ3 implements U92 {
    @Override // p000X.U92
    public void A9W(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv, int[] iArr, int[] iArr2, int i) {
        if (enumC56738STv == EnumC56738STv.A02) {
            int length = iArr.length;
            int i2 = 0;
            int i3 = 0;
            for (int i4 : iArr) {
                i3 += i4;
            }
            int i5 = i - i3;
            int i6 = 0;
            while (i2 < length) {
                int i7 = iArr[i2];
                iArr2[i6] = i5;
                i5 += i7;
                i2++;
                i6++;
            }
            return;
        }
        int i8 = 0;
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i9 = iArr[length2];
            iArr2[length2] = i8;
            i8 += i9;
        }
    }

    @Override // p000X.U92
    public /* synthetic */ float BF2() {
        return 0.0f;
    }

    public String toString() {
        return "Arrangement#End";
    }
}
