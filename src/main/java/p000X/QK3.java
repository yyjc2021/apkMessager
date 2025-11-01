package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QK3 {
    public final int A00;
    public final C52826Pu5 A01;
    public final String A02;
    public final boolean A03;
    public final byte[] A04;

    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x001d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QK3(String str, byte[] bArr, byte[] bArr2, int i, int i2, int i3, boolean z) {
        int i4;
        String str2;
        String str3;
        AbstractC116205dI.A05((bArr2 == null) ^ AnonymousClass001.A1O(i));
        this.A03 = z;
        this.A02 = str;
        this.A00 = i;
        this.A04 = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    str3 = "cbc1";
                    if (str.equals(str3)) {
                        i4 = 2;
                        break;
                    }
                    AbstractC116545dq.A04(AbstractC93724aA.A00(866), AbstractC10760Rg.A0k(AbstractC93724aA.A00(901), str, AbstractC93724aA.A00(514)));
                    i4 = 1;
                    break;
                case 3046671:
                    str3 = "cbcs";
                    if (str.equals(str3)) {
                    }
                    AbstractC116545dq.A04(AbstractC93724aA.A00(866), AbstractC10760Rg.A0k(AbstractC93724aA.A00(901), str, AbstractC93724aA.A00(514)));
                    i4 = 1;
                    break;
                case 3049879:
                    str2 = "cenc";
                    if (!str.equals(str2)) {
                        AbstractC116545dq.A04(AbstractC93724aA.A00(866), AbstractC10760Rg.A0k(AbstractC93724aA.A00(901), str, AbstractC93724aA.A00(514)));
                    }
                    i4 = 1;
                    break;
                case 3049895:
                    str2 = "cens";
                    if (!str.equals(str2)) {
                    }
                    i4 = 1;
                    break;
            }
        } else {
            i4 = 1;
        }
        C52826Pu5 c52826Pu5 = new C52826Pu5();
        c52826Pu5.A01 = i4;
        c52826Pu5.A03 = bArr;
        c52826Pu5.A02 = i2;
        c52826Pu5.A00 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c52826Pu5;
    }
}
