package p000X;

import com.facebook.common.dextricks.Constants;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.2LK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2LK {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public boolean A06;
    public final C2DU A07;

    public C2LK(C2DU c2du) {
        if (c2du == null) {
            C0CO.A02(c2du);
            throw C0RU.createAndThrow();
        }
        this.A07 = c2du;
        this.A02 = 0;
        this.A03 = 0;
        this.A04 = 0;
        this.A00 = 0;
        this.A01 = 0;
        this.A05 = 0;
    }

    public static void A00(InputStream inputStream, long j) throws IOException {
        C0CO.A01(Boolean.valueOf(j >= 0));
        while (j > 0) {
            long jSkip = inputStream.skip(j);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j -= jSkip;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00cd, code lost:
    
        if (r12.A05 == 6) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d1, code lost:
    
        if (r12.A01 == r4) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00d3, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00d7, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009d A[Catch: IOException -> 0x00d8, IOException -> 0x00e1, all -> 0x00ea, PHI: r0
      0x009d: PHI (r0v21 int) = (r0v20 int), (r0v20 int), (r0v31 int) binds: [B:52:0x009b, B:31:0x006d, B:27:0x0058] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {IOException -> 0x00d8, blocks: (B:11:0x002d, B:13:0x0031, B:15:0x0038, B:17:0x0042, B:18:0x0048, B:66:0x00c3, B:67:0x00ca, B:30:0x005d, B:64:0x00bd, B:65:0x00bf, B:53:0x009d, B:60:0x00ad, B:62:0x00b5, B:63:0x00b7, B:47:0x008a, B:49:0x0090, B:50:0x0092, B:51:0x0098, B:59:0x00aa, B:58:0x00a7), top: B:87:0x002d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(C2CF c2cf) throws IOException {
        int i;
        if (this.A05 == 6 || c2cf.A05() <= this.A02) {
            return false;
        }
        final InputStream inputStreamA06 = c2cf.A06();
        if (inputStreamA06 == null) {
            C0CO.A02(inputStreamA06);
            throw C0RU.createAndThrow();
        }
        final C2DU c2du = this.A07;
        final byte[] bArr = (byte[]) c2du.get(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
        InputStream inputStream = new InputStream(c2du, inputStreamA06, bArr) { // from class: X.2x1
            public int A00;
            public int A01;
            public boolean A02;
            public final InputStream A03;
            public final byte[] A04;
            public final C4AP A05;

            {
                this.A03 = inputStreamA06;
                if (bArr == null) {
                    C0CO.A02(bArr);
                    throw C0RU.createAndThrow();
                }
                this.A04 = bArr;
                this.A05 = c2du;
                this.A01 = 0;
                this.A00 = 0;
                this.A02 = false;
            }

            @Override // java.io.InputStream
            public int available() throws IOException {
                int i2 = this.A00;
                int i3 = this.A01;
                C0CO.A04(i2 <= i3);
                if (this.A02) {
                    throw AnonymousClass001.A0H("stream already closed");
                }
                return (i3 - i2) + this.A03.available();
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                if (this.A02) {
                    return;
                }
                this.A02 = true;
                this.A05.Cml(this.A04);
            }

            public void finalize() throws IOException {
                int iA03 = C0DX.A03(-1690972576);
                if (!this.A02) {
                    AbstractC17300kB.A05("PooledByteInputStream", "Finalized without closing");
                    close();
                }
                C0DX.A09(-168228879, iA03);
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr2, int i2, int i3) throws IOException {
                int i4 = this.A00;
                int i5 = this.A01;
                C0CO.A04(i4 <= i5);
                if (this.A02) {
                    throw AnonymousClass001.A0H("stream already closed");
                }
                if (i4 >= i5) {
                    i5 = this.A03.read(this.A04);
                    if (i5 <= 0) {
                        return -1;
                    }
                    this.A01 = i5;
                    this.A00 = 0;
                    i4 = 0;
                }
                int iMin = Math.min(i5 - i4, i3);
                System.arraycopy(this.A04, i4, bArr2, i2, iMin);
                this.A00 += iMin;
                return iMin;
            }

            @Override // java.io.InputStream
            public long skip(long j) throws IOException {
                int i2 = this.A00;
                int i3 = this.A01;
                if (i2 > i3) {
                    C0CO.A04(false);
                    throw C0RU.createAndThrow();
                }
                if (this.A02) {
                    throw AnonymousClass001.A0H("stream already closed");
                }
                long j2 = i3 - i2;
                if (j2 >= j) {
                    this.A00 = (int) (i2 + j);
                    return j;
                }
                this.A00 = i3;
                return j2 + this.A03.skip(j - j2);
            }

            @Override // java.io.InputStream
            public int read() throws IOException {
                int i2 = this.A00;
                int i3 = this.A01;
                if (i2 <= i3) {
                    if (!this.A02) {
                        if (i2 >= i3) {
                            int i4 = this.A03.read(this.A04);
                            if (i4 <= 0) {
                                return -1;
                            }
                            this.A01 = i4;
                            this.A00 = 0;
                            i2 = 0;
                        }
                        byte[] bArr2 = this.A04;
                        this.A00 = i2 + 1;
                        return bArr2[i2] & 255;
                    }
                    throw AnonymousClass001.A0H("stream already closed");
                }
                C0CO.A04(false);
                throw C0RU.createAndThrow();
            }
        };
        try {
            try {
                A00(inputStream, this.A02);
                int i2 = this.A01;
                while (true) {
                    boolean z = false;
                    try {
                        if (this.A05 == 6 || (i = inputStream.read()) == -1) {
                            break;
                        }
                        int i3 = this.A02 + 1;
                        this.A02 = i3;
                        if (this.A06) {
                            this.A05 = 6;
                            this.A06 = false;
                            break;
                        }
                        int i4 = this.A05;
                        if (i4 != 0) {
                            if (i4 != 1) {
                                int i5 = 3;
                                if (i4 != 2) {
                                    if (i4 != 3) {
                                        i5 = 5;
                                        if (i4 != 4) {
                                            if (i4 != 5) {
                                                C0CO.A04(false);
                                                throw C0RU.createAndThrow();
                                            }
                                            int i6 = ((this.A03 << 8) + i) - 2;
                                            A00(inputStream, i6);
                                            this.A02 += i6;
                                        }
                                        this.A05 = i5;
                                    } else if (i == 255) {
                                        this.A05 = i5;
                                    } else if (i != 0) {
                                        if (i == 217) {
                                            this.A06 = true;
                                            int i7 = i3 - 2;
                                            int i8 = this.A04;
                                            if (i8 > 0) {
                                                this.A00 = i7;
                                            }
                                            this.A04 = i8 + 1;
                                            this.A01 = i8;
                                        } else {
                                            if (i == 218) {
                                                int i9 = i3 - 2;
                                                int i10 = this.A04;
                                                if (i10 > 0) {
                                                    this.A00 = i9;
                                                }
                                                this.A04 = i10 + 1;
                                                this.A01 = i10;
                                            } else if (i == 1 || (i >= 208 && (i <= 215 || i == 216))) {
                                            }
                                            this.A05 = 4;
                                        }
                                    }
                                } else if (i == 255) {
                                }
                            } else {
                                if (i == 216) {
                                }
                                this.A05 = 6;
                            }
                            this.A05 = 2;
                        } else if (i == 255) {
                            this.A05 = 1;
                        } else {
                            this.A05 = 6;
                        }
                        this.A03 = i;
                    } catch (IOException e) {
                        AbstractC17230jx.A00(e);
                        throw C0RU.createAndThrow();
                    }
                }
            } catch (IOException e2) {
                AbstractC17230jx.A00(e2);
                throw C0RU.createAndThrow();
            }
        } finally {
            C4FW.A00(inputStream);
        }
    }
}
