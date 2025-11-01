package p000X;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.CRC32;
import java.util.zip.CheckedOutputStream;
import org.tukaani.p133xz.LZMA2Options;
import org.tukaani.p133xz.LZMA2OutputStream;
import org.tukaani.p133xz.lzma.LZMAEncoder;
import org.tukaani.p133xz.lzma.LZMAEncoderNormal;
import org.tukaani.p133xz.p134lz.LZEncoder;
import org.tukaani.p133xz.rangecoder.RangeEncoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11130Sz extends AbstractC11210Tj {
    public IOException A00;
    public OutputStream A01;
    public C11200Ti A02;
    public AbstractC11120Sy A03;
    public C0SW A04;
    public C0SV A05;
    public boolean A06;
    public boolean A07;
    public InterfaceC11240Tm[] A08;

    private void A00() throws IOException {
        IOException iOException = this.A00;
        if (iOException != null) {
            throw iOException;
        }
        if (this.A07) {
            throw new C0Th("Stream finished or closed");
        }
        C11200Ti c11200Ti = this.A02;
        if (c11200Ti != null) {
            try {
                c11200Ti.A02();
                C0SV c0sv = this.A05;
                C11200Ti c11200Ti2 = this.A02;
                long j = c11200Ti2.A00 + c11200Ti2.A04.A00 + c11200Ti2.A06.A00;
                long j2 = c11200Ti2.A02;
                long j3 = c0sv.A00 + ((3 + j) & (-4));
                c0sv.A00 = j3;
                long j4 = c0sv.A03 + j2;
                c0sv.A03 = j4;
                long j5 = c0sv.A02;
                long j6 = j;
                int i = 0;
                do {
                    i++;
                    j6 >>= 7;
                } while (j6 != 0);
                long j7 = j2;
                int i2 = 0;
                do {
                    i2++;
                    j7 >>= 7;
                } while (j7 != 0);
                long j8 = j5 + i + i2;
                c0sv.A02 = j8;
                long j9 = c0sv.A01 + 1;
                c0sv.A01 = j9;
                if (j3 >= 0 && j4 >= 0) {
                    int i3 = 0;
                    do {
                        i3++;
                        j9 >>= 7;
                    } while (j9 != 0);
                    long j10 = (i3 + 1 + j8 + 4 + 3) & (-4);
                    if (j10 <= 17179869184L && j3 + 12 + j10 + 12 >= 0) {
                        ArrayList arrayList = c0sv.A04;
                        C0SU c0su = new C0SU();
                        c0su.A01 = j;
                        c0su.A00 = j2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayList.add(c0su);
                        this.A02 = null;
                        return;
                    }
                }
                throw c0sv.A05;
            } catch (IOException e) {
                this.A00 = e;
                throw e;
            }
        }
    }

    public static void A01(long j, OutputStream outputStream) throws IOException {
        while (j >= 128) {
            outputStream.write((byte) (128 | j));
            j >>>= 7;
        }
        outputStream.write((byte) j);
    }

    @Override // p000X.AbstractC11210Tj
    public void A02() throws IOException {
        if (this.A07) {
            return;
        }
        A00();
        try {
            C0SV c0sv = this.A05;
            OutputStream outputStream = this.A01;
            CRC32 crc32 = new CRC32();
            CheckedOutputStream checkedOutputStream = new CheckedOutputStream(outputStream, crc32);
            int i = 0;
            checkedOutputStream.write(0);
            A01(c0sv.A01, checkedOutputStream);
            Iterator it = c0sv.A04.iterator();
            while (it.hasNext()) {
                C0SU c0su = (C0SU) it.next();
                A01(c0su.A01, checkedOutputStream);
                A01(c0su.A00, checkedOutputStream);
            }
            long j = c0sv.A01;
            int i2 = 0;
            do {
                i2++;
                j >>= 7;
            } while (j != 0);
            for (int i3 = (int) ((4 - (((i2 + 1) + c0sv.A02) + 4)) & 3); i3 > 0; i3--) {
                checkedOutputStream.write(0);
            }
            long value = crc32.getValue();
            do {
                outputStream.write((byte) (value >>> (i * 8)));
                i++;
            } while (i < 4);
            byte[] bArr = new byte[6];
            C0SV c0sv2 = this.A05;
            long j2 = c0sv2.A01;
            int i4 = 0;
            do {
                i4++;
                j2 >>= 7;
            } while (j2 != 0);
            long j3 = ((((((i4 + 1) + c0sv2.A02) + 4) + 3) & (-4)) / 4) - 1;
            int i5 = 0;
            do {
                bArr[i5] = (byte) (j3 >>> (i5 * 8));
                i5++;
            } while (i5 < 4);
            bArr[4] = 0;
            bArr[5] = (byte) this.A04.A00;
            C0SX.A00(this.A01, bArr);
            this.A01.write(bArr);
            this.A01.write(C0T0.A00);
            this.A07 = true;
        } catch (IOException e) {
            this.A00 = e;
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.A01 != null) {
            try {
                A02();
            } catch (IOException unused) {
            }
            try {
                this.A01.close();
            } catch (IOException e) {
                if (this.A00 == null) {
                    this.A00 = e;
                }
            }
            this.A01 = null;
        }
        IOException iOException = this.A00;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        IOException iOException = this.A00;
        if (iOException != null) {
            throw iOException;
        }
        if (this.A07) {
            throw new C0Th("Stream finished or closed");
        }
        try {
            OutputStream outputStream = this.A02;
            if (outputStream == null) {
                outputStream = this.A01;
            } else if (!this.A06) {
                A00();
                outputStream = this.A01;
            }
            outputStream.flush();
        } catch (IOException e) {
            this.A00 = e;
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        C10800Rm c10800Rm;
        C11180Tf c11180Tf;
        if (i < 0 || i2 < 0 || (i3 = i + i2) < 0 || i3 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        IOException iOException = this.A00;
        if (iOException != null) {
            throw iOException;
        }
        if (this.A07) {
            throw new C0Th("Stream finished or closed");
        }
        try {
            C11200Ti c11200Ti = this.A02;
            if (c11200Ti == null) {
                OutputStream outputStream = this.A01;
                InterfaceC11240Tm[] interfaceC11240TmArr = this.A08;
                AbstractC11120Sy abstractC11120Sy = this.A03;
                c11200Ti = new C11200Ti();
                c11200Ti.A02 = 0L;
                c11200Ti.A03 = outputStream;
                c11200Ti.A06 = abstractC11120Sy;
                C11180Tf c11180Tf2 = new C11180Tf();
                c11180Tf2.A00 = 0L;
                c11180Tf2.A01 = outputStream;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c11200Ti.A04 = c11180Tf2;
                c11200Ti.A05 = c11180Tf2;
                int length = interfaceC11240TmArr.length - 1;
                while (length >= 0) {
                    LZMA2Options lZMA2Options = ((C11140Tb) interfaceC11240TmArr[length]).A00;
                    if (lZMA2Options.A04 == 0) {
                        C0TC c0tc = new C0TC();
                        c0tc.A06 = new byte[65536];
                        c0tc.A00 = 0;
                        c0tc.A04 = true;
                        c0tc.A05 = false;
                        c0tc.A02 = null;
                        c0tc.A03 = c11180Tf2;
                        c0tc.A01 = new DataOutputStream(c11180Tf2);
                        c11180Tf = c0tc;
                    } else {
                        LZMA2OutputStream lZMA2OutputStream = new LZMA2OutputStream();
                        lZMA2OutputStream.A08 = true;
                        lZMA2OutputStream.A0B = true;
                        lZMA2OutputStream.A0A = true;
                        lZMA2OutputStream.A00 = 0;
                        lZMA2OutputStream.A09 = false;
                        lZMA2OutputStream.A03 = null;
                        lZMA2OutputStream.A04 = c11180Tf2;
                        lZMA2OutputStream.A02 = new DataOutputStream(c11180Tf2);
                        RangeEncoder rangeEncoder = new RangeEncoder();
                        rangeEncoder.A05 = new byte[65536];
                        rangeEncoder.A04 = 0L;
                        rangeEncoder.A03 = -1;
                        rangeEncoder.A00 = (byte) 0;
                        rangeEncoder.A02 = 1;
                        rangeEncoder.A01 = 0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lZMA2OutputStream.A07 = rangeEncoder;
                        int i4 = lZMA2Options.A01;
                        int i5 = 65536 > i4 ? 65536 - i4 : 0;
                        int i6 = lZMA2Options.A02;
                        int i7 = lZMA2Options.A06;
                        int i8 = lZMA2Options.A04;
                        int i9 = lZMA2Options.A05;
                        int i10 = lZMA2Options.A03;
                        int i11 = lZMA2Options.A00;
                        Class cls = LZMAEncoder.A0F;
                        if (i8 == 1) {
                            C10800Rm c10800Rm2 = new C10800Rm(LZEncoder.A02(i4, Math.max(i5, 1), 272, i9, i10, i11), rangeEncoder, i6, i7, i4, i9);
                            c10800Rm2.A00 = null;
                            c10800Rm = c10800Rm2;
                        } else {
                            if (i8 != 2) {
                                throw new IllegalArgumentException();
                            }
                            LZMAEncoderNormal lZMAEncoderNormal = new LZMAEncoderNormal(LZEncoder.A02(i4, Math.max(i5, 4096), 4096, i9, i10, i11), rangeEncoder, i6, i7, i4, i9);
                            C10750Rf[] c10750RfArr = new C10750Rf[4096];
                            lZMAEncoderNormal.A05 = c10750RfArr;
                            int i12 = 0;
                            lZMAEncoderNormal.A00 = 0;
                            lZMAEncoderNormal.A01 = 0;
                            lZMAEncoderNormal.A04 = new int[4];
                            lZMAEncoderNormal.A03 = new C10720Rc();
                            do {
                                c10750RfArr[i12] = new C10750Rf();
                                i12++;
                            } while (i12 < 4096);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c10800Rm = lZMAEncoderNormal;
                        }
                        lZMA2OutputStream.A06 = c10800Rm;
                        lZMA2OutputStream.A05 = ((LZMAEncoder) c10800Rm).A07;
                        lZMA2OutputStream.A01 = (lZMA2Options.A06 * 5 * 9) + lZMA2Options.A02;
                        c11180Tf = lZMA2OutputStream;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c11180Tf2 = c11180Tf;
                    c11200Ti.A05 = c11180Tf;
                    length--;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(0);
                byteArrayOutputStream.write(length);
                for (InterfaceC11240Tm interfaceC11240Tm : interfaceC11240TmArr) {
                    byteArrayOutputStream.write(33);
                    byte[] bArr2 = ((C11140Tb) interfaceC11240Tm).A01;
                    A01(bArr2.length, byteArrayOutputStream);
                    byteArrayOutputStream.write(bArr2);
                }
                while ((byteArrayOutputStream.size() & 3) != 0) {
                    byteArrayOutputStream.write(0);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                int length2 = byteArray.length;
                int i13 = length2 + 4;
                c11200Ti.A00 = i13;
                if (i13 > 1024) {
                    throw new C0T1();
                }
                byteArray[0] = (byte) (length2 / 4);
                outputStream.write(byteArray);
                C0SX.A00(outputStream, byteArray);
                c11200Ti.A01 = (9223372036854775804L - i13) - abstractC11120Sy.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A02 = c11200Ti;
            }
            c11200Ti.write(bArr, i, i2);
        } catch (IOException e) {
            this.A00 = e;
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        AnonymousClass002.A0F(this, i);
    }
}
