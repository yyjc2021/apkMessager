package p000X;

import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TDv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58413TDv {
    public int A00;
    public int A01;
    public C56375S3u A02;
    public C42121sv A03;
    public C42121sv A04;
    public C42121sv A05;
    public C2JQ A06;
    public U97 A07;
    public C59779TxW A08;
    public Object A09;
    public HashMap A0A;
    public Function1 A0B;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C56375S3u c56375S3u, C58413TDv c58413TDv, Object obj, Object obj2, int i) {
        if (c58413TDv.A01 <= 0) {
            int i2 = -1;
            int iA01 = C56375S3u.A01(c56375S3u, obj);
            if (iA01 < 0) {
                iA01 ^= -1;
            } else {
                i2 = c56375S3u.A02[iA01];
            }
            c56375S3u.A04[iA01] = obj;
            c56375S3u.A02[iA01] = i;
            if ((obj instanceof UC0) && i2 != i) {
                S5Z s5zAhv = ((UC0) obj).Ahv();
                c58413TDv.A0A.put(obj, s5zAhv.A04);
                THL thl = s5zAhv.A03;
                C42121sv c42121sv = c58413TDv.A03;
                AbstractC58544TNc.A00(c42121sv, obj);
                Object[] objArr = thl.A04;
                long[] jArr = thl.A03;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                            int iA09 = AbstractC56224RyX.A09(i3, length);
                            for (int i4 = 0; i4 < iA09; i4++) {
                                if ((j & 255) < 128) {
                                    UA8 ua8 = (UA8) AbstractC56224RyX.A0g(objArr, i3, i4);
                                    if (ua8 instanceof AbstractC58634Ta7) {
                                        ((AbstractC58634Ta7) ua8).A04(2);
                                    }
                                    AbstractC58544TNc.A01(c42121sv, ua8, obj);
                                }
                                j >>= 8;
                            }
                            if (iA09 != 8) {
                                break;
                            } else if (i3 == length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
            }
            if (i2 == -1) {
                if (obj instanceof AbstractC58634Ta7) {
                    ((AbstractC58634Ta7) obj).A04(2);
                }
                AbstractC58544TNc.A01(c58413TDv.A05, obj, obj2);
            }
        }
    }
}
