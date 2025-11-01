package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.Arrays;

/* renamed from: X.QhH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53850QhH {
    public static final int[] A00 = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] A02 = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] A03 = {64, 112, 128, 192, 224, 256, 384, 448, 512, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT, 768, 896, 1024, 1152, 1280, 1536, 1920, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[] A01 = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] A06 = {5, 8, 10, 12};
    public static final int[] A08 = {6, 9, 12, 15};
    public static final int[] A04 = {2, 4, 6, 8};
    public static final int[] A05 = {9, 11, 13, 16};
    public static final int[] A07 = {5, 8, 10, 12};

    public static int A00(C133336Oj c133336Oj, int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (c133336Oj.A0C()) {
            i2++;
            i++;
            if (i >= 3) {
                break;
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += 1 << iArr[i4];
        }
        return i3 + c133336Oj.A03(iArr[i2]);
    }

    public static C133336Oj A01(byte[] bArr) {
        byte b = bArr[0];
        if (b == 127 || b == 100 || b == 64 || b == 113) {
            return new C133336Oj(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b2 = bArrCopyOf[0];
        if (b2 == -2 || b2 == -1 || b2 == 37 || b2 == -14 || b2 == -24) {
            for (int i = 0; i < bArrCopyOf.length - 1; i += 2) {
                byte b3 = bArrCopyOf[i];
                int i2 = i + 1;
                bArrCopyOf[i] = bArrCopyOf[i2];
                bArrCopyOf[i2] = b3;
            }
        }
        C133336Oj c133336Oj = new C133336Oj(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            C133336Oj c133336Oj2 = new C133336Oj(bArrCopyOf);
            while (c133336Oj2.A01() >= 16) {
                c133336Oj2.A07(2);
                int iA03 = c133336Oj2.A03(14) & ((1 << 14) - 1);
                int i3 = c133336Oj.A00;
                int i4 = 8 - i3;
                int iMin = Math.min(i4, 14);
                int i5 = i4 - iMin;
                byte[] bArr2 = c133336Oj.A03;
                int i6 = c133336Oj.A02;
                byte b4 = (byte) (((65280 >> i3) | ((1 << i5) - 1)) & bArr2[i6]);
                bArr2[i6] = b4;
                int i7 = 14 - iMin;
                bArr2[i6] = (byte) (b4 | ((iA03 >>> i7) << i5));
                int i8 = i6 + 1;
                while (i7 > 8) {
                    i7 -= 8;
                    bArr2[i8] = (byte) (iA03 >>> i7);
                    i8++;
                }
                int i9 = 8 - i7;
                byte b5 = (byte) (bArr2[i8] & ((1 << i9) - 1));
                bArr2[i8] = b5;
                bArr2[i8] = (byte) (((iA03 & ((1 << i7) - 1)) << i9) | b5);
                c133336Oj.A07(14);
                C133336Oj.A00(c133336Oj);
            }
        }
        int length = bArrCopyOf.length;
        c133336Oj.A03 = bArrCopyOf;
        c133336Oj.A02 = 0;
        c133336Oj.A00 = 0;
        c133336Oj.A01 = length;
        return c133336Oj;
    }
}
