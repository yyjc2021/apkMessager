package p000X;

import com.facebook.common.dextricks.Constants;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/* renamed from: X.5Ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC112445Ot {
    public static final OutputStream A00 = new OutputStream() { // from class: X.5Ou
        public String toString() {
            return "ByteStreams.nullOutputStream()";
        }

        @Override // java.io.OutputStream
        public void write(byte[] b) {
            Preconditions.checkNotNull(b);
        }

        @Override // java.io.OutputStream
        public void write(byte[] b, int off, int len) {
            Preconditions.checkNotNull(b);
            Preconditions.checkPositionIndexes(off, len + off, b.length);
        }

        @Override // java.io.OutputStream
        public void write(int b) {
        }
    };

    public static void A00(InputStream from, OutputStream to) throws IOException {
        Preconditions.checkNotNull(from);
        Preconditions.checkNotNull(to);
        byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
        while (true) {
            int i = from.read(bArr);
            if (i == -1) {
                return;
            } else {
                to.write(bArr, 0, i);
            }
        }
    }

    @NeverInline
    public static byte[] A01(InputStream in) {
        return A02(in, new ArrayDeque(20), 0);
    }

    public static byte[] A02(InputStream in, Queue bufs, int totalLen) throws IOException {
        int iMin = Math.min(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, Math.max(128, Integer.highestOneBit(totalLen) * 2));
        while (totalLen < 2147483639) {
            byte[] bArr = new byte[Math.min(iMin, 2147483639 - totalLen)];
            bufs.add(bArr);
            int i = 0;
            while (i < bArr.length) {
                int i2 = in.read(bArr, i, bArr.length - i);
                if (i2 == -1) {
                    return A03(bufs, totalLen);
                }
                i += i2;
                totalLen += i2;
            }
            int i3 = 2;
            if (iMin < 4096) {
                i3 = 4;
            }
            iMin = C1TD.A01(iMin * i3);
        }
        if (in.read() == -1) {
            return A03(bufs, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static byte[] A03(Queue bufs, int totalLen) {
        if (bufs.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) bufs.remove();
        int length = bArr.length;
        if (length == totalLen) {
            return bArr;
        }
        int i = totalLen - length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, totalLen);
        while (i > 0) {
            byte[] bArr2 = (byte[]) bufs.remove();
            int iMin = Math.min(i, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, totalLen - i, iMin);
            i -= iMin;
        }
        return bArrCopyOf;
    }
}
