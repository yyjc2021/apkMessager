package p000X;

import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: X.Qmp */
/* loaded from: classes10.dex */
public final class C54041Qmp {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public AbstractC52732PsQ A06;
    public ByteBuffer A07;
    public boolean A08;
    public boolean A09;
    public int[] A0A;
    public int[] A0B;
    public final C53624QTu A0C;

    public C54041Qmp(AbstractC52732PsQ abstractC52732PsQ, int i) {
        C53624QTu c53624QTu = C53624QTu.A00;
        if (c53624QTu == null) {
            c53624QTu = new C53624QTu();
            C53624QTu.A00 = c53624QTu;
        }
        ByteBuffer byteBufferA01 = A01(abstractC52732PsQ, this, i);
        this.A0C = c53624QTu;
        this.A03 = byteBufferA01.capacity();
    }

    public static int A00(C54041Qmp c54041Qmp) {
        return c54041Qmp.A07.capacity() - c54041Qmp.A03;
    }

    public static ByteBuffer A01(AbstractC52732PsQ abstractC52732PsQ, C54041Qmp c54041Qmp, int i) {
        c54041Qmp.A00 = 1;
        c54041Qmp.A0A = null;
        c54041Qmp.A05 = 0;
        c54041Qmp.A09 = false;
        c54041Qmp.A08 = false;
        c54041Qmp.A0B = new int[16];
        c54041Qmp.A01 = 0;
        c54041Qmp.A04 = 0;
        c54041Qmp.A06 = abstractC52732PsQ;
        ByteBuffer byteBufferA00 = abstractC52732PsQ.A00(i);
        c54041Qmp.A07 = byteBufferA00;
        return byteBufferA00;
    }

    public static void A02(C54041Qmp c54041Qmp) {
        if (!c54041Qmp.A08) {
            throw AnonymousClass001.A0J("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
    }

    public static void A03(C54041Qmp c54041Qmp, int i, int i2) {
        if (i > c54041Qmp.A00) {
            c54041Qmp.A00 = i;
        }
        int iCapacity = c54041Qmp.A07.capacity();
        int iCapacity2 = c54041Qmp.A03;
        int i3 = ((((iCapacity - iCapacity2) + i2) ^ (-1)) + 1) & (i - 1);
        while (iCapacity2 < i3 + i + i2) {
            int iCapacity3 = c54041Qmp.A07.capacity();
            ByteBuffer byteBuffer = c54041Qmp.A07;
            AbstractC52732PsQ abstractC52732PsQ = c54041Qmp.A06;
            int iCapacity4 = byteBuffer.capacity();
            int i4 = 1024;
            if (iCapacity4 != 0) {
                i4 = 2147483639;
                if (iCapacity4 == 2147483639) {
                    throw AnonymousClass001.A0J(C18M.A00(283));
                }
                if (((-1073741824) & iCapacity4) == 0) {
                    i4 = iCapacity4 << 1;
                }
            }
            byteBuffer.position(0);
            ByteBuffer byteBufferA00 = abstractC52732PsQ.A00(i4);
            byteBufferA00.position(byteBufferA00.clear().capacity() - iCapacity4);
            byteBufferA00.put(byteBuffer);
            c54041Qmp.A07 = byteBufferA00;
            iCapacity2 = c54041Qmp.A03 + (byteBufferA00.capacity() - iCapacity3);
            c54041Qmp.A03 = iCapacity2;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            ByteBuffer byteBuffer2 = c54041Qmp.A07;
            int i6 = c54041Qmp.A03 - 1;
            c54041Qmp.A03 = i6;
            byteBuffer2.put(i6, (byte) 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x00ab, code lost:
    
        r1 = r10.A01;
        r2 = r10.A0B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00b0, code lost:
    
        if (r1 != r2.length) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00b2, code lost:
    
        r2 = java.util.Arrays.copyOf(r2, r1 * 2);
        r10.A0B = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00ba, code lost:
    
        r1 = r10.A01;
        r10.A01 = r1 + 1;
        r2[r1] = A00(r10);
        r2 = r10.A07;
        r2.putInt(r2.capacity() - r9, A00(r10) - r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A04() {
        int i;
        if (this.A0A == null || !this.A09) {
            throw AnonymousClass001.A0J("FlatBuffers: endTable called without startTable");
        }
        A03(this, 4, 0);
        ByteBuffer byteBuffer = this.A07;
        int i2 = this.A03 - 4;
        this.A03 = i2;
        byteBuffer.putInt(i2, 0);
        int iA00 = A00(this);
        int i3 = this.A05;
        do {
            i3--;
            if (i3 < 0) {
                break;
            }
        } while (this.A0A[i3] == 0);
        int i4 = i3 + 1;
        while (i3 >= 0) {
            int i5 = this.A0A[i3];
            int i6 = 0;
            if (i5 != 0) {
                i6 = iA00 - i5;
            }
            short s = (short) i6;
            A03(this, 2, 0);
            ByteBuffer byteBuffer2 = this.A07;
            int i7 = this.A03 - 2;
            this.A03 = i7;
            byteBuffer2.putShort(i7, s);
            i3--;
        }
        short s2 = (short) (iA00 - this.A02);
        A03(this, 2, 0);
        ByteBuffer byteBuffer3 = this.A07;
        int i8 = this.A03 - 2;
        this.A03 = i8;
        byteBuffer3.putShort(i8, s2);
        A03(this, 2, 0);
        ByteBuffer byteBuffer4 = this.A07;
        int i9 = this.A03 - 2;
        this.A03 = i9;
        byteBuffer4.putShort(i9, (short) ((i4 + 2) * 2));
        int i10 = 0;
        while (true) {
            if (i10 >= this.A01) {
                break;
            }
            int iCapacity = this.A07.capacity() - this.A0B[i10];
            int i11 = this.A03;
            short s3 = this.A07.getShort(iCapacity);
            if (s3 == this.A07.getShort(i11)) {
                while (i < s3) {
                    i = this.A07.getShort(iCapacity + i) == this.A07.getShort(i11 + i) ? i + 2 : 2;
                }
                int i12 = this.A0B[i10];
                if (i12 != 0) {
                    int iCapacity2 = this.A07.capacity() - iA00;
                    this.A03 = iCapacity2;
                    this.A07.putInt(iCapacity2, i12 - iA00);
                }
            }
            i10++;
        }
        this.A09 = false;
        return iA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01b0  */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A05(CharSequence charSequence) {
        int length;
        int i;
        int i2;
        char c;
        char cCharAt;
        int i3;
        int i4;
        int i5;
        int i6;
        char c2;
        char c3;
        char cCharAt2;
        int length2 = charSequence.length();
        int i7 = 0;
        while (i7 < length2 && charSequence.charAt(i7) < '\u0080') {
            i7++;
        }
        int i8 = length2;
        while (true) {
            if (i7 >= length2) {
                break;
            }
            char cCharAt3 = charSequence.charAt(i7);
            if (cCharAt3 < '\u0800') {
                i8 += ('\u007f' - cCharAt3) >>> 31;
                i7++;
            } else {
                length = charSequence.length();
                int i9 = 0;
                while (i7 < length) {
                    char cCharAt4 = charSequence.charAt(i7);
                    if (cCharAt4 < '\u0800') {
                        i9 += ('\u007f' - cCharAt4) >>> 31;
                    } else {
                        i9 += 2;
                        if ('\ud800' <= cCharAt4 && cCharAt4 <= '\udfff') {
                            if (Character.codePointAt(charSequence, i7) < 65536) {
                                throw new C52317PkY(i7, length);
                            }
                            i7++;
                        }
                    }
                    i7++;
                }
                i8 += i9;
            }
        }
        if (i8 < length2) {
            throw AbstractC93754aD.A0k("UTF-8 length does not fit in int: ", i8 + 4294967296L);
        }
        A03(this, 1, 0);
        ByteBuffer byteBuffer = this.A07;
        int i10 = this.A03 - 1;
        this.A03 = i10;
        byteBuffer.put(i10, (byte) 0);
        if (this.A09) {
            throw AnonymousClass001.A0J(AbstractC44809L6o.A00(16));
        }
        this.A04 = i8;
        A03(this, 4, i8);
        A03(this, 1, i8);
        this.A09 = true;
        ByteBuffer byteBuffer2 = this.A07;
        int i11 = this.A03 - i8;
        this.A03 = i11;
        byteBuffer2.position(i11);
        ByteBuffer byteBuffer3 = this.A07;
        try {
            if (byteBuffer3.hasArray()) {
                int iArrayOffset = byteBuffer3.arrayOffset();
                byte[] bArrArray = byteBuffer3.array();
                int iPosition = byteBuffer3.position() + iArrayOffset;
                int iRemaining = byteBuffer3.remaining();
                int length3 = charSequence.length();
                int i12 = iRemaining + iPosition;
                int iA08 = 0;
                while (iA08 < length3 && iA08 + iPosition < i12 && (cCharAt2 = charSequence.charAt(iA08)) < '\u0080') {
                    iA08 = AbstractC50863Ofy.A08(cCharAt2, bArrArray, iPosition + iA08, iA08);
                }
                int iA082 = iPosition + iA08;
                if (iA08 == length3) {
                    iA082 = iPosition + length3;
                } else {
                    while (iA08 < length3) {
                        char cCharAt5 = charSequence.charAt(iA08);
                        if (cCharAt5 >= '\u0080') {
                            if (cCharAt5 >= '\u0800') {
                                if ((cCharAt5 >= '\ud800' && '\udfff' >= cCharAt5) || iA082 > i12 - 3) {
                                    if (iA082 > i12 - 4) {
                                        if ('\ud800' > cCharAt5 || cCharAt5 > '\udfff' || ((i4 = iA08 + 1) != charSequence.length() && Character.isSurrogatePair(cCharAt5, charSequence.charAt(i4)))) {
                                            throw AbstractC50865Og0.A0f(cCharAt5, iA082);
                                        }
                                        throw new C52317PkY(iA08, length3);
                                    }
                                    if (iA08 + 1 != charSequence.length()) {
                                        iA08++;
                                        char cCharAt6 = charSequence.charAt(iA08);
                                        if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                            ?? codePoint = Character.toCodePoint(cCharAt5, cCharAt6);
                                            int i13 = iA082 + 1;
                                            iA082 = AbstractC50863Ofy.A08((codePoint >>> 18) | 240, bArrArray, iA082, i13);
                                            AbstractC50863Ofy.A1D(codePoint >>> 12, bArrArray, i13);
                                            i5 = iA082 + 1;
                                            i6 = ((codePoint >>> 6) & 63) | 128;
                                            c2 = codePoint;
                                            iA082 = AbstractC50863Ofy.A08(i6, bArrArray, iA082, i5);
                                            AbstractC50863Ofy.A1D(c2, bArrArray, i5);
                                        }
                                    }
                                    throw new C52317PkY(iA08 - 1, length3);
                                }
                                int i14 = iA082 + 1;
                                iA082 = AbstractC50863Ofy.A08((cCharAt5 >>> '\f') | 480, bArrArray, iA082, i14);
                                AbstractC50863Ofy.A1D(cCharAt5 >>> 6, bArrArray, i14);
                                i3 = iA082 + 1;
                                c3 = (cCharAt5 & '?') | 128;
                                bArrArray[iA082] = (byte) c3;
                                iA082 = i3;
                            }
                            iA08++;
                        } else if (iA082 < i12) {
                            i3 = iA082 + 1;
                            c3 = cCharAt5;
                            bArrArray[iA082] = (byte) c3;
                            iA082 = i3;
                            iA08++;
                        }
                        if (iA082 <= i12 - 2) {
                            i5 = iA082 + 1;
                            i6 = (cCharAt5 >>> 6) | AppLinksTransportProvider.DATAX_OUTGOING_MTU;
                            c2 = cCharAt5;
                        }
                        iA082 = AbstractC50863Ofy.A08(i6, bArrArray, iA082, i5);
                        AbstractC50863Ofy.A1D(c2, bArrArray, i5);
                        iA08++;
                    }
                }
                byteBuffer3.position(iA082 - iArrayOffset);
            } else {
                int length4 = charSequence.length();
                int iPosition2 = byteBuffer3.position();
                length = 0;
                while (length < length4 && (cCharAt = charSequence.charAt(length)) < '\u0080') {
                    byteBuffer3.put(iPosition2 + length, (byte) cCharAt);
                    length++;
                }
                if (length == length4) {
                    byteBuffer3.position(iPosition2 + length);
                } else {
                    int i15 = iPosition2 + length;
                    while (length < length4) {
                        char cCharAt7 = charSequence.charAt(length);
                        char c4 = cCharAt7;
                        if (cCharAt7 < '\u0080') {
                            byteBuffer3.put(i15, (byte) c4);
                        } else {
                            if (cCharAt7 < '\u0800') {
                                i = i15 + 1;
                                i2 = (cCharAt7 >>> 6) | 192;
                                c = cCharAt7;
                            } else {
                                if (cCharAt7 >= '\ud800' && '\udfff' >= cCharAt7) {
                                    if (length + 1 != length4) {
                                        length++;
                                        char cCharAt8 = charSequence.charAt(length);
                                        if (Character.isSurrogatePair(cCharAt7, cCharAt8)) {
                                            ?? codePoint2 = Character.toCodePoint(cCharAt7, cCharAt8);
                                            int i16 = i15 + 1;
                                            byteBuffer3.put(i15, (byte) ((codePoint2 >>> 18) | 240));
                                            i15 = i16 + 1;
                                            byteBuffer3.put(i16, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                            i = i15 + 1;
                                            i2 = ((codePoint2 >>> 6) & 63) | 128;
                                            c = codePoint2;
                                        }
                                    }
                                    throw new C52317PkY(length, length4);
                                }
                                int i17 = i15 + 1;
                                byteBuffer3.put(i15, (byte) ((cCharAt7 >>> '\f') | 224));
                                i15 = i17 + 1;
                                byteBuffer3.put(i17, (byte) (((cCharAt7 >>> 6) & 63) | 128));
                                c4 = (cCharAt7 & '?') | 128;
                                byteBuffer3.put(i15, (byte) c4);
                            }
                            try {
                                byteBuffer3.put(i15, (byte) i2);
                                byteBuffer3.put(i, (byte) ((c & '?') | 128));
                                i15 = i;
                            } catch (IndexOutOfBoundsException unused) {
                                i7 = i;
                                throw new ArrayIndexOutOfBoundsException(AbstractC10760Rg.A0f("Failed writing ", " at index ", charSequence.charAt(length), byteBuffer3.position() + Math.max(length, (i7 - byteBuffer3.position()) + 1)));
                            }
                        }
                        length++;
                        i15++;
                    }
                    byteBuffer3.position(i15);
                }
            }
            if (!this.A09) {
                throw AnonymousClass001.A0J("FlatBuffers: endVector called without startVector");
            }
            this.A09 = false;
            int i18 = this.A04;
            ByteBuffer byteBuffer4 = this.A07;
            int i19 = this.A03 - 4;
            this.A03 = i19;
            byteBuffer4.putInt(i19, i18);
            return A00(this);
        } catch (IndexOutOfBoundsException unused2) {
        }
    }

    public void A06(int i) {
        A03(this, this.A00, 4);
        A03(this, 4, 0);
        int iCapacity = this.A07.capacity();
        int i2 = this.A03;
        int i3 = ((iCapacity - i2) - i) + 4;
        ByteBuffer byteBuffer = this.A07;
        int i4 = i2 - 4;
        this.A03 = i4;
        byteBuffer.putInt(i4, i3);
        this.A07.position(this.A03);
        this.A08 = true;
    }

    public void A07(int i) {
        if (this.A09) {
            throw AnonymousClass001.A0J(AbstractC44809L6o.A00(16));
        }
        int[] iArr = this.A0A;
        if (iArr == null || iArr.length < i) {
            iArr = new int[i];
            this.A0A = iArr;
        }
        this.A05 = i;
        Arrays.fill(iArr, 0, i, 0);
        this.A09 = true;
        this.A02 = A00(this);
    }

    public void A08(int i, int i2) {
        A03(this, 4, 0);
        ByteBuffer byteBuffer = this.A07;
        int i3 = this.A03 - 4;
        this.A03 = i3;
        byteBuffer.putInt(i3, i2);
        this.A0A[i] = A00(this);
    }

    public void A09(int i, int i2) {
        if (i2 != 0) {
            A03(this, 4, 0);
            int iCapacity = this.A07.capacity();
            int i3 = this.A03;
            int i4 = ((iCapacity - i3) - i2) + 4;
            ByteBuffer byteBuffer = this.A07;
            int i5 = i3 - 4;
            this.A03 = i5;
            byteBuffer.putInt(i5, i4);
            this.A0A[i] = A00(this);
        }
    }

    public void A0A(int i, boolean z) {
        if (z) {
            A03(this, 1, 0);
            ByteBuffer byteBuffer = this.A07;
            int i2 = this.A03 - 1;
            this.A03 = i2;
            byteBuffer.put(i2, z ? (byte) 1 : (byte) 0);
            this.A0A[i] = A00(this);
        }
    }

    public C54041Qmp() {
        C51636Owg c51636Owg = C51636Owg.A00;
        C53624QTu c53624QTu = C53624QTu.A00;
        if (c53624QTu == null) {
            c53624QTu = new C53624QTu();
            C53624QTu.A00 = c53624QTu;
        }
        ByteBuffer byteBufferA01 = A01(c51636Owg, this, 1024);
        this.A0C = c53624QTu;
        this.A03 = byteBufferA01.capacity();
    }
}
