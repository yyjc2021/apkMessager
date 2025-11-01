package p000X;

/* loaded from: classes11.dex */
public final class TZ8 implements U93 {
    @Override // p000X.U93
    public void A9V(InterfaceC60178UCi interfaceC60178UCi, int[] iArr, int[] iArr2, int i) {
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
    }

    @Override // p000X.U93
    public /* synthetic */ float BF2() {
        return 0.0f;
    }

    public String toString() {
        return "Arrangement#Bottom";
    }
}
