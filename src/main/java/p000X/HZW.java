package p000X;

import android.graphics.Color;
import com.facebook.common.dextricks.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* loaded from: classes8.dex */
public final class HZW {
    public static final Comparator A05 = new HZX(0);
    public final List A00;
    public final float[] A01 = new float[3];
    public final int[] A02;
    public final int[] A03;
    public final InterfaceC44076Kqh[] A04;

    /* JADX WARN: Removed duplicated region for block: B:49:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HZW(int[] iArr, InterfaceC44076Kqh[] interfaceC44076KqhArr, int i) {
        int i2;
        this.A04 = interfaceC44076KqhArr;
        int[] iArr2 = new int[Constants.LOAD_RESULT_PGO];
        this.A03 = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int i5 = (1 << 5) - 1;
            int iBlue = ((Color.blue(i4) >> 3) & i5) | (((Color.red(i4) >> 3) & i5) << 10) | (((Color.green(i4) >> 3) & i5) << 5);
            iArr[i3] = iBlue;
            iArr2[iBlue] = iArr2[iBlue] + 1;
        }
        int i6 = 0;
        int i7 = 0;
        do {
            if (iArr2[i6] > 0) {
                int iA00 = A00((i6 >> 10) & 31, (i6 >> 5) & 31, i6 & 31);
                float[] fArr = this.A01;
                AbstractC43351vP.A09(iA00, fArr);
                if (A02(fArr)) {
                    iArr2[i6] = 0;
                }
            }
            i7 = iArr2[i6] > 0 ? i7 + 1 : i7;
            i6++;
        } while (i6 < 32768);
        int[] iArr3 = new int[i7];
        this.A02 = iArr3;
        int i8 = 0;
        int i9 = 0;
        do {
            if (iArr2[i8] > 0) {
                iArr3[i9] = i8;
                i9++;
            }
            i8++;
        } while (i8 < 32768);
        if (i7 <= i) {
            this.A00 = AnonymousClass001.A0t();
            for (int i10 = 0; i10 < i7; i10++) {
                int i11 = iArr3[i10];
                this.A00.add(new C41791Jne(A00((i11 >> 10) & 31, (i11 >> 5) & 31, i11 & 31), iArr2[i11]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, A05);
        C41634Jkp c41634Jkp = new C41634Jkp(this, 0, this.A02.length - 1);
        while (true) {
            priorityQueue.offer(c41634Jkp);
            if (priorityQueue.size() >= i || (c41634Jkp = (C41634Jkp) priorityQueue.poll()) == null) {
                break;
            }
            int i12 = c41634Jkp.A08;
            int i13 = i12 + 1;
            int iMin = c41634Jkp.A00;
            if (i13 - iMin <= 1) {
                break;
            }
            int i14 = c41634Jkp.A03 - c41634Jkp.A06;
            int i15 = c41634Jkp.A02 - c41634Jkp.A05;
            int i16 = c41634Jkp.A01 - c41634Jkp.A04;
            if (i14 >= i15 && i14 >= i16) {
                i2 = -3;
            } else if (i15 >= i14) {
                i2 = -2;
                if (i15 < i16) {
                    i2 = -1;
                }
            }
            HZW hzw = c41634Jkp.A09;
            int[] iArr4 = hzw.A02;
            int[] iArr5 = hzw.A03;
            int i17 = iMin;
            A01(iArr4, i2, iMin, i12);
            Arrays.sort(iArr4, iMin, i13);
            int i18 = c41634Jkp.A08;
            A01(iArr4, i2, iMin, i18);
            int i19 = c41634Jkp.A07 / 2;
            int i20 = 0;
            while (true) {
                if (i17 > i18) {
                    break;
                }
                i20 += iArr5[iArr4[i17]];
                if (i20 >= i19) {
                    iMin = Math.min(i18 - 1, i17);
                    break;
                }
                i17++;
            }
            C41634Jkp c41634Jkp2 = new C41634Jkp(hzw, iMin + 1, i18);
            c41634Jkp.A08 = iMin;
            C41634Jkp.A00(c41634Jkp);
            priorityQueue.offer(c41634Jkp2);
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            C41634Jkp c41634Jkp3 = (C41634Jkp) it.next();
            HZW hzw2 = c41634Jkp3.A09;
            int[] iArr6 = hzw2.A02;
            int[] iArr7 = hzw2.A03;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            for (int i25 = c41634Jkp3.A00; i25 <= c41634Jkp3.A08; i25++) {
                int i26 = iArr6[i25];
                int i27 = iArr7[i26];
                i22 += i27;
                i21 += ((i26 >> 10) & 31) * i27;
                i23 += ((i26 >> 5) & 31) * i27;
                i24 += i27 * (i26 & 31);
            }
            float f = i22;
            C41791Jne c41791Jne = new C41791Jne(A00(Math.round(i21 / f), Math.round(i23 / f), Math.round(i24 / f)), i22);
            if (!A02(c41791Jne.A01())) {
                arrayListA0u.add(c41791Jne);
            }
        }
        this.A00 = arrayListA0u;
    }

    public static int A00(int i, int i2, int i3) {
        int i4 = (1 << 8) - 1;
        return Color.rgb((i << 3) & i4, (i2 << 3) & i4, (i3 << 3) & i4);
    }

    public static void A01(int[] iArr, int i, int i2, int i3) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (i4 & 31) | (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5);
                i2++;
            }
            return;
        }
        if (i != -1) {
            return;
        }
        while (i2 <= i3) {
            int i5 = iArr[i2];
            iArr[i2] = ((i5 >> 10) & 31) | ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5);
            i2++;
        }
    }

    private boolean A02(float[] fArr) {
        int length;
        InterfaceC44076Kqh[] interfaceC44076KqhArr = this.A04;
        if (interfaceC44076KqhArr == null || (length = interfaceC44076KqhArr.length) <= 0) {
            return false;
        }
        int i = 0;
        do {
            float f = fArr[2];
            if (f < 0.95f && f > 0.05f) {
                float f2 = fArr[0];
                if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    i++;
                }
            }
            return true;
        } while (i < length);
        return false;
    }
}
