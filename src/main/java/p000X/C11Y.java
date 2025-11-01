package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.common.dextricks.StringTreeSet;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* renamed from: X.11Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C11Y {
    public static final byte[] A05 = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9, 0, 0, 0, DalvikInternals.IOPRIO_CLASS_SHIFT};
    public OutputStream A00;
    public Short A01;
    public List A02;
    public short A03;
    public byte[] A04;

    public static void A00(C11Y c11y, int i) throws IOException {
        int i2 = 0;
        while (true) {
            int i3 = i & (-128);
            byte[] bArr = c11y.A04;
            int i4 = i2 + 1;
            if (i3 == 0) {
                bArr[i2] = (byte) i;
                c11y.A00.write(bArr, 0, i4);
                return;
            } else {
                bArr[i2] = (byte) ((i & StringTreeSet.OFFSET_BASE_ENCODING) | 128);
                i >>>= 7;
                i2 = i4;
            }
        }
    }

    public void A02(long j) throws IOException {
        long j2 = (j >> 63) ^ (j << 1);
        int i = 0;
        while (true) {
            long j3 = (-128) & j2;
            byte[] bArr = this.A04;
            int i2 = i + 1;
            if (j3 == 0) {
                bArr[i] = (byte) j2;
                this.A00.write(bArr, 0, i2);
                return;
            } else {
                bArr[i] = (byte) ((127 & j2) | 128);
                j2 >>>= 7;
                i = i2;
            }
        }
    }

    public void A01(int i, byte b) throws IOException {
        if (i <= 14) {
            this.A00.write((byte) (A05[b] | (i << 4)));
        } else {
            this.A00.write((byte) (A05[b] | 240));
            A00(this, i);
        }
    }

    public void A03(String str) throws IOException {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            int length = bytes.length;
            A00(this, length);
            this.A00.write(bytes, 0, length);
        } catch (UnsupportedEncodingException unused) {
            throw AnonymousClass001.A0H("UTF-8 not supported!");
        }
    }
}
