package p000X;

import android.graphics.Rect;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class QXH {
    public int A02;
    public int A03;
    public Rect A04;
    public boolean A05;
    public boolean A06;
    public int[] A07;
    public final int[] A08 = new int[4];
    public int A00 = -1;
    public int A01 = -1;

    public static void A00(Rect rect, C133336Oj c133336Oj, QXH qxh, int[] iArr, boolean z) {
        int i;
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i2 = !z ? 1 : 0;
        int i3 = i2 * iWidth;
        while (true) {
            int i4 = 0;
            do {
                int i5 = iWidth;
                int iA03 = 0;
                for (int i6 = 1; iA03 < i6 && i6 <= 64; i6 <<= 2) {
                    if (c133336Oj.A01() < 4) {
                        i = -1;
                        i5 = 0;
                        break;
                    }
                    iA03 = (iA03 << 4) | c133336Oj.A03(4);
                }
                i = iA03 & 3;
                if (iA03 >= 4) {
                    i5 = iA03 >> 2;
                }
                int iA07 = AbstractC50863Ofy.A07(iWidth, i4, i5);
                if (iA07 > 0) {
                    int i7 = i3 + iA07;
                    Arrays.fill(iArr, i3, i7, qxh.A08[i]);
                    i3 = i7;
                    i4 += iA07;
                }
            } while (i4 < iWidth);
            i2 += 2;
            if (i2 >= iHeight) {
                return;
            }
            i3 = i2 * iWidth;
            c133336Oj.A04();
        }
    }
}
