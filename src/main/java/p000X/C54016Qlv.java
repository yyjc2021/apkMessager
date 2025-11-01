package p000X;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.Qlv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54016Qlv {
    public static final char[] A07 = {'N', 'E', 'T', 'S', 'C', 'A', 'P', 'E', '2', '.', '0'};
    public int A00;
    public InputStream A01;
    public OutputStream A02;
    public List A03;
    public boolean A04;
    public boolean A05;
    public byte[] A06;

    public static final int A00(C54016Qlv c54016Qlv) throws IOException {
        int i = c54016Qlv.A01.read();
        c54016Qlv.A00++;
        if (i != -1) {
            return i;
        }
        throw new EOFException("Unexpected end of gif file");
    }

    public static final int A01(C54016Qlv c54016Qlv, int i, int i2) throws IOException {
        OutputStream outputStream;
        InputStream inputStream = c54016Qlv.A01;
        byte[] bArr = c54016Qlv.A06;
        int i3 = inputStream.read(bArr, i, i2);
        c54016Qlv.A00 += i2;
        if (c54016Qlv.A05 && (outputStream = c54016Qlv.A02) != null) {
            outputStream.write(bArr, i, i2);
        }
        if (i3 != -1) {
            return i3;
        }
        throw new EOFException("Unexpected end of gif file");
    }

    public static final void A02(C54016Qlv c54016Qlv, int i) throws IOException {
        OutputStream outputStream;
        if (!c54016Qlv.A05 || (outputStream = c54016Qlv.A02) == null) {
            c54016Qlv.A01.skip(i);
        } else {
            InputStream inputStream = c54016Qlv.A01;
            int i2 = i;
            while (i2 > 0) {
                byte[] bArr = c54016Qlv.A06;
                int i3 = inputStream.read(bArr, 0, Math.min(256, i2));
                i2 -= 256;
                outputStream.write(bArr, 0, i3);
            }
        }
        c54016Qlv.A00 += i;
    }

    public static final void A03(C54016Qlv c54016Qlv, int i) throws IOException {
        OutputStream outputStream;
        if (!c54016Qlv.A05 || (outputStream = c54016Qlv.A02) == null) {
            return;
        }
        outputStream.write(i);
    }

    public final void A04() throws IOException {
        char c;
        int iA00;
        OutputStream outputStream;
        if (this.A04) {
            throw AnonymousClass001.A0P("extract called multiple times");
        }
        this.A04 = true;
        A01(this, 0, 6);
        byte[] bArr = this.A06;
        if ('G' != ((char) (bArr[0] & 65535)) || 'I' != ((char) (bArr[1] & 65535)) || 'F' != ((char) (bArr[2] & 65535)) || '8' != ((char) (bArr[3] & 65535)) || (('7' != (c = (char) (bArr[4] & 65535)) && '9' != c) || 'a' != ((char) (bArr[5] & 65535)))) {
            throw AnonymousClass001.A0H(C18M.A00(758));
        }
        A02(this, 4);
        int iA002 = A00(this);
        A03(this, iA002);
        boolean z = (iA002 & 128) != 0;
        int i = 2 << (iA002 & 7);
        A02(this, 2);
        if (z) {
            A02(this, i * 3);
        }
        int[] iArr = {0, 0};
        while (true) {
            iA00 = A00(this);
            A03(this, iA00);
            if (iA00 == 33) {
                int iA003 = A00(this);
                A03(this, iA003);
                if (iA003 == 1) {
                    List list = this.A03;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, 2);
                    C24750yX.A0C(iArrCopyOf);
                    list.add(iArrCopyOf);
                } else if (iA003 == 249) {
                    A02(this, 1);
                    int iA004 = A00(this);
                    A03(this, iA004);
                    iArr[0] = (iA004 & 28) >> 2;
                    int iA005 = (A00(this) | (A00(this) << 8)) * 10;
                    iArr[1] = iA005;
                    if (iA005 == 0) {
                        iArr[1] = 100;
                        if (!this.A05 && (outputStream = this.A02) != null) {
                            this.A05 = true;
                            InputStream inputStream = this.A01;
                            if (inputStream instanceof FileInputStream) {
                                ((FileInputStream) inputStream).getChannel().position(0L);
                            } else {
                                inputStream.reset();
                            }
                            int i2 = this.A00 - 2;
                            while (i2 > 0) {
                                int i3 = inputStream.read(bArr, 0, Math.min(256, i2));
                                i2 -= 256;
                                outputStream.write(bArr, 0, i3);
                            }
                            inputStream.skip(2L);
                        }
                    }
                    int i4 = iArr[1] / 10;
                    A03(this, i4);
                    A03(this, i4 >> 8);
                    A02(this, 2);
                } else if (iA003 == 255) {
                    int iA006 = A00(this);
                    A03(this, iA006);
                    int iA01 = 0;
                    if (iA006 > 0) {
                        do {
                            iA01 += A01(this, iA01, iA006 - iA01);
                        } while (iA01 < iA006);
                    }
                    char[] cArr = A07;
                    int i5 = 0;
                    while (cArr[i5] == ((char) (bArr[i5] & 65535))) {
                        i5++;
                        if (i5 >= 11) {
                            while (true) {
                                int iA007 = A00(this);
                                A03(this, iA007);
                                int iA012 = 0;
                                if (iA007 > 0) {
                                    do {
                                        iA012 += A01(this, iA012, iA007 - iA012);
                                    } while (iA012 < iA007);
                                }
                            }
                        }
                    }
                }
                while (true) {
                    int iA008 = A00(this);
                    A03(this, iA008);
                    int iA013 = 0;
                    if (iA008 > 0) {
                        do {
                            iA013 += A01(this, iA013, iA008 - iA013);
                        } while (iA013 < iA008);
                    }
                }
            } else {
                if (iA00 != 44) {
                    break;
                }
                List list2 = this.A03;
                int[] iArrCopyOf2 = Arrays.copyOf(iArr, 2);
                C24750yX.A0C(iArrCopyOf2);
                list2.add(iArrCopyOf2);
                A02(this, 8);
                int iA009 = A00(this);
                A03(this, iA009);
                if ((iA009 & 128) != 0) {
                    A02(this, (2 << (iA009 & 7)) * 3);
                }
                A02(this, 1);
                while (true) {
                    int iA0010 = A00(this);
                    A03(this, iA0010);
                    int iA014 = 0;
                    if (iA0010 > 0) {
                        do {
                            iA014 += A01(this, iA014, iA0010 - iA014);
                        } while (iA014 < iA0010);
                    }
                }
            }
        }
        if (iA00 != 59) {
            throw AnonymousClass001.A0H(AbstractC10760Rg.A0a(C18M.A00(873), Integer.toHexString(iA00), ']'));
        }
    }
}
