package p000X;

import android.util.SparseIntArray;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.Arrays;

/* renamed from: X.1Ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C27761Ax implements C4M5 {
    public InterfaceC12750aj A00;
    public InterfaceC12750aj A01;
    public int[][] A02;

    public static int A00(int[] iArr, int i, int i2, int i3, int i4) {
        while (i3 <= i4) {
            int i5 = ((i4 - i3) / 2) + i3;
            int i6 = iArr[(i5 * 2) + 1];
            int i7 = i6 >>> 12;
            int i8 = i6 & 4095;
            if (i7 == i && i8 == i2) {
                return (iArr[i5 * 2] & (-65536)) >> 16;
            }
            if (i7 < i || (i7 == i && i8 < i2)) {
                i3 = i5 + 1;
            } else {
                i4 = i5 - 1;
            }
        }
        return -1;
    }

    @Override // p000X.C4M5
    public Integer Aej() {
        return C0RG.A01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00be, code lost:
    
        if (r7 >= 0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    @Override // p000X.C4M5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long DFq(long j) {
        int iA00;
        int iBinarySearch;
        int[] iArr;
        int[][] iArr2;
        int i;
        if (((j >>> 62) & 1) != 1) {
            return j;
        }
        int i2 = (int) ((j >>> 16) & KeyPairVersion.UINT32MAX);
        int i3 = i2 >>> 12;
        int i4 = i2 & 4095;
        InterfaceC12750aj interfaceC12750aj = this.A01;
        C1ZF c1zf = ((C1ZE) interfaceC12750aj.get()).A00;
        if (!((C1ZE) interfaceC12750aj.get()).A01 || c1zf == null || (iArr = c1zf.A01) == null || (iArr2 = this.A02) == null) {
            InterfaceC12750aj interfaceC12750aj2 = this.A00;
            if (((C3BO) interfaceC12750aj2.get()).A02) {
                SparseIntArray sparseIntArray = ((C3BO) interfaceC12750aj2.get()).A01;
                SparseIntArray sparseIntArray2 = ((C3BO) interfaceC12750aj2.get()).A00;
                iA00 = sparseIntArray.get(i2, -1);
                if (iA00 >= 0) {
                    iBinarySearch = sparseIntArray2.get(i3, -1);
                }
            }
            return 0L;
        }
        int i5 = c1zf.A00;
        int length = iArr.length;
        iA00 = A00(iArr, i3, i4, 0, i5 - 1);
        if (iA00 < 0) {
            iA00 = A00(iArr, i3, i4, i5, (length / 2) - 1);
        }
        if (iA00 >= 0 && (i = (int) ((j >>> 54) & 63)) < iArr2.length) {
            if (i == 2) {
                i = 1;
            }
            int[] iArr3 = iArr2[i];
            if (iArr3 == null || (iBinarySearch = Arrays.binarySearch(iArr3, i3)) < 0) {
            }
        }
        return AbstractC32601aJ.A01((int) ((j >>> 48) & 63), (iBinarySearch << 16) + AbstractC32601aJ.A00(j), iA00, (int) ((j >>> 54) & 63), false, ((j >>> 61) & 1) == 1);
    }
}
