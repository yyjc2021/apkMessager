package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import dalvik.annotation.optimization.NeverInline;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.Writer;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.1lR */
/* loaded from: classes2.dex */
public class C38441lR extends C4JD implements Serializable {
    public static final int A02;
    public static final AnonymousClass447 A03;
    public static final int A04;
    public static final int A05;
    public static final long serialVersionUID = 2;
    public transient C38581lf A00;
    public final transient C38521lZ A01;
    public C4XN _characterEscapes;
    public C38571le _errorReportConfiguration;
    public int _factoryFeatures;
    public final List _generatorDecorators;
    public int _generatorFeatures;
    public AbstractC72643Vo _inputDecorator;
    public int _maximumNonEscapedChar;
    public AbstractC91914Qt _objectCodec;
    public AbstractC72633Vn _outputDecorator;
    public int _parserFeatures;
    public final char _quoteChar;
    public InterfaceC76763fz _recyclerPool;
    public AnonymousClass447 _rootValueSeparator;
    public C38551lc _streamReadConstraints;
    public C38561ld _streamWriteConstraints;

    static {
        int iOrdinal = 0;
        for (EnumC38451lS enumC38451lS : EnumC38451lS.values()) {
            if (enumC38451lS._defaultState) {
                iOrdinal |= 1 << enumC38451lS.ordinal();
            }
        }
        A04 = iOrdinal;
        int i = 0;
        for (EnumC38461lT enumC38461lT : EnumC38461lT.values()) {
            if (enumC38461lT._defaultState) {
                i |= enumC38461lT._mask;
            }
        }
        A02 = i;
        int i2 = 0;
        for (EnumC38481lV enumC38481lV : EnumC38481lV.values()) {
            if (enumC38481lV._defaultState) {
                i2 |= enumC38481lV._mask;
            }
        }
        A05 = i2;
        A03 = new C38491lW(" ");
    }

    public C38441lR(AbstractC91914Qt abstractC91914Qt) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.A01 = new C38521lZ((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
        int i = A04;
        this._factoryFeatures = i;
        this._parserFeatures = A02;
        this._generatorFeatures = A05;
        this._rootValueSeparator = A03;
        this._recyclerPool = C38541lb.A00;
        this._objectCodec = abstractC91914Qt;
        this._quoteChar = '\"';
        C38551lc c38551lc = C38551lc.A00;
        this._streamReadConstraints = c38551lc;
        this._streamWriteConstraints = C38561ld.A00;
        this._errorReportConfiguration = C38571le.A00;
        this._generatorDecorators = null;
        this.A00 = new C38581lf(c38551lc, i, System.identityHashCode(this));
    }

    public static Reader A00(final C39321nI c39321nI, InputStream inputStream, final byte[] bArr, final int i, final int i2) {
        final InputStream byteArrayInputStream = inputStream;
        Integer num = c39321nI.A00;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 3:
            case 4:
                final boolean z = 3 - iIntValue == 0;
                return new Reader(c39321nI, byteArrayInputStream, bArr, i2, i, z) { // from class: X.38W
                    public int A00;
                    public int A01;
                    public int A02;
                    public int A03;
                    public InputStream A04;
                    public byte[] A05;
                    public char A06 = 0;
                    public char[] A07;
                    public final C39321nI A08;
                    public final boolean A09;
                    public final boolean A0A;

                    {
                        this.A08 = c39321nI;
                        this.A04 = byteArrayInputStream;
                        this.A05 = bArr;
                        this.A03 = i2;
                        this.A02 = i;
                        this.A0A = z;
                        this.A09 = byteArrayInputStream != null;
                    }

                    private void A00(int i3) throws CharConversionException {
                        int i4 = this.A00 + i3;
                        int i5 = this.A01;
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unexpected EOF in the middle of a 4-byte UTF-32 char: got ");
                        sbA0k.append(i3);
                        sbA0k.append(", needed ");
                        sbA0k.append(4);
                        sbA0k.append(", at char #");
                        sbA0k.append(i5);
                        sbA0k.append(", byte #");
                        sbA0k.append(i4);
                        throw new CharConversionException(AnonymousClass001.A0e(")", sbA0k));
                    }

                    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                        InputStream inputStream2 = this.A04;
                        if (inputStream2 != null) {
                            this.A04 = null;
                            byte[] bArr2 = this.A05;
                            if (bArr2 != null) {
                                this.A05 = null;
                                C39321nI c39321nI2 = this.A08;
                                if (c39321nI2 != null) {
                                    c39321nI2.A02(bArr2);
                                }
                            }
                            inputStream2.close();
                        }
                    }

                    @Override // java.io.Reader
                    public int read(char[] cArr, int i3, int i4) throws IOException {
                        int i5;
                        int i6;
                        byte[] bArr2;
                        byte[] bArr3;
                        int i7;
                        int i8;
                        byte[] bArr4 = this.A05;
                        if (bArr4 != null) {
                            if (i4 < 1) {
                                return i4;
                            }
                            if (i3 < 0 || (i5 = i3 + i4) > cArr.length) {
                                throw new ArrayIndexOutOfBoundsException(String.format("read(buf,%d,%d), cbuf[%d]", C18O.A1a(Integer.valueOf(i3), Integer.valueOf(i4), cArr.length)));
                            }
                            char c = this.A06;
                            if (c != 0) {
                                i6 = i3 + 1;
                                cArr[i3] = c;
                                this.A06 = (char) 0;
                            } else {
                                int i9 = this.A02;
                                int i10 = this.A03;
                                int i11 = i9 - i10;
                                if (i11 < 4) {
                                    int i12 = i11;
                                    InputStream inputStream2 = this.A04;
                                    if (inputStream2 != null) {
                                        this.A00 += i9 - i11;
                                        if (i11 <= 0) {
                                            this.A03 = 0;
                                            i12 = inputStream2.read(bArr4);
                                            if (i12 < 1) {
                                                this.A02 = 0;
                                                if (i12 < 0) {
                                                    if (this.A09 && (bArr2 = this.A05) != null) {
                                                        this.A05 = null;
                                                        C39321nI c39321nI2 = this.A08;
                                                        if (c39321nI2 != null) {
                                                            c39321nI2.A02(bArr2);
                                                        }
                                                    }
                                                }
                                            }
                                            throw AnonymousClass001.A0H("Strange I/O stream, returned 0 bytes on read");
                                        }
                                        if (i10 > 0) {
                                            System.arraycopy(bArr4, i10, bArr4, 0, i11);
                                            this.A03 = 0;
                                        }
                                        while (true) {
                                            this.A02 = i12;
                                            if (i12 >= 4) {
                                                break;
                                            }
                                            InputStream inputStream3 = this.A04;
                                            byte[] bArr5 = this.A05;
                                            int i13 = inputStream3.read(bArr5, i12, bArr5.length - i12);
                                            if (i13 >= 1) {
                                                i12 = this.A02 + i13;
                                            } else if (i13 < 0) {
                                                if (this.A09 && (bArr3 = this.A05) != null) {
                                                    this.A05 = null;
                                                    C39321nI c39321nI3 = this.A08;
                                                    if (c39321nI3 != null) {
                                                        c39321nI3.A02(bArr3);
                                                    }
                                                }
                                                A00(this.A02);
                                            }
                                        }
                                        throw AnonymousClass001.A0H("Strange I/O stream, returned 0 bytes on read");
                                    }
                                    if (i11 != 0) {
                                        A00(this.A02 - this.A03);
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                i6 = i3;
                            }
                            int i14 = this.A02 - 4;
                            while (true) {
                                if (i6 < i5) {
                                    int i15 = this.A03;
                                    if (i15 > i14) {
                                        break;
                                    }
                                    boolean z2 = this.A0A;
                                    byte[] bArr6 = this.A05;
                                    byte b = bArr6[i15];
                                    if (z2) {
                                        i8 = (b << 8) | (bArr6[i15 + 1] & 255);
                                        i7 = (bArr6[i15 + 3] & 255) | ((bArr6[i15 + 2] & 255) << 8);
                                    } else {
                                        i7 = (b & 255) | ((bArr6[i15 + 1] & 255) << 8);
                                        i8 = (bArr6[i15 + 3] << 8) | (bArr6[i15 + 2] & 255);
                                    }
                                    int i16 = i15 + 4;
                                    this.A03 = i16;
                                    if (i8 != 0) {
                                        int i17 = 65535 & i8;
                                        int i18 = i7 | ((i17 - 1) << 16);
                                        if (i17 > 16) {
                                            String str = String.format(" (above 0x%08x)", AnonymousClass001.A1Z(1114111));
                                            int i19 = (this.A00 + i16) - 1;
                                            int i20 = this.A01;
                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append("Invalid UTF-32 character 0x");
                                            C18N.A1Q(sbA0k, i18);
                                            sbA0k.append(str);
                                            sbA0k.append(" at char #");
                                            sbA0k.append(i20 + (i6 - i3));
                                            sbA0k.append(", byte #");
                                            sbA0k.append(i19);
                                            throw new CharConversionException(AnonymousClass001.A0e(")", sbA0k));
                                        }
                                        int i21 = i6 + 1;
                                        cArr[i6] = (char) ((i18 >> 10) + 55296);
                                        int i22 = (i18 & 1023) | 56320;
                                        if (i21 >= i5) {
                                            this.A06 = (char) i18;
                                            i6 = i21;
                                            break;
                                        }
                                        i7 = i22;
                                        i6 = i21;
                                    }
                                    cArr[i6] = (char) i7;
                                    i6++;
                                } else {
                                    break;
                                }
                            }
                            int i23 = i6 - i3;
                            this.A01 += i23;
                            return i23;
                        }
                        return -1;
                    }

                    @Override // java.io.Reader
                    public int read() {
                        char[] cArr = this.A07;
                        if (cArr == null) {
                            cArr = new char[1];
                            this.A07 = cArr;
                        }
                        if (read(cArr, 0, 1) < 1) {
                            return -1;
                        }
                        return this.A07[0];
                    }
                };
            default:
                if (byteArrayInputStream == null) {
                    int i3 = i - i2;
                    if (i3 <= 8192) {
                        return new StringReader(new String(bArr, i2, i3, QJ7.A00(num)));
                    }
                    byteArrayInputStream = new ByteArrayInputStream(bArr, i2, i);
                } else if (i2 < i) {
                    C38U c38u = new C38U();
                    c38u.A02 = c39321nI;
                    c38u.A03 = byteArrayInputStream;
                    c38u.A04 = bArr;
                    c38u.A01 = i2;
                    c38u.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    byteArrayInputStream = c38u;
                }
                return new InputStreamReader(byteArrayInputStream, QJ7.A00(num));
        }
    }

    public C4MK A03(File file, Integer num) {
        OutputStream fileOutputStream = new FileOutputStream(file);
        C39321nI c39321nIA07 = A07(A06(fileOutputStream), true);
        c39321nIA07.A00 = num;
        return A09(c39321nIA07, fileOutputStream);
    }

    public C4MK A04(Writer writer) {
        return A0A(A07(A06(writer), false), writer);
    }

    public AbstractC78133k5 A05(String str) {
        int length = str.length();
        if (length > 32768 || !A0L()) {
            Reader stringReader = new StringReader(str);
            return A0E(A07(A06(stringReader), false), stringReader);
        }
        C39321nI c39321nIA07 = A07(A06(str), true);
        char[] cArr = c39321nIA07.A05;
        if (cArr != null) {
            C39321nI.A00(cArr);
            throw C0RU.createAndThrow();
        }
        char[] cArrA03 = c39321nIA07.A0D.A03(0, length);
        c39321nIA07.A05 = cArrA03;
        str.getChars(0, length, cArrA03, 0);
        return A0G(c39321nIA07, cArrA03, length);
    }

    public C39281nE A06(Object obj) {
        return new C39281nE(this._errorReportConfiguration, obj, -1, -1, !A0K());
    }

    public C39321nI A07(C39281nE c39281nE, boolean z) {
        C39311nH c39311nHA08 = null;
        boolean z2 = false;
        Object obj = c39281nE.A00;
        if ((obj instanceof InterfaceC39291nF) && (c39311nHA08 = ((InterfaceC39291nF) obj).ACO()) != null) {
            z2 = true;
        }
        if (c39311nHA08 == null) {
            c39311nHA08 = A08();
        }
        C39321nI c39321nI = new C39321nI(this._errorReportConfiguration, this._streamReadConstraints, this._streamWriteConstraints, c39281nE, c39311nHA08, z);
        if (z2) {
            c39321nI.A01 = false;
        }
        return c39321nI;
    }

    public C39311nH A08() {
        return (!EnumC38451lS.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING.AQn(this._factoryFeatures) ? C36H.A00 : this._recyclerPool).A3o();
    }

    public C4MK A09(final C39321nI c39321nI, final OutputStream outputStream) {
        final int i = this._generatorFeatures;
        final AbstractC91914Qt abstractC91914Qt = this._objectCodec;
        final char c = this._quoteChar;
        C4N6 c4n6 = new C4N6(abstractC91914Qt, c39321nI, outputStream, c, i) { // from class: X.8JS
            public byte A00;
            public int A01;
            public byte[] A02;
            public char[] A03;
            public final int A04;
            public final int A05;
            public final int A06;
            public final OutputStream A07;
            public static final byte[] A09 = C38511lY.A01(true);
            public static final byte[] A08 = C38511lY.A01(false);
            public static final byte[] A0B = {110, 117, 108, 108};
            public static final byte[] A0C = {116, 114, 117, 101};
            public static final byte[] A0A = {102, 97, 108, 115, 101};

            {
                this.A07 = outputStream;
                this.A00 = (byte) c;
                boolean zA0d = A0d(EnumC83083tE.A01._mappedFeature);
                if (c != '\"' || zA0d) {
                    ((C4N6) this).A04 = C38511lY.A03(c, zA0d);
                }
                byte[] bArr = c39321nI.A03;
                if (bArr != null) {
                    C39321nI.A00(bArr);
                    throw C0RU.createAndThrow();
                }
                byte[] bArrA02 = c39321nI.A0D.A02(1, 0);
                c39321nI.A03 = bArrA02;
                this.A02 = bArrA02;
                int length = bArrA02.length;
                this.A05 = length;
                this.A06 = length >> 3;
                char[] cArrA06 = c39321nI.A06();
                this.A03 = cArrA06;
                this.A04 = cArrA06.length;
                if (A0d(EnumC38481lV.ESCAPE_NON_ASCII)) {
                    ((C4N6) this).A00 = StringTreeSet.OFFSET_BASE_ENCODING;
                }
            }

            private int A00(char c2, char c3, int i2) {
                int i3 = ((c2 & '\u03ff') << 10) + 65536 + (c3 & '\u03ff');
                byte[] bArr = this.A02;
                int i4 = i2 + 1;
                bArr[i2] = (byte) (((i3 >> 18) & 7) + 240);
                int i5 = i4 + 1;
                bArr[i4] = (byte) (((i3 >> 12) & 63) + 128);
                int i6 = i5 + 1;
                bArr[i5] = (byte) (((i3 >> 6) & 63) + 128);
                int i7 = i6 + 1;
                bArr[i6] = (byte) ((i3 & 63) + 128);
                return i7;
            }

            private int A01(int i2, int i3) {
                int i4;
                byte[] bArr = this.A02;
                byte[] bArr2 = ((C4N6) this).A03 ? A09 : A08;
                int i5 = i3 + 1;
                bArr[i3] = 92;
                int i6 = i5 + 1;
                bArr[i5] = 117;
                if (i2 > 255) {
                    int i7 = 255 & (i2 >> 8);
                    int i8 = i6 + 1;
                    bArr[i6] = bArr2[i7 >> 4];
                    i4 = i8 + 1;
                    bArr[i8] = bArr2[i7 & 15];
                    i2 &= 255;
                } else {
                    int i9 = i6 + 1;
                    bArr[i6] = 48;
                    i4 = i9 + 1;
                    bArr[i9] = 48;
                }
                int i10 = i4 + 1;
                bArr[i4] = bArr2[i2 >> 4];
                int i11 = i10 + 1;
                bArr[i10] = bArr2[i2 & 15];
                return i11;
            }

            private final int A02(int i2, int i3) {
                int i4;
                int i5;
                byte b;
                byte[] bArr = ((C4N6) this).A03 ? A09 : A08;
                byte[] bArr2 = this.A02;
                if (i2 < 55296 || i2 > 57343) {
                    int i6 = i3 + 1;
                    bArr2[i3] = (byte) ((i2 >> 12) | 224);
                    i4 = i6 + 1;
                    bArr2[i6] = (byte) (((i2 >> 6) & 63) | 128);
                    i5 = i4 + 1;
                    b = (byte) ((i2 & 63) | 128);
                } else {
                    int i7 = i3 + 1;
                    bArr2[i3] = 92;
                    int i8 = i7 + 1;
                    bArr2[i7] = 117;
                    int i9 = i8 + 1;
                    bArr2[i8] = bArr[(i2 >> 12) & 15];
                    int i10 = i9 + 1;
                    bArr2[i9] = bArr[(i2 >> 8) & 15];
                    i4 = i10 + 1;
                    bArr2[i10] = bArr[(i2 >> 4) & 15];
                    i5 = i4 + 1;
                    b = bArr[i2 & 15];
                }
                bArr2[i4] = b;
                return i5;
            }

            public static int A03(C38301lD c38301lD, C8JS c8js, int i2, int i3) {
                byte[] bArr = c8js.A02;
                int iA04 = c38301lD.A04(bArr, i2, c8js.A01);
                c8js.A01 = iA04;
                int i4 = i3 - 1;
                if (i4 > 0) {
                    return i4;
                }
                int i5 = iA04 + 1;
                c8js.A01 = i5;
                bArr[iA04] = 92;
                c8js.A01 = i5 + 1;
                bArr[i5] = 110;
                return c38301lD._maxLineLength >> 2;
            }

            @NeverInline
            public static int A04(C8JS c8js) {
                int i2 = c8js.A01;
                c8js.A01 = i2 + 1;
                return i2;
            }

            public static final int A05(InputStream inputStream, byte[] bArr, int i2, int i3, int i4) {
                int i5;
                int i6 = 0;
                while (i2 < i3) {
                    bArr[i6] = bArr[i2];
                    i6++;
                    i2++;
                }
                int iMin = Math.min(i4, bArr.length);
                do {
                    int i7 = iMin - i6;
                    if (i7 == 0 || (i5 = inputStream.read(bArr, i6, i7)) < 0) {
                        break;
                    }
                    i6 += i5;
                } while (i6 < 3);
                return i6;
            }

            private final int A06(char[] cArr, int i2, int i3, int i4) throws IOException {
                Object[] objArrA1Z;
                String str;
                if (i2 < 55296 || i2 > 57343) {
                    byte[] bArr = this.A02;
                    int i5 = this.A01;
                    int i6 = i5 + 1;
                    this.A01 = i6;
                    bArr[i5] = (byte) ((i2 >> 12) | 224);
                    int i7 = i6 + 1;
                    this.A01 = i7;
                    bArr[i6] = (byte) (((i2 >> 6) & 63) | 128);
                    this.A01 = i7 + 1;
                    bArr[i7] = (byte) ((i2 & 63) | 128);
                    return i3;
                }
                if (i3 >= i4 || cArr == null) {
                    objArrA1Z = AnonymousClass001.A1Z(i2);
                    str = "Split surrogate on writeRaw() input (last character): first character 0x%4x";
                } else {
                    char c2 = cArr[i3];
                    if (c2 >= '\udc00' && c2 <= '\udfff') {
                        int i8 = ((i2 << 10) + c2) - 56613888;
                        if (this.A01 + 4 > this.A05) {
                            A07();
                        }
                        byte[] bArr2 = this.A02;
                        int i9 = this.A01;
                        int i10 = i9 + 1;
                        this.A01 = i10;
                        bArr2[i9] = (byte) ((i8 >> 18) | 240);
                        int i11 = i10 + 1;
                        this.A01 = i11;
                        bArr2[i10] = (byte) (((i8 >> 12) & 63) | 128);
                        int i12 = i11 + 1;
                        this.A01 = i12;
                        bArr2[i11] = (byte) (((i8 >> 6) & 63) | 128);
                        this.A01 = i12 + 1;
                        bArr2[i12] = (byte) ((i8 & 63) | 128);
                        return i3 + 1;
                    }
                    objArrA1Z = AnonymousClass001.A1a(Integer.valueOf(i2), c2);
                    str = "Incomplete surrogate pair: first char 0x%04X, second 0x%04X";
                }
                A0a(String.format(str, objArrA1Z));
                throw C0RU.createAndThrow();
            }

            private final void A07() throws IOException {
                int i2 = this.A01;
                if (i2 > 0) {
                    this.A01 = 0;
                    this.A07.write(this.A02, 0, i2);
                }
            }

            @NeverInline
            private final void A08() throws IOException {
                if (this.A01 + 4 >= this.A05) {
                    A07();
                }
                System.arraycopy(A0B, 0, this.A02, this.A01, 4);
                this.A01 += 4;
            }

            public static void A09(C8JS c8js) throws IOException {
                if (c8js.A01 >= c8js.A05) {
                    c8js.A07();
                }
            }

            public static void A0H(C8JS c8js, byte b) {
                byte[] bArr = c8js.A02;
                int i2 = c8js.A01;
                c8js.A01 = i2 + 1;
                bArr[i2] = b;
            }

            @NeverInline
            public static void A0I(C8JS c8js, int i2, int i3, int i4) throws IOException {
                if (i4 + ((i2 - i3) * 6) > c8js.A05) {
                    c8js.A07();
                }
            }

            public static void A0J(C8JS c8js, byte[] bArr, int i2) {
                int i3 = c8js.A01;
                int i4 = i3 + 1;
                c8js.A01 = i4;
                bArr[i3] = (byte) ((i2 >> 6) | 192);
                c8js.A01 = i4 + 1;
                bArr[i4] = (byte) ((i2 & 63) | 128);
            }

            private final void A0K(String str) throws IOException {
                int i2 = this.A01;
                int i3 = this.A05;
                if (i2 >= i3) {
                    A07();
                }
                byte[] bArr = this.A02;
                int iA04 = A04(this);
                byte b = this.A00;
                bArr[iA04] = b;
                A18(str);
                if (this.A01 >= i3) {
                    A07();
                }
                A0H(this, b);
            }

            private final void A0L(String str, int i2, int i3) throws IOException {
                int i4;
                int i5;
                int i6;
                int i7;
                int i8 = i3 + i2;
                int i9 = this.A01;
                byte[] bArr = this.A02;
                int[] iArr = ((C4N6) this).A04;
                while (i2 < i8) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt > '\u007f' || iArr[cCharAt] != 0) {
                        break;
                    }
                    bArr[i9] = (byte) cCharAt;
                    i2++;
                    i9++;
                }
                this.A01 = i9;
                if (i2 < i8) {
                    int i10 = ((C4N6) this).A00;
                    A0I(this, i8, i2, i9);
                    int iA02 = this.A01;
                    if (i10 == 0) {
                        byte[] bArr2 = this.A02;
                        int[] iArr2 = ((C4N6) this).A04;
                        while (i2 < i8) {
                            int i11 = i2 + 1;
                            char cCharAt2 = str.charAt(i2);
                            if (cCharAt2 <= '\u007f') {
                                i6 = iArr2[cCharAt2];
                                if (i6 == 0) {
                                    bArr2[iA02] = (byte) cCharAt2;
                                    i2 = i11;
                                    iA02++;
                                } else if (i6 > 0) {
                                    i7 = iA02 + 1;
                                    bArr2[iA02] = 92;
                                    iA02 = i7 + 1;
                                    bArr2[i7] = (byte) i6;
                                    i2 = i11;
                                } else {
                                    iA02 = A01(cCharAt2, iA02);
                                    i2 = i11;
                                }
                            } else if (cCharAt2 <= '\u07ff') {
                                i7 = iA02 + 1;
                                bArr2[iA02] = (byte) ((cCharAt2 >> 6) | 192);
                                iA02 = i7 + 1;
                                i6 = (cCharAt2 & '?') | 128;
                                bArr2[i7] = (byte) i6;
                                i2 = i11;
                            } else if ((cCharAt2 & '\ud800') == 55296 && EnumC38481lV.COMBINE_UNICODE_SURROGATES_IN_UTF8.A00(((C4N7) this).A00) && i11 < i8) {
                                i2 = i11 + 1;
                                iA02 = A00(cCharAt2, str.charAt(i11), iA02);
                            } else {
                                iA02 = A02(cCharAt2, iA02);
                                i2 = i11;
                            }
                        }
                    } else {
                        byte[] bArr3 = this.A02;
                        int[] iArr3 = ((C4N6) this).A04;
                        int i12 = ((C4N6) this).A00;
                        while (i2 < i8) {
                            int i13 = i2 + 1;
                            char cCharAt3 = str.charAt(i2);
                            if (cCharAt3 <= '\u007f') {
                                i5 = iArr3[cCharAt3];
                                if (i5 == 0) {
                                    bArr3[iA02] = (byte) cCharAt3;
                                    i2 = i13;
                                    iA02++;
                                } else {
                                    if (i5 > 0) {
                                        i4 = iA02 + 1;
                                        bArr3[iA02] = 92;
                                        iA02 = i4 + 1;
                                        bArr3[i4] = (byte) i5;
                                    }
                                    iA02 = A01(cCharAt3, iA02);
                                }
                            } else if (cCharAt3 > i12) {
                                iA02 = A01(cCharAt3, iA02);
                            } else if (cCharAt3 <= '\u07ff') {
                                i4 = iA02 + 1;
                                bArr3[iA02] = (byte) ((cCharAt3 >> 6) | 192);
                                iA02 = i4 + 1;
                                i5 = (cCharAt3 & '?') | 128;
                                bArr3[i4] = (byte) i5;
                            } else {
                                iA02 = A02(cCharAt3, iA02);
                            }
                            i2 = i13;
                        }
                    }
                    this.A01 = iA02;
                }
            }

            private final void A0M(String str, boolean z) throws IOException {
                if (z) {
                    A09(this);
                    this.A02[A04(this)] = this.A00;
                }
                int length = str.length();
                int i2 = 0;
                while (length > 0) {
                    int iMin = Math.min(this.A06, length);
                    if (this.A01 + iMin > this.A05) {
                        A07();
                    }
                    A0L(str, i2, iMin);
                    i2 += iMin;
                    length -= iMin;
                }
                if (z) {
                    A09(this);
                    this.A02[A04(this)] = this.A00;
                }
            }

            @NeverInline
            private final void A0N(byte[] bArr) throws IOException {
                int length = bArr.length;
                if (this.A01 + length > this.A05) {
                    A07();
                    if (length > 512) {
                        this.A07.write(bArr, 0, length);
                        return;
                    }
                }
                System.arraycopy(bArr, 0, this.A02, this.A01, length);
                this.A01 += length;
            }

            private final void A0O(char[] cArr, int i2, int i3) throws IOException {
                int i4;
                int i5;
                int i6;
                int i7;
                int i8 = i3 + i2;
                int i9 = this.A01;
                byte[] bArr = this.A02;
                int[] iArr = ((C4N6) this).A04;
                while (i2 < i8) {
                    char c2 = cArr[i2];
                    if (c2 > '\u007f' || iArr[c2] != 0) {
                        break;
                    }
                    bArr[i9] = (byte) c2;
                    i2++;
                    i9++;
                }
                this.A01 = i9;
                if (i2 < i8) {
                    int i10 = ((C4N6) this).A00;
                    A0I(this, i8, i2, i9);
                    int iA02 = this.A01;
                    if (i10 == 0) {
                        byte[] bArr2 = this.A02;
                        int[] iArr2 = ((C4N6) this).A04;
                        while (i2 < i8) {
                            int i11 = i2 + 1;
                            char c3 = cArr[i2];
                            if (c3 <= '\u007f') {
                                i6 = iArr2[c3];
                                if (i6 == 0) {
                                    bArr2[iA02] = (byte) c3;
                                    i2 = i11;
                                    iA02++;
                                } else if (i6 > 0) {
                                    i7 = iA02 + 1;
                                    bArr2[iA02] = 92;
                                    iA02 = i7 + 1;
                                    bArr2[i7] = (byte) i6;
                                    i2 = i11;
                                } else {
                                    iA02 = A01(c3, iA02);
                                    i2 = i11;
                                }
                            } else if (c3 <= '\u07ff') {
                                i7 = iA02 + 1;
                                bArr2[iA02] = (byte) ((c3 >> 6) | 192);
                                iA02 = i7 + 1;
                                i6 = (c3 & '?') | 128;
                                bArr2[i7] = (byte) i6;
                                i2 = i11;
                            } else if ((c3 & '\ud800') == 55296 && EnumC38481lV.COMBINE_UNICODE_SURROGATES_IN_UTF8.A00(((C4N7) this).A00) && i11 < i8) {
                                i2 = i11 + 1;
                                iA02 = A00(c3, cArr[i11], iA02);
                            } else {
                                iA02 = A02(c3, iA02);
                                i2 = i11;
                            }
                        }
                    } else {
                        byte[] bArr3 = this.A02;
                        int[] iArr3 = ((C4N6) this).A04;
                        int i12 = ((C4N6) this).A00;
                        while (i2 < i8) {
                            int i13 = i2 + 1;
                            char c4 = cArr[i2];
                            if (c4 <= '\u007f') {
                                i5 = iArr3[c4];
                                if (i5 == 0) {
                                    bArr3[iA02] = (byte) c4;
                                    i2 = i13;
                                    iA02++;
                                } else {
                                    if (i5 > 0) {
                                        i4 = iA02 + 1;
                                        bArr3[iA02] = 92;
                                        iA02 = i4 + 1;
                                        bArr3[i4] = (byte) i5;
                                    }
                                    iA02 = A01(c4, iA02);
                                }
                            } else if (c4 > i12) {
                                iA02 = A01(c4, iA02);
                            } else if (c4 <= '\u07ff') {
                                i4 = iA02 + 1;
                                bArr3[iA02] = (byte) ((c4 >> 6) | 192);
                                iA02 = i4 + 1;
                                i5 = (c4 & '?') | 128;
                                bArr3[i4] = (byte) i5;
                            } else {
                                iA02 = A02(c4, iA02);
                            }
                            i2 = i13;
                        }
                    }
                    this.A01 = iA02;
                }
            }

            @NeverInline
            public static byte[] A0P(C38491lW c38491lW) {
                byte[] bArr = c38491lW._unquotedUTF8Ref;
                if (bArr != null) {
                    return bArr;
                }
                byte[] bArrA01 = C38501lX.A01(c38491lW._value);
                c38491lW._unquotedUTF8Ref = bArrA01;
                return bArrA01;
            }

            @Override // p000X.C4MK
            public void A0e(AnonymousClass447 anonymousClass447) throws IOException {
                byte[] bArr = this.A02;
                int i2 = this.A01;
                C38491lW c38491lW = (C38491lW) anonymousClass447;
                byte[] bArrA0P = A0P(c38491lW);
                int length = bArrA0P.length;
                if (i2 + length > bArr.length) {
                    A0N(A0P(c38491lW));
                } else {
                    System.arraycopy(bArrA0P, 0, bArr, i2, length);
                    this.A01 += length;
                }
            }

            @Override // p000X.C4MK
            public void A0f(AnonymousClass447 anonymousClass447) throws IOException {
                A1M("write a raw (unencoded) value");
                byte[] bArr = this.A02;
                int i2 = this.A01;
                C38491lW c38491lW = (C38491lW) anonymousClass447;
                byte[] bArrA0P = A0P(c38491lW);
                int length = bArrA0P.length;
                if (i2 + length > bArr.length) {
                    A0N(A0P(c38491lW));
                } else {
                    System.arraycopy(bArrA0P, 0, bArr, i2, length);
                    this.A01 += length;
                }
            }

            @Override // p000X.C4MK
            public void A0g(short s) throws IOException {
                A1M("write a number");
                int i2 = this.A01 + 6;
                int i3 = this.A05;
                if (i2 >= i3) {
                    A07();
                }
                if (!((C4N7) this).A03) {
                    this.A01 = C83193tS.A04(this.A02, s, this.A01);
                    return;
                }
                if (this.A01 + 8 >= i3) {
                    A07();
                }
                byte[] bArr = this.A02;
                int i4 = this.A01;
                int i5 = i4 + 1;
                this.A01 = i5;
                byte b = this.A00;
                bArr[i4] = b;
                int iA04 = C83193tS.A04(bArr, s, i5);
                byte[] bArr2 = this.A02;
                this.A01 = iA04 + 1;
                bArr2[iA04] = b;
            }

            @Override // p000X.C4MK
            public final void A0i() throws IOException {
                C83073tD c83073tD = ((C4N7) this).A02;
                if (((C47o) c83073tD).A02 != 1) {
                    A0a(AbstractC10760Rg.A0Z(AbstractC76793hO.A00(111), c83073tD.A04()));
                    throw C0RU.createAndThrow();
                }
                C4MU c4mu = ((C4MK) this).A00;
                if (c4mu != null) {
                    c4mu.DMG(this, ((C47o) c83073tD).A00 + 1);
                } else {
                    A09(this);
                    this.A02[A04(this)] = 93;
                }
                C83073tD c83073tD2 = ((C4N7) this).A02;
                c83073tD2.A01 = null;
                ((C4N7) this).A02 = c83073tD2.A05;
            }

            @Override // p000X.C4MK
            public final void A0j() throws IOException {
                C83073tD c83073tD = ((C4N7) this).A02;
                if (((C47o) c83073tD).A02 != 2) {
                    A0a(AbstractC10760Rg.A0Z(AbstractC76793hO.A00(112), c83073tD.A04()));
                    throw C0RU.createAndThrow();
                }
                C4MU c4mu = ((C4MK) this).A00;
                if (c4mu != null) {
                    c4mu.DMH(this, ((C47o) c83073tD).A00 + 1);
                } else {
                    if (this.A01 >= this.A05) {
                        A07();
                    }
                    byte[] bArr = this.A02;
                    int i2 = this.A01;
                    this.A01 = i2 + 1;
                    bArr[i2] = 125;
                }
                C83073tD c83073tD2 = ((C4N7) this).A02;
                c83073tD2.A01 = null;
                ((C4N7) this).A02 = c83073tD2.A05;
            }

            @Override // p000X.C4MK
            public void A0k() throws IOException {
                A1M(AbstractC76793hO.A00(699));
                A08();
            }

            @Override // p000X.C4MK
            public final void A0l() throws IOException {
                A1M("start an array");
                C83073tD c83073tDA08 = ((C4N7) this).A02.A08();
                ((C4N7) this).A02 = c83073tDA08;
                ((C4N6) this).A05.A00(((C47o) c83073tDA08).A01);
                C4MU c4mu = ((C4MK) this).A00;
                if (c4mu != null) {
                    c4mu.DMZ(this);
                } else {
                    A09(this);
                    this.A02[A04(this)] = 91;
                }
            }

            @Override // p000X.C4MK
            public final void A0m() throws IOException {
                A1M("start an object");
                C83073tD c83073tDA09 = ((C4N7) this).A02.A09();
                ((C4N7) this).A02 = c83073tDA09;
                ((C4N6) this).A05.A00(((C47o) c83073tDA09).A01);
                C4MU c4mu = ((C4MK) this).A00;
                if (c4mu != null) {
                    c4mu.DMa(this);
                    return;
                }
                if (this.A01 >= this.A05) {
                    A07();
                }
                byte[] bArr = this.A02;
                int i2 = this.A01;
                this.A01 = i2 + 1;
                bArr[i2] = 123;
            }

            @Override // p000X.C4MK
            public void A0n(char c2) throws IOException {
                int iA04;
                byte b;
                if (this.A01 + 3 >= this.A05) {
                    A07();
                }
                byte[] bArr = this.A02;
                if (c2 <= '\u007f') {
                    iA04 = A04(this);
                    b = (byte) c2;
                } else {
                    if (c2 >= '\u0800') {
                        A06(null, c2, 0, 0);
                        return;
                    }
                    int i2 = this.A01;
                    iA04 = i2 + 1;
                    this.A01 = iA04;
                    bArr[i2] = (byte) ((c2 >> 6) | 192);
                    this.A01 = iA04 + 1;
                    b = (byte) ((c2 & '?') | 128);
                }
                bArr[iA04] = b;
            }

            @Override // p000X.C4MK
            public void A0o(double d) throws IOException {
                if (!((C4N7) this).A03) {
                    String[] strArr = C83193tS.A04;
                    if (!(!AbstractC114125Xe.A00(d)) || !EnumC38481lV.QUOTE_NON_NUMERIC_NUMBERS.A00(((C4N7) this).A00)) {
                        A1M("write a number");
                        A18(C83193tS.A0A(d, A0d(EnumC38481lV.USE_FAST_DOUBLE_WRITER)));
                        return;
                    }
                }
                A1A(C83193tS.A0A(d, A0d(EnumC38481lV.USE_FAST_DOUBLE_WRITER)));
            }

            @Override // p000X.C4MK
            public void A0p(float f) throws IOException {
                if (!((C4N7) this).A03) {
                    String[] strArr = C83193tS.A04;
                    if ((!Float.isInfinite(f) && !Float.isNaN(f)) || !EnumC38481lV.QUOTE_NON_NUMERIC_NUMBERS.A00(((C4N7) this).A00)) {
                        A1M("write a number");
                        A18(C83193tS.A0B(f, A0d(EnumC38481lV.USE_FAST_DOUBLE_WRITER)));
                        return;
                    }
                }
                A1A(C83193tS.A0B(f, A0d(EnumC38481lV.USE_FAST_DOUBLE_WRITER)));
            }

            @Override // p000X.C4MK
            public void A0q(int i2) throws IOException {
                A1M("write a number");
                int i3 = this.A01 + 11;
                int i4 = this.A05;
                if (i3 >= i4) {
                    A07();
                }
                if (!((C4N7) this).A03) {
                    this.A01 = C83193tS.A04(this.A02, i2, this.A01);
                    return;
                }
                if (this.A01 + 13 >= i4) {
                    A07();
                }
                byte[] bArr = this.A02;
                int i5 = this.A01;
                int i6 = i5 + 1;
                this.A01 = i6;
                byte b = this.A00;
                bArr[i5] = b;
                int iA04 = C83193tS.A04(bArr, i2, i6);
                byte[] bArr2 = this.A02;
                this.A01 = iA04 + 1;
                bArr2[iA04] = b;
            }

            @Override // p000X.C4MK
            public void A0u(long j) throws IOException {
                A1M("write a number");
                if (!((C4N7) this).A03) {
                    if (this.A01 + 21 >= this.A05) {
                        A07();
                    }
                    this.A01 = C83193tS.A07(this.A02, this.A01, j);
                    return;
                }
                if (this.A01 + 23 >= this.A05) {
                    A07();
                }
                byte[] bArr = this.A02;
                int i2 = this.A01;
                int i3 = i2 + 1;
                this.A01 = i3;
                byte b = this.A00;
                bArr[i2] = b;
                int iA07 = C83193tS.A07(bArr, i3, j);
                byte[] bArr2 = this.A02;
                this.A01 = iA07 + 1;
                bArr2[iA07] = b;
            }

            /* JADX WARN: Code restructure failed: missing block: B:49:0x00f5, code lost:
            
                if (r7 > 0) goto L50;
             */
            @Override // p000X.C4MK
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void A0v(C38301lD c38301lD, InputStream inputStream, int i2) throws IOException {
                A1M(AbstractC76793hO.A00(240));
                int i3 = this.A01;
                int i4 = this.A05;
                if (i3 >= i4) {
                    A07();
                }
                byte[] bArr = this.A02;
                int iA04 = A04(this);
                byte b = this.A00;
                bArr[iA04] = b;
                C39321nI c39321nI2 = ((C4N7) this).A05;
                byte[] bArrA05 = c39321nI2.A05();
                try {
                    if (i2 >= 0) {
                        int i5 = i2;
                        int i6 = i4 - 6;
                        int i7 = 2;
                        int iA03 = c38301lD._maxLineLength >> 2;
                        int i8 = -3;
                        int i9 = 0;
                        int iA05 = 0;
                        while (true) {
                            if (i5 <= 2) {
                                if (i5 > 0) {
                                    break;
                                }
                            } else {
                                if (i9 > i8) {
                                    iA05 = A05(inputStream, bArrA05, i9, iA05, i5);
                                    i9 = 0;
                                    if (iA05 < 3) {
                                        break;
                                    } else {
                                        i8 = iA05 - 3;
                                    }
                                }
                                if (this.A01 > i6) {
                                    A07();
                                }
                                int i10 = i9 + 1;
                                int i11 = bArrA05[i9] << 8;
                                int i12 = i10 + 1;
                                i9 = i12 + 1;
                                i5 -= 3;
                                iA03 = A03(c38301lD, this, (((bArrA05[i10] & 255) | i11) << 8) | (bArrA05[i12] & 255), iA03);
                            }
                        }
                        int iA052 = A05(inputStream, bArrA05, i9, iA05, i5);
                        if (iA052 > 0) {
                            if (this.A01 > i6) {
                                A07();
                            }
                            int i13 = bArrA05[0] << 16;
                            if (1 < iA052) {
                                i13 |= (bArrA05[1] & 255) << 8;
                            } else {
                                i7 = 1;
                            }
                            this.A01 = c38301lD.A02(i13, this.A02, i7, this.A01);
                            i5 -= i7;
                        }
                        A0a(AbstractC10760Rg.A0q(AbstractC76793hO.A00(StringTreeSet.OFFSET_BASE_ENCODING), AbstractC76793hO.A00(105), ")", i5, i2));
                        throw C0RU.createAndThrow();
                    }
                    int i14 = i4 - 6;
                    int i15 = 2;
                    int iA032 = c38301lD._maxLineLength >> 2;
                    int i16 = 0;
                    int iA053 = 0;
                    while (true) {
                        iA053 = A05(inputStream, bArrA05, i16, iA053, bArrA05.length);
                        if (iA053 < 3) {
                            break;
                        }
                        int i17 = iA053 - 3;
                        i16 = 0;
                        do {
                            if (this.A01 > i14) {
                                A07();
                            }
                            int i18 = i16 + 1;
                            int i19 = bArrA05[i16] << 8;
                            int i20 = i18 + 1;
                            i16 = i20 + 1;
                            iA032 = A03(c38301lD, this, (((bArrA05[i18] & 255) | i19) << 8) | (bArrA05[i20] & 255), iA032);
                        } while (i16 <= i17);
                    }
                    if (iA053 > 0) {
                        if (this.A01 > i14) {
                            A07();
                        }
                        int i21 = bArrA05[0] << 16;
                        if (1 < iA053) {
                            i21 |= (bArrA05[1] & 255) << 8;
                        } else {
                            i15 = 1;
                        }
                        this.A01 = c38301lD.A02(i21, this.A02, i15, this.A01);
                    }
                    c39321nI2.A01(bArrA05);
                    if (this.A01 >= i4) {
                        A07();
                    }
                    A0H(this, b);
                } catch (Throwable th) {
                    c39321nI2.A01(bArrA05);
                    throw th;
                }
            }

            @Override // p000X.C4MK
            public void A0w(C38301lD c38301lD, byte[] bArr, int i2, int i3) throws IOException {
                byte[] bArr2;
                A1N(bArr, i2, i3);
                A1M(AbstractC76793hO.A00(240));
                int i4 = this.A01;
                int i5 = this.A05;
                if (i4 >= i5) {
                    A07();
                }
                byte[] bArr3 = this.A02;
                int i6 = this.A01;
                int iA02 = i6 + 1;
                this.A01 = iA02;
                byte b = this.A00;
                bArr3[i6] = b;
                int i7 = i3 + i2;
                int i8 = i7 - 3;
                int i9 = i5 - 6;
                int i10 = c38301lD._maxLineLength;
                loop0: while (true) {
                    int i11 = i10 >> 2;
                    while (i2 <= i8) {
                        if (iA02 > i9) {
                            A07();
                        }
                        int i12 = i2 + 1;
                        int i13 = i12 + 1;
                        int i14 = ((bArr[i2] << 8) | (bArr[i12] & 255)) << 8;
                        i2 = i13 + 1;
                        int i15 = i14 | (bArr[i13] & 255);
                        bArr2 = this.A02;
                        iA02 = c38301lD.A04(bArr2, i15, this.A01);
                        this.A01 = iA02;
                        i11--;
                        if (i11 <= 0) {
                            break;
                        }
                    }
                    int i16 = iA02 + 1;
                    this.A01 = i16;
                    bArr2[iA02] = 92;
                    iA02 = i16 + 1;
                    this.A01 = iA02;
                    bArr2[i16] = 110;
                    i10 = c38301lD._maxLineLength;
                }
                int i17 = i7 - i2;
                if (i17 > 0) {
                    if (iA02 > i9) {
                        A07();
                    }
                    int i18 = i2 + 1;
                    int i19 = bArr[i2] << 16;
                    if (i17 == 2) {
                        i19 |= (bArr[i18] & 255) << 8;
                    }
                    iA02 = c38301lD.A02(i19, this.A02, i17, this.A01);
                    this.A01 = iA02;
                }
                if (iA02 >= i5) {
                    A07();
                }
                A0H(this, b);
            }

            @Override // p000X.C4MK
            public void A0y(AnonymousClass447 anonymousClass447) throws IOException {
                C4MU c4mu = ((C4MK) this).A00;
                C83073tD c83073tD = ((C4N7) this).A02;
                if (c4mu != null) {
                    C38491lW c38491lW = (C38491lW) anonymousClass447;
                    int iA07 = c83073tD.A07(c38491lW._value);
                    if (iA07 != 4) {
                        C4MU c4mu2 = ((C4MK) this).A00;
                        if (iA07 == 1) {
                            c4mu2.DMT(this);
                        } else {
                            c4mu2.ABE(this);
                        }
                        boolean z = ((C4N6) this).A02;
                        if (!z) {
                            A09(this);
                            this.A02[A04(this)] = this.A00;
                        }
                        int iA8l = anonymousClass447.A8l(this.A02, this.A01);
                        if (iA8l < 0) {
                            byte[] bArrA02 = c38491lW._quotedUTF8Ref;
                            if (bArrA02 == null) {
                                bArrA02 = C38491lW.A01.A02(c38491lW._value);
                                c38491lW._quotedUTF8Ref = bArrA02;
                            }
                            A0N(bArrA02);
                        } else {
                            this.A01 += iA8l;
                        }
                        if (z) {
                            return;
                        }
                        A09(this);
                        this.A02[A04(this)] = this.A00;
                        return;
                    }
                } else {
                    C38491lW c38491lW2 = (C38491lW) anonymousClass447;
                    int iA072 = c83073tD.A07(c38491lW2._value);
                    if (iA072 != 4) {
                        if (iA072 == 1) {
                            A09(this);
                            this.A02[A04(this)] = 44;
                        }
                        if (((C4N6) this).A02) {
                            int iA8l2 = anonymousClass447.A8l(this.A02, this.A01);
                            if (iA8l2 >= 0) {
                                this.A01 += iA8l2;
                                return;
                            }
                            byte[] bArrA022 = c38491lW2._quotedUTF8Ref;
                            if (bArrA022 == null) {
                                bArrA022 = C38491lW.A01.A02(c38491lW2._value);
                                c38491lW2._quotedUTF8Ref = bArrA022;
                            }
                            A0N(bArrA022);
                            return;
                        }
                        int i2 = this.A01;
                        int i3 = this.A05;
                        if (i2 >= i3) {
                            A07();
                        }
                        byte[] bArr = this.A02;
                        int i4 = this.A01;
                        int i5 = i4 + 1;
                        this.A01 = i5;
                        byte b = this.A00;
                        bArr[i4] = b;
                        int iA8l3 = anonymousClass447.A8l(bArr, i5);
                        if (iA8l3 < 0) {
                            byte[] bArrA023 = c38491lW2._quotedUTF8Ref;
                            if (bArrA023 == null) {
                                bArrA023 = C38491lW.A01.A02(c38491lW2._value);
                                c38491lW2._quotedUTF8Ref = bArrA023;
                            }
                            A0N(bArrA023);
                        } else {
                            this.A01 += iA8l3;
                        }
                        if (this.A01 >= i3) {
                            A07();
                        }
                        A0H(this, b);
                        return;
                    }
                }
                A0a(AbstractC76793hO.A00(19));
                throw C0RU.createAndThrow();
            }

            @Override // p000X.C4MK
            public final void A0z(AnonymousClass447 anonymousClass447) throws IOException {
                A1M("write a string");
                int i2 = this.A01;
                int i3 = this.A05;
                if (i2 >= i3) {
                    A07();
                }
                byte[] bArr = this.A02;
                int i4 = this.A01;
                int i5 = i4 + 1;
                this.A01 = i5;
                byte b = this.A00;
                bArr[i4] = b;
                int iA8l = anonymousClass447.A8l(bArr, i5);
                if (iA8l < 0) {
                    C38491lW c38491lW = (C38491lW) anonymousClass447;
                    byte[] bArrA02 = c38491lW._quotedUTF8Ref;
                    if (bArrA02 == null) {
                        bArrA02 = C38491lW.A01.A02(c38491lW._value);
                        c38491lW._quotedUTF8Ref = bArrA02;
                    }
                    A0N(bArrA02);
                } else {
                    this.A01 += iA8l;
                }
                if (this.A01 >= i3) {
                    A07();
                }
                A0H(this, b);
            }

            @Override // p000X.C4MK
            public final void A12(Object obj) throws IOException {
                A1M("start an array");
                C83073tD c83073tDA0A = ((C4N7) this).A02.A0A(obj);
                ((C4N7) this).A02 = c83073tDA0A;
                ((C4N6) this).A05.A00(((C47o) c83073tDA0A).A01);
                C4MU c4mu = ((C4MK) this).A00;
                if (c4mu != null) {
                    c4mu.DMZ(this);
                } else {
                    A09(this);
                    this.A02[A04(this)] = 91;
                }
            }

            @Override // p000X.C4MK
            public void A13(Object obj) throws IOException {
                A1M("start an object");
                C83073tD c83073tDA0B = ((C4N7) this).A02.A0B(obj);
                ((C4N6) this).A05.A00(((C47o) c83073tDA0B).A01);
                ((C4N7) this).A02 = c83073tDA0B;
                C4MU c4mu = ((C4MK) this).A00;
                if (c4mu != null) {
                    c4mu.DMa(this);
                } else {
                    A09(this);
                    this.A02[A04(this)] = 123;
                }
            }

            @Override // p000X.C4MK
            public void A14(Object obj, int i2) throws IOException {
                A1M("start an array");
                C83073tD c83073tDA0A = ((C4N7) this).A02.A0A(obj);
                ((C4N7) this).A02 = c83073tDA0A;
                ((C4N6) this).A05.A00(((C47o) c83073tDA0A).A01);
                C4MU c4mu = ((C4MK) this).A00;
                if (c4mu != null) {
                    c4mu.DMZ(this);
                } else {
                    A09(this);
                    this.A02[A04(this)] = 91;
                }
            }

            @Override // p000X.C4MK
            public void A15(Object obj, int i2) {
                A13(obj);
            }

            /* JADX WARN: Removed duplicated region for block: B:59:0x00c2  */
            @Override // p000X.C4MK
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void A16(String str) throws IOException {
                int i2;
                byte b;
                C4MU c4mu = ((C4MK) this).A00;
                int iA07 = ((C4N7) this).A02.A07(str);
                if (c4mu != null) {
                    if (iA07 != 4) {
                        C4MU c4mu2 = ((C4MK) this).A00;
                        if (iA07 == 1) {
                            c4mu2.DMT(this);
                        } else {
                            c4mu2.ABE(this);
                        }
                        int i3 = 0;
                        if (((C4N6) this).A02) {
                            A0M(str, false);
                            return;
                        }
                        int length = str.length();
                        if (length > this.A04) {
                            A0M(str, true);
                            return;
                        }
                        int i4 = this.A01;
                        i2 = this.A05;
                        if (i4 >= i2) {
                            A07();
                        }
                        byte[] bArr = this.A02;
                        int iA04 = A04(this);
                        b = this.A00;
                        bArr[iA04] = b;
                        str.getChars(0, length, this.A03, 0);
                        int i5 = this.A06;
                        if (length <= i5) {
                            if (this.A01 + length > i2) {
                                A07();
                            }
                            A0O(this.A03, 0, length);
                        } else {
                            char[] cArr = this.A03;
                            do {
                                int iMin = Math.min(i5, length);
                                if (this.A01 + iMin > i2) {
                                    A07();
                                }
                                A0O(cArr, i3, iMin);
                                i3 += iMin;
                                length -= iMin;
                            } while (length > 0);
                        }
                        if (this.A01 >= i2) {
                            A07();
                        }
                        byte[] bArr2 = this.A02;
                        int i6 = this.A01;
                        this.A01 = i6 + 1;
                        bArr2[i6] = b;
                        return;
                    }
                    A0a(AbstractC76793hO.A00(19));
                    throw C0RU.createAndThrow();
                }
                if (iA07 != 4) {
                    if (iA07 == 1) {
                        if (this.A01 >= this.A05) {
                            A07();
                        }
                        byte[] bArr3 = this.A02;
                        int i7 = this.A01;
                        this.A01 = i7 + 1;
                        bArr3[i7] = 44;
                    }
                    if (((C4N6) this).A02) {
                        A0M(str, false);
                        return;
                    }
                    int length2 = str.length();
                    if (length2 > this.A04) {
                        A0M(str, true);
                        return;
                    }
                    int i8 = this.A01;
                    i2 = this.A05;
                    if (i8 >= i2) {
                        A07();
                    }
                    byte[] bArr4 = this.A02;
                    int i9 = this.A01;
                    int i10 = i9 + 1;
                    this.A01 = i10;
                    b = this.A00;
                    bArr4[i9] = b;
                    int i11 = this.A06;
                    if (length2 <= i11) {
                        if (i10 + length2 > i2) {
                            A07();
                        }
                        A0L(str, 0, length2);
                    } else {
                        int i12 = 0;
                        do {
                            int iMin2 = Math.min(i11, length2);
                            if (this.A01 + iMin2 > i2) {
                                A07();
                            }
                            A0L(str, i12, iMin2);
                            i12 += iMin2;
                            length2 -= iMin2;
                        } while (length2 > 0);
                    }
                    if (this.A01 >= i2) {
                    }
                    byte[] bArr22 = this.A02;
                    int i62 = this.A01;
                    this.A01 = i62 + 1;
                    bArr22[i62] = b;
                    return;
                }
                A0a(AbstractC76793hO.A00(19));
                throw C0RU.createAndThrow();
            }

            @Override // p000X.C4MK
            public void A17(String str) throws IOException {
                A1M("write a number");
                if (str == null) {
                    A08();
                } else if (((C4N7) this).A03) {
                    A0K(str);
                } else {
                    A18(str);
                }
            }

            @Override // p000X.C4MK
            public void A18(String str) throws IOException {
                int i2;
                char c2;
                int length = str.length();
                char[] cArr = this.A03;
                int length2 = cArr.length;
                if (length <= length2) {
                    str.getChars(0, length, cArr, 0);
                    A1E(cArr, length);
                    return;
                }
                int i3 = 0;
                if (((length - length) | length | length) < 0) {
                    Integer numValueOf = Integer.valueOf(length);
                    A0a(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `String` of length %d", 0, numValueOf, numValueOf));
                    throw C0RU.createAndThrow();
                }
                int i4 = this.A05;
                int iMin = Math.min(length2, (i4 >> 2) + (i4 >> 4));
                int i5 = iMin * 3;
                do {
                    int iMin2 = Math.min(iMin, length);
                    str.getChars(i3, i3 + iMin2, cArr, 0);
                    if (this.A01 + i5 > i4) {
                        A07();
                    }
                    if (iMin2 > 1 && (c2 = cArr[iMin2 - 1]) >= '\ud800' && c2 <= '\udbff') {
                        iMin2 = i2;
                    }
                    int iA06 = 0;
                    while (iA06 < iMin2) {
                        do {
                            char c3 = cArr[iA06];
                            if (c3 > '\u007f') {
                                iA06++;
                                if (c3 < '\u0800') {
                                    A0J(this, this.A02, c3);
                                } else {
                                    iA06 = A06(cArr, c3, iA06, iMin2);
                                }
                            } else {
                                this.A02[A04(this)] = (byte) c3;
                                iA06++;
                            }
                        } while (iA06 < iMin2);
                    }
                    i3 += iMin2;
                    length -= iMin2;
                } while (length > 0);
            }

            @Override // p000X.C4MK
            public void A1A(String str) throws IOException {
                A1M("write a string");
                if (str == null) {
                    A08();
                    return;
                }
                int length = str.length();
                if (length > this.A06) {
                    A0M(str, true);
                    return;
                }
                int i2 = this.A01 + length;
                int i3 = this.A05;
                if (i2 >= i3) {
                    A07();
                }
                byte[] bArr = this.A02;
                int i4 = this.A01;
                this.A01 = i4 + 1;
                byte b = this.A00;
                bArr[i4] = b;
                A0L(str, 0, length);
                if (this.A01 >= i3) {
                    A07();
                }
                byte[] bArr2 = this.A02;
                int i5 = this.A01;
                this.A01 = i5 + 1;
                bArr2[i5] = b;
            }

            @Override // p000X.C4MK
            public void A1B(BigDecimal bigDecimal) throws IOException {
                A1M("write a number");
                if (bigDecimal == null) {
                    A08();
                    return;
                }
                boolean z = ((C4N7) this).A03;
                String strA1K = A1K(bigDecimal);
                if (z) {
                    A0K(strA1K);
                } else {
                    A18(strA1K);
                }
            }

            @Override // p000X.C4MK
            public void A1C(BigInteger bigInteger) throws IOException {
                A1M("write a number");
                if (bigInteger == null) {
                    A08();
                    return;
                }
                boolean z = ((C4N7) this).A03;
                String string = bigInteger.toString();
                if (z) {
                    A0K(string);
                } else {
                    A18(string);
                }
            }

            @Override // p000X.C4MK
            public void A1D(boolean z) throws IOException {
                A1M(AbstractC76793hO.A00(698));
                if (this.A01 + 5 >= this.A05) {
                    A07();
                }
                byte[] bArr = z ? A0C : A0A;
                int length = bArr.length;
                System.arraycopy(bArr, 0, this.A02, this.A01, length);
                this.A01 += length;
            }

            @Override // p000X.C4MK
            public final void A1E(char[] cArr, int i2) throws IOException {
                int iA06 = 0;
                A1O(cArr, i2);
                int i3 = i2 + i2 + i2;
                int i4 = this.A01 + i3;
                int i5 = this.A05;
                if (i4 > i5) {
                    if (i5 < i3) {
                        byte[] bArr = this.A02;
                        while (iA06 < i2) {
                            do {
                                char c2 = cArr[iA06];
                                if (c2 > '\u007f') {
                                    if (this.A01 + 3 >= i5) {
                                        A07();
                                    }
                                    int i6 = iA06 + 1;
                                    char c3 = cArr[iA06];
                                    if (c3 < '\u0800') {
                                        A0J(this, bArr, c3);
                                        iA06 = i6;
                                    } else {
                                        iA06 = A06(cArr, c3, i6, i2);
                                    }
                                } else {
                                    if (this.A01 >= i5) {
                                        A07();
                                    }
                                    bArr[A04(this)] = (byte) c2;
                                    iA06++;
                                }
                            } while (iA06 < i2);
                            return;
                        }
                        return;
                    }
                    A07();
                }
                while (iA06 < i2) {
                    do {
                        char c4 = cArr[iA06];
                        if (c4 > '\u007f') {
                            iA06++;
                            if (c4 < '\u0800') {
                                A0J(this, this.A02, c4);
                            } else {
                                iA06 = A06(cArr, c4, iA06, i2);
                            }
                        } else {
                            this.A02[A04(this)] = (byte) c4;
                            iA06++;
                        }
                    } while (iA06 < i2);
                    return;
                }
            }

            @Override // p000X.C4MK
            public void A1F(char[] cArr, int i2, int i3) throws IOException {
                A1M("write a string");
                int i4 = this.A01;
                int i5 = this.A05;
                if (i4 >= i5) {
                    A07();
                }
                byte[] bArr = this.A02;
                int i6 = this.A01;
                int i7 = i6 + 1;
                this.A01 = i7;
                byte b = this.A00;
                bArr[i6] = b;
                int i8 = this.A06;
                if (i3 <= i8) {
                    if (i7 + i3 > i5) {
                        A07();
                    }
                    A0O(cArr, i2, i3);
                } else {
                    do {
                        int iMin = Math.min(i8, i3);
                        if (this.A01 + iMin > i5) {
                            A07();
                        }
                        A0O(cArr, i2, iMin);
                        i2 += iMin;
                        i3 -= iMin;
                    } while (i3 > 0);
                }
                if (this.A01 >= i5) {
                    A07();
                }
                A0H(this, b);
            }

            @Override // p000X.C4N7
            public final void A1M(String str) throws IOException {
                byte b;
                int iA06 = ((C4N7) this).A02.A06();
                if (((C4MK) this).A00 != null) {
                    A1Q(str, iA06);
                    return;
                }
                if (iA06 == 1) {
                    b = 44;
                } else {
                    if (iA06 != 2) {
                        if (iA06 != 3) {
                            if (iA06 == 5) {
                                A1P(str);
                                throw C0RU.createAndThrow();
                            }
                            return;
                        }
                        AnonymousClass447 anonymousClass447 = ((C4N6) this).A01;
                        if (anonymousClass447 != null) {
                            byte[] bArrA0P = A0P((C38491lW) anonymousClass447);
                            if (bArrA0P.length > 0) {
                                A0N(bArrA0P);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    b = 58;
                }
                if (this.A01 >= this.A05) {
                    A07();
                }
                byte[] bArr = this.A02;
                int i2 = this.A01;
                this.A01 = i2 + 1;
                bArr[i2] = b;
            }

            @Override // p000X.C4N7, p000X.C4MK, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                super.close();
                try {
                    if (this.A02 != null && A0d(EnumC38481lV.AUTO_CLOSE_JSON_CONTENT)) {
                        while (true) {
                            int i2 = A0h().A02;
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    break;
                                } else {
                                    A0j();
                                }
                            } else {
                                A0i();
                            }
                        }
                    }
                    A07();
                    e = null;
                } catch (IOException e) {
                    e = e;
                }
                this.A01 = 0;
                OutputStream outputStream2 = this.A07;
                if (outputStream2 != null) {
                    try {
                        if (((C4N7) this).A05.A0E || A0d(EnumC38481lV.AUTO_CLOSE_TARGET)) {
                            outputStream2.close();
                        } else if (A0d(EnumC38481lV.FLUSH_PASSED_TO_STREAM)) {
                            outputStream2.flush();
                        }
                    } catch (IOException | RuntimeException e2) {
                        if (e != null) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e2, e);
                        }
                        throw e2;
                    }
                }
                byte[] bArr = this.A02;
                if (bArr != null) {
                    this.A02 = null;
                    ((C4N7) this).A05.A03(bArr);
                }
                char[] cArr = this.A03;
                if (cArr != null) {
                    this.A03 = null;
                    ((C4N7) this).A05.A04(cArr);
                }
                if (e != null) {
                    throw e;
                }
            }

            @Override // p000X.C4N7, p000X.C4MK, java.io.Flushable
            public void flush() throws IOException {
                A07();
                OutputStream outputStream2 = this.A07;
                if (outputStream2 == null || !A0d(EnumC38481lV.FLUSH_PASSED_TO_STREAM)) {
                    return;
                }
                outputStream2.flush();
            }
        };
        int i2 = this._maximumNonEscapedChar;
        if (i2 > 0) {
            c4n6.A00 = i2;
        }
        AnonymousClass447 anonymousClass447 = this._rootValueSeparator;
        if (anonymousClass447 != A03) {
            c4n6.A01 = anonymousClass447;
        }
        List list = this._generatorDecorators;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("decorate");
            }
        }
        return c4n6;
    }

    public C4MK A0A(C39321nI c39321nI, Writer writer) {
        C83053tB c83053tB = new C83053tB(this._objectCodec, c39321nI, writer, this._quoteChar, this._generatorFeatures);
        int i = this._maximumNonEscapedChar;
        if (i > 0) {
            ((C4N6) c83053tB).A00 = i;
        }
        AnonymousClass447 anonymousClass447 = this._rootValueSeparator;
        if (anonymousClass447 != A03) {
            ((C4N6) c83053tB).A01 = anonymousClass447;
        }
        List list = this._generatorDecorators;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("decorate");
            }
        }
        return c83053tB;
    }

    public C4MK A0B(OutputStream outputStream) {
        return A0C(outputStream, C0RG.A00);
    }

    public C4MK A0C(OutputStream outputStream, Integer num) {
        C39321nI c39321nIA07 = A07(A06(outputStream), false);
        c39321nIA07.A00 = num;
        return A09(c39321nIA07, outputStream);
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x014b: IGET (r0 I:boolean) = (r15 I:X.1nI) X.1nI.A0E boolean, block:B:173:0x014b */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x014f: INVOKE (r2 I:java.io.InputStream) VIRTUAL call: java.io.InputStream.close():void A[Catch: Exception -> 0x0153, MD:():void throws java.io.IOException (c), TRY_ENTER], block:B:175:0x014f */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00a0 A[PHI: r0
      0x00a0: PHI (r0v39 int) = (r0v38 int), (r0v40 int) binds: [B:115:0x0064, B:121:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00c9 A[Catch: IOException | RuntimeException -> 0x014a, TryCatch #1 {IOException | RuntimeException -> 0x014a, blocks: (B:97:0x0000, B:99:0x0008, B:105:0x002e, B:107:0x0036, B:112:0x003f, B:118:0x006a, B:155:0x00d3, B:158:0x00db, B:159:0x00dd, B:161:0x00e1, B:163:0x00e9, B:165:0x011e, B:122:0x0073, B:154:0x00d0, B:125:0x007c, B:127:0x0080, B:129:0x0086, B:170:0x013c, B:170:0x013c, B:171:0x0149, B:171:0x0149, B:132:0x008e, B:149:0x00c3, B:151:0x00c9, B:153:0x00cd, B:157:0x00d9, B:137:0x009d, B:145:0x00ad, B:147:0x00b5, B:148:0x00b8, B:156:0x00d6, B:167:0x0132), top: B:182:0x0000 }] */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.1nI] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC78133k5 A0D(C39321nI c39321nI, InputStream inputStream) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ?? r15;
        InputStream inputStreamClose;
        Integer num;
        boolean z;
        int i;
        int i2;
        String str;
        int i3;
        try {
            byte[] bArr = c39321nI.A02;
            if (bArr != null) {
                C39321nI.A00(bArr);
                throw C0RU.createAndThrow();
            }
            byte[] bArrA02 = c39321nI.A0D.A02(0, 0);
            c39321nI.A02 = bArrA02;
            int i4 = 0;
            int i5 = 0;
            int i6 = this._parserFeatures;
            AbstractC91914Qt abstractC91914Qt = this._objectCodec;
            C38521lZ c38521lZ = this.A01;
            C38581lf c38581lf = this.A00;
            int i7 = this._factoryFeatures;
            if (EnumC38451lS.CHARSET_DETECTION.AQn(i7)) {
                int i8 = 0;
                while (i8 < 4) {
                    if (inputStream == null || (i3 = inputStream.read(bArrA02, i5, bArrA02.length - i5)) < 1) {
                        z = false;
                        break;
                    }
                    i5 += i3;
                    i8 += i3;
                }
                z = true;
                if (z) {
                    int i9 = (bArrA02[3] & 255) | (bArrA02[0] << 24) | ((bArrA02[1] & 255) << 16) | ((bArrA02[2] & 255) << 8);
                    if (i9 != -16842752) {
                        int i10 = 4;
                        if (i9 == -131072) {
                            i4 = i10;
                            if (i10 != 2) {
                                num = C0RG.A0Y;
                                c39321nI.A00 = num;
                            }
                            c39321nI.A00 = num;
                        } else {
                            if (i9 == 65279) {
                                i4 = 4;
                            } else if (i9 != 65534) {
                                i = i9 >>> 16;
                                i10 = 2;
                                if (i == 65279) {
                                    i4 = 2;
                                    num = C0RG.A01;
                                    c39321nI.A00 = num;
                                } else {
                                    if (i != 65534) {
                                        if ((i9 >>> 8) == 15711167) {
                                            i4 = 3;
                                            c39321nI.A00 = num;
                                        } else if ((i9 >> 8) != 0) {
                                            if ((16777215 & i9) != 0) {
                                                if (((-16711681) & i9) == 0) {
                                                    str = "3412";
                                                } else {
                                                    if ((i9 & (-65281)) == 0) {
                                                        str = "2143";
                                                    }
                                                    if ((65280 & i) != 0) {
                                                        num = (i & 255) == 0 ? C0RG.A0C : C0RG.A00;
                                                        c39321nI.A00 = num;
                                                    }
                                                    num = C0RG.A01;
                                                    c39321nI.A00 = num;
                                                }
                                            }
                                        }
                                    }
                                    num = C0RG.A0Y;
                                    c39321nI.A00 = num;
                                }
                            } else {
                                str = "2143";
                            }
                            num = C0RG.A0N;
                            c39321nI.A00 = num;
                        }
                    } else {
                        str = "3412";
                    }
                    throw new CharConversionException(AbstractC10760Rg.A0k("Unsupported UCS-4 endianness (", str, ") detected"));
                }
                int i11 = i5;
                while (i11 < 2) {
                    if (inputStream == null || (i2 = inputStream.read(bArrA02, i5, bArrA02.length - i5)) < 1) {
                        break;
                    }
                    i5 += i2;
                    i11 += i2;
                }
                i = (bArrA02[1] & 255) | ((bArrA02[0] & 255) << 8);
                if ((65280 & i) != 0) {
                }
                num = C0RG.A01;
                c39321nI.A00 = num;
            } else {
                num = C0RG.A00;
            }
            if (num == C0RG.A00 && EnumC38451lS.CANONICALIZE_FIELD_NAMES.AQn(i7)) {
                return new C82673sV(abstractC91914Qt, c39321nI, new C38521lZ((C38531la) c38521lZ.A0D.get(), c38521lZ, c38521lZ.A0A, EnumC38451lS.INTERN_FIELD_NAMES.AQn(i7), EnumC38451lS.FAIL_ON_SYMBOL_HASH_OVERFLOW.AQn(i7)), inputStream, bArrA02, i6, i4, i5, i4, true);
            }
            int i12 = AbstractC39331nJ.A08;
            return new C39361nM(abstractC91914Qt, c39321nI, c38581lf.A00(), A00(c39321nI, inputStream, bArrA02, i5, i4), i6);
        } catch (IOException | RuntimeException e) {
            if (r15.A0E) {
                try {
                    inputStreamClose.close();
                } catch (Exception e2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e2);
                }
            }
            r15.close();
            throw e;
        }
    }

    public AbstractC78133k5 A0E(C39321nI c39321nI, Reader reader) {
        int i = AbstractC39331nJ.A08;
        return new C39361nM(this._objectCodec, c39321nI, this.A00.A00(), reader, this._parserFeatures);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x00d9, code lost:
    
        if ((r3 & (-65281)) == 0) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00b5 A[PHI: r6
      0x00b5: PHI (r6v2 int) = (r6v0 int), (r6v6 int) binds: [B:90:0x00b3, B:111:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC78133k5 A0F(C39321nI c39321nI, byte[] bArr, int i) throws CharConversionException {
        Integer num;
        int i2;
        String str;
        int i3 = 0;
        int i4 = this._parserFeatures;
        AbstractC91914Qt abstractC91914Qt = this._objectCodec;
        C38521lZ c38521lZ = this.A01;
        C38581lf c38581lf = this.A00;
        int i5 = this._factoryFeatures;
        if (EnumC38451lS.CHARSET_DETECTION.AQn(i5)) {
            if (i >= 4) {
                int i6 = 2;
                int i7 = (bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
                if (i7 == -16842752) {
                    str = "3412";
                } else {
                    if (i7 != -131072) {
                        if (i7 != 65279) {
                            if (i7 != 65534) {
                                i2 = i7 >>> 16;
                                if (i2 == 65279) {
                                    i3 = 2;
                                    num = C0RG.A01;
                                    c39321nI.A00 = num;
                                } else {
                                    if (i2 != 65534) {
                                        if ((i7 >>> 8) == 15711167) {
                                            i3 = 3;
                                            num = C0RG.A00;
                                            c39321nI.A00 = num;
                                        } else if ((i7 >> 8) != 0) {
                                            if ((16777215 & i7) != 0) {
                                                if (((-16711681) & i7) != 0) {
                                                }
                                                str = "3412";
                                            }
                                        }
                                    }
                                    c39321nI.A00 = num;
                                }
                            }
                            str = "2143";
                        } else {
                            i3 = 4;
                        }
                        num = C0RG.A0N;
                        c39321nI.A00 = num;
                    } else {
                        i6 = 4;
                    }
                    i3 = i6;
                    num = i6 != 2 ? C0RG.A0Y : C0RG.A0C;
                    c39321nI.A00 = num;
                }
                throw new CharConversionException(AbstractC10760Rg.A0k("Unsupported UCS-4 endianness (", str, ") detected"));
            }
            if (i >= 2) {
                i2 = (bArr[1] & 255) | ((bArr[0] & 255) << 8);
                if ((65280 & i2) != 0) {
                    if ((i2 & 255) == 0) {
                    }
                    c39321nI.A00 = num;
                }
                num = C0RG.A01;
                c39321nI.A00 = num;
            }
            num = C0RG.A00;
            c39321nI.A00 = num;
        } else {
            num = C0RG.A00;
        }
        if (num == C0RG.A00 && EnumC38451lS.CANONICALIZE_FIELD_NAMES.AQn(i5)) {
            return new C82673sV(abstractC91914Qt, c39321nI, new C38521lZ((C38531la) c38521lZ.A0D.get(), c38521lZ, c38521lZ.A0A, EnumC38451lS.INTERN_FIELD_NAMES.AQn(i5), EnumC38451lS.FAIL_ON_SYMBOL_HASH_OVERFLOW.AQn(i5)), null, bArr, i4, i3, i, i3, false);
        }
        int i8 = AbstractC39331nJ.A08;
        return new C39361nM(abstractC91914Qt, c39321nI, c38581lf.A00(), A00(c39321nI, null, bArr, i, i3), i4);
    }

    public AbstractC78133k5 A0G(C39321nI c39321nI, char[] cArr, int i) {
        int i2 = AbstractC39331nJ.A08;
        return new C39361nM(this._objectCodec, c39321nI, this.A00.A00(), cArr, this._parserFeatures, i);
    }

    public AbstractC78133k5 A0H(File file) {
        return A0D(A07(A06(file), true), new FileInputStream(file));
    }

    public AbstractC78133k5 A0I(InputStream inputStream) {
        return A0D(A07(A06(inputStream), false), inputStream);
    }

    public AbstractC78133k5 A0J(byte[] bArr) {
        return A0F(A07(A06(bArr), true), bArr, bArr.length);
    }

    public boolean A0K() {
        return false;
    }

    public boolean A0L() {
        return true;
    }

    public Object readResolve() {
        return new C38441lR(this, this._objectCodec);
    }

    public C38441lR(C38441lR c38441lR, AbstractC91914Qt abstractC91914Qt) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.A01 = new C38521lZ((((int) jCurrentTimeMillis) + C18N.A02(jCurrentTimeMillis)) | 1);
        this._factoryFeatures = A04;
        this._parserFeatures = A02;
        this._generatorFeatures = A05;
        this._rootValueSeparator = A03;
        this._recyclerPool = c38441lR._recyclerPool;
        this._objectCodec = abstractC91914Qt;
        this._factoryFeatures = c38441lR._factoryFeatures;
        this._parserFeatures = c38441lR._parserFeatures;
        this._generatorFeatures = c38441lR._generatorFeatures;
        this._inputDecorator = null;
        this._outputDecorator = null;
        List list = c38441lR._generatorDecorators;
        this._generatorDecorators = list != null ? AnonymousClass001.A0v(list) : list;
        C38551lc c38551lc = c38441lR._streamReadConstraints;
        c38551lc.getClass();
        this._streamReadConstraints = c38551lc;
        C38561ld c38561ld = c38441lR._streamWriteConstraints;
        c38561ld.getClass();
        this._streamWriteConstraints = c38561ld;
        C38571le c38571le = c38441lR._errorReportConfiguration;
        c38571le.getClass();
        this._errorReportConfiguration = c38571le;
        this._characterEscapes = null;
        this._rootValueSeparator = c38441lR._rootValueSeparator;
        this._maximumNonEscapedChar = c38441lR._maximumNonEscapedChar;
        this._quoteChar = c38441lR._quoteChar;
        this.A00 = new C38581lf(this._streamReadConstraints, this._factoryFeatures, System.identityHashCode(this));
    }

    public C38441lR() {
        this(null);
    }
}
