package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.0EC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0EC {
    public static final ByteBuffer A04 = ByteBuffer.allocate(4);
    public final int A00;
    public final C0ED A01;
    public final C0EE A02;
    public final ByteBuffer A03;

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac A[PHI: r2
      0x00ac: PHI (r2v4 int) = (r2v3 int), (r2v11 int) binds: [B:9:0x0019, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(C0EC c0ec, String str, byte[] bArr, int i, int i2) {
        byte[] bArr2;
        int iPosition;
        boolean z;
        int iCapacity;
        if (i == 0) {
            throw AnonymousClass001.A0L("0 can't be used as id - it is reserved");
        }
        if (str == null) {
            return 0;
        }
        C0EE c0ee = c0ec.A02;
        byte[] bytes = str.getBytes();
        c0ee.A01 = bytes;
        c0ee.A02 = bArr;
        c0ee.A00 = i2;
        ByteBuffer byteBuffer = c0ec.A03;
        if (byteBuffer != null) {
            int length = bytes.length + 1;
            if (i2 != 0) {
                length++;
                int i3 = C0EE.A03[i2];
                if (i3 <= 0) {
                    boolean z2 = C0EE.A04[i2];
                    int length2 = bArr.length;
                    if (!z2) {
                        length2 = Math.min(length2, 50);
                    }
                    i3 = length2 + 1;
                }
                int i4 = length + i3 + 4;
                int i5 = i4 % 4;
                if (i5 != 0) {
                    i4 += 4 - i5;
                }
                int i6 = c0ec.A00;
                if (i4 <= i6 - 12) {
                    if (byteBuffer.position() + i4 > i6) {
                        if (byteBuffer.position() + 4 <= i6) {
                            byteBuffer.putInt(0);
                        }
                        C0ED c0ed = c0ec.A01;
                        c0ed.A03 = true;
                        byteBuffer.position(12);
                        c0ed.A02 = 12;
                    }
                    C0ED c0ed2 = c0ec.A01;
                    if (c0ed2.A03) {
                        int i7 = c0ed2.A02;
                        int iPosition2 = byteBuffer.position();
                        while (iPosition2 + i4 > i7) {
                            byteBuffer.position(i7);
                            if (byteBuffer.getInt() == 0) {
                                iCapacity = (byteBuffer.capacity() + 4) - byteBuffer.position();
                            } else {
                                int iPosition3 = byteBuffer.position();
                                int i8 = byteBuffer.get() + 1;
                                byteBuffer.position(iPosition3 + i8);
                                byte b = byteBuffer.get();
                                int i9 = b + 1;
                                if (b < 0) {
                                    int i10 = C0EE.A03[Math.abs((int) b)];
                                    i9 = i10 > 0 ? i10 + 1 : byteBuffer.get() + 2;
                                }
                                iCapacity = i8 + i9 + 4;
                                int i11 = iCapacity % 4;
                                if (i11 != 0) {
                                    iCapacity += 4 - i11;
                                }
                            }
                            i7 += iCapacity;
                        }
                        byteBuffer.position(iPosition2);
                        if (i7 > i6) {
                            i7 = 12;
                        }
                        c0ed2.A02 = i7;
                    }
                    byteBuffer.putInt(i);
                    byte[] bArr3 = c0ee.A01;
                    int length3 = bArr3.length;
                    if (length3 > 50) {
                        byteBuffer.put((byte) 50);
                        byteBuffer.put(bArr3, 0, 50);
                    } else {
                        byteBuffer.put((byte) length3);
                        byteBuffer.put(bArr3);
                    }
                    int i12 = c0ee.A00;
                    if (i12 == 0) {
                        bArr2 = c0ee.A02;
                    } else {
                        byteBuffer.put((byte) (-i12));
                        i12 = c0ee.A00;
                        boolean z3 = C0EE.A03[i12] > 0;
                        bArr2 = c0ee.A02;
                        if (z3) {
                            byteBuffer.put(bArr2);
                            iPosition = byteBuffer.position() % 4;
                            if (iPosition != 0) {
                                byteBuffer.position((byteBuffer.position() + 4) - iPosition);
                            }
                            int iPosition4 = byteBuffer.position();
                            c0ed2.A00 = iPosition4;
                            byteBuffer.putInt(0, iPosition4);
                            z = c0ed2.A03;
                            int i13 = c0ed2.A02;
                            if (z) {
                                i13 = -i13;
                            }
                            byteBuffer.putInt(4, i13);
                        }
                    }
                    if (!C0EE.A04[i12] || bArr2.length <= 50) {
                        byteBuffer.put((byte) bArr2.length);
                        byteBuffer.put(bArr2);
                        iPosition = byteBuffer.position() % 4;
                        if (iPosition != 0) {
                        }
                        int iPosition42 = byteBuffer.position();
                        c0ed2.A00 = iPosition42;
                        byteBuffer.putInt(0, iPosition42);
                        z = c0ed2.A03;
                        int i132 = c0ed2.A02;
                        if (z) {
                        }
                        byteBuffer.putInt(4, i132);
                    } else {
                        byteBuffer.put((byte) 50);
                        byteBuffer.put(bArr2, 0, 50);
                        iPosition = byteBuffer.position() % 4;
                        if (iPosition != 0) {
                        }
                        int iPosition422 = byteBuffer.position();
                        c0ed2.A00 = iPosition422;
                        byteBuffer.putInt(0, iPosition422);
                        z = c0ed2.A03;
                        int i1322 = c0ed2.A02;
                        if (z) {
                        }
                        byteBuffer.putInt(4, i1322);
                    }
                }
            }
        }
        int i14 = c0ee.A01.length > 50 ? 3 : 1;
        return c0ee.A02.length > 50 ? i14 | 4 : i14;
    }

    public C0EC(int i, ByteBuffer byteBuffer) {
        C0ED c0ed = new C0ED();
        this.A01 = c0ed;
        this.A02 = new C0EE();
        this.A03 = byteBuffer;
        this.A00 = i;
        c0ed.A01 = i;
        byteBuffer.putInt(c0ed.A00);
        byteBuffer.putInt(c0ed.A02);
        byteBuffer.putInt(c0ed.A01);
    }
}
