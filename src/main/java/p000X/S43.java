package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public final class S43 extends S77 implements UCP {
    public C42161t3 A00;
    public C42161t3 A01;
    public Function0 A02;
    public boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(S43 s43) {
        C42161t3 c42161t3 = s43.A01;
        Object[] objArr = c42161t3.A04;
        long[] jArr = c42161t3.A03;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((AbstractC56224RyX.A0N(j, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA09 = AbstractC56224RyX.A09(i, length);
                    for (int i2 = 0; i2 < iA09; i2++) {
                        if ((j & 255) < 128) {
                            ((InterfaceC880948m) AbstractC56224RyX.A0g(objArr, i, i2)).ADv(null);
                        }
                        j >>= 8;
                    }
                    if (iA09 != 8) {
                        break;
                    } else if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        c42161t3.A06();
        C42161t3 c42161t32 = s43.A00;
        Object[] objArr2 = c42161t32.A04;
        long[] jArr2 = c42161t32.A03;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i3 = 0;
            while (true) {
                long j2 = jArr2[i3];
                if ((((j2 ^ (-1)) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA092 = AbstractC56224RyX.A09(i3, length2);
                    for (int i4 = 0; i4 < iA092; i4++) {
                        if ((j2 & 255) < 128) {
                            AbstractC56224RyX.A0g(objArr2, i3, i4);
                            throw new NullPointerException("job");
                        }
                        j2 >>= 8;
                    }
                    if (iA092 != 8) {
                        break;
                    } else if (i3 == length2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        c42161t32.A06();
    }
}
