package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class TZ5 implements InterfaceC60161UBr {
    public float A00;
    public float A01;
    public Function2 A02;
    public boolean A03;

    @Override // p000X.U93
    public void A9V(InterfaceC60178UCi interfaceC60178UCi, int[] iArr, int[] iArr2, int i) {
        A9W(interfaceC60178UCi, EnumC56738STv.A02, iArr, iArr2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0017  */
    @Override // p000X.U92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A9W(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv, int[] iArr, int[] iArr2, int i) {
        int i2;
        int iA07;
        int length = iArr.length;
        if (length != 0) {
            int iCsv = interfaceC60178UCi.Csv(this.A00);
            if (this.A03) {
                i2 = 0;
                iA07 = 0;
                if (enumC56738STv != EnumC56738STv.A03) {
                    int i3 = 0;
                    i2 = 0;
                    iA07 = 0;
                    int i4 = 0;
                    while (i3 < length) {
                        int i5 = iArr[i3];
                        int iA072 = AbstractC50863Ofy.A07(i, i5, i2);
                        iArr2[i4] = iA072;
                        iA07 = AbstractC50863Ofy.A07(i - iA072, i5, iCsv);
                        i2 = iA072 + i5 + iA07;
                        i3++;
                        i4++;
                    }
                } else {
                    for (int i6 = length - 1; -1 < i6; i6--) {
                        int i7 = iArr[i6];
                        int iA073 = AbstractC50863Ofy.A07(i, i7, i2);
                        iArr2[i6] = iA073;
                        iA07 = AbstractC50863Ofy.A07(i - iA073, i7, iCsv);
                        i2 = iA073 + i7 + iA07;
                    }
                }
            }
            int i8 = i2 - iA07;
            Function2 function2 = this.A02;
            if (function2 == null || i8 >= i) {
                return;
            }
            int iA01 = AnonymousClass001.A01(function2.invoke(Integer.valueOf(i - i8), enumC56738STv));
            int length2 = iArr2.length;
            for (int i9 = 0; i9 < length2; i9++) {
                iArr2[i9] = iArr2[i9] + iA01;
            }
        }
    }

    @Override // p000X.U92
    public float BF2() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TZ5) {
                TZ5 tz5 = (TZ5) obj;
                if (!C59565TsU.A01(this.A00, tz5.A00) || this.A03 != tz5.A03 || !C24750yX.areEqual(this.A02, tz5.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC36435HSq.A09(this.A00), this.A03) + AnonymousClass001.A00(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A03 ? "" : "Absolute");
        sbA0k.append("Arrangement#spacedAligned(");
        sbA0k.append((Object) C59565TsU.A00(this.A00));
        AnonymousClass001.A1G(sbA0k);
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
