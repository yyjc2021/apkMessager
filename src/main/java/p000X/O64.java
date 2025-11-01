package p000X;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Deque;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O64 implements Closeable {
    public C46817MRh A00;
    public final C48296Myo A01;
    public final InputStream A02;
    public final byte[] A03 = new byte[8];

    public O64(InputStream inputStream) {
        C48296Myo c48296Myo = new C48296Myo();
        c48296Myo.A00 = new ArrayDeque(16);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c48296Myo;
        this.A02 = inputStream;
    }

    public static final long A00(O64 o64) throws IOException {
        long j;
        long j2;
        C46817MRh c46817MRh = o64.A00;
        byte b = c46817MRh.A01;
        if (b < 24) {
            long j3 = b;
            o64.A00 = null;
            return j3;
        }
        if (b == 24) {
            int i = o64.A02.read();
            if (i == -1) {
                throw new EOFException();
            }
            o64.A00 = null;
            return i & 255;
        }
        if (b == 25) {
            o64.A03(o64.A03, 2);
            return ((r1[0] & 255) << 8) | (255 & r1[1]);
        }
        if (b == 26) {
            byte[] bArr = o64.A03;
            o64.A03(bArr, 4);
            long j4 = bArr[0];
            j = ((bArr[1] & 255) << 16) | ((j4 & 255) << 24) | ((bArr[2] & 255) << 8);
            j2 = bArr[3] & 255;
        } else {
            if (b != 27) {
                throw AnonymousClass001.A0H(String.format("invalid additional information %s for major type %s", AnonymousClass001.A1a(Byte.valueOf(b), (c46817MRh.A00 >> 5) & 7)));
            }
            byte[] bArr2 = o64.A03;
            o64.A03(bArr2, 8);
            long j5 = bArr2[0];
            long j6 = bArr2[1];
            long j7 = bArr2[2];
            long j8 = bArr2[3];
            long j9 = bArr2[4];
            long j10 = (bArr2[5] & 255) << 16;
            j = j10 | ((j7 & 255) << 40) | ((j5 & 255) << 56) | ((j6 & 255) << 48) | ((j8 & 255) << 32) | ((j9 & 255) << 24) | ((bArr2[6] & 255) << 8);
            j2 = bArr2[7] & 255;
        }
        return j2 | j;
    }

    public static final void A01(O64 o64) throws IOException {
        o64.A05();
        byte b = o64.A00.A01;
        if (b == 31) {
            throw AnonymousClass001.A0P(String.format("expected definite length but found %s", Byte.valueOf(b)));
        }
    }

    public static final void A02(O64 o64, byte b) throws IOException {
        o64.A05();
        byte b2 = o64.A00.A00;
        if (b2 != b) {
            throw AnonymousClass001.A0P(String.format("expected major type %s but found %s", AnonymousClass001.A1a(Integer.valueOf((b >> 5) & 7), (b2 >> 5) & 7)));
        }
    }

    private final void A03(byte[] bArr, int i) throws IOException {
        int i2 = 0;
        while (i2 != i) {
            int i3 = this.A02.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        this.A00 = null;
    }

    public static final byte[] A04(O64 o64) throws IOException {
        A01(o64);
        long jA00 = A00(o64);
        if (jA00 < 0 || jA00 > 2147483647L) {
            throw AnonymousClass001.A0q(String.format("the maximum supported byte/text string length is %s bytes", AnonymousClass001.A1Z(Integer.MAX_VALUE)));
        }
        if (o64.A02.available() < jA00) {
            throw new EOFException();
        }
        int i = (int) jA00;
        byte[] bArr = new byte[i];
        o64.A03(bArr, i);
        return bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0113, code lost:
    
        if (r3 == (-5)) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0116 A[PHI: r5
      0x0116: PHI (r5v1 X.Myo) = (r5v2 X.Myo), (r5v3 X.Myo) binds: [B:54:0x00e6, B:41:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C46817MRh A05() throws IOException {
        C48296Myo c48296Myo;
        long jA00;
        long jA002;
        long j;
        Deque deque;
        long jValueOf;
        long j2;
        if (this.A00 == null) {
            int i = this.A02.read();
            if (i == -1) {
                this.A01.A01();
                return null;
            }
            C46817MRh c46817MRh = new C46817MRh();
            byte b = (byte) (i & 224);
            c46817MRh.A00 = b;
            byte b2 = (byte) (i & 31);
            c46817MRh.A01 = b2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A00 = c46817MRh;
            if (b == -128 || b == -96 || b == -64) {
                c48296Myo = this.A01;
                jA00 = C48296Myo.A00(c48296Myo);
                if (jA00 != -1) {
                    if (jA00 == -2) {
                        jA00 = -2;
                    }
                    jA002 = C48296Myo.A00(c48296Myo);
                    if (jA002 == 1) {
                        if (jA002 > 1) {
                            j = jA002 - 1;
                        } else {
                            j = -4;
                            if (jA002 == -4) {
                                deque = c48296Myo.A00;
                                deque.pop();
                                jValueOf = -5L;
                                deque.push(jValueOf);
                            }
                        }
                        deque = c48296Myo.A00;
                        deque.pop();
                        jValueOf = Long.valueOf(j);
                        deque.push(jValueOf);
                    } else {
                        c48296Myo.A00.pop();
                    }
                }
                throw AnonymousClass001.A0H(String.format("expected non-string scope but found %s", C18N.A1a(jA00)));
            }
            if (b != -32) {
                if (b != 0 && b != 32) {
                    if (b == 64) {
                        c48296Myo = this.A01;
                        j2 = -1;
                    } else {
                        if (b != 96) {
                            throw AnonymousClass001.A0P(String.format("invalid major type: %s", AnonymousClass001.A1Z((b >> 5) & 7)));
                        }
                        c48296Myo = this.A01;
                        j2 = -2;
                    }
                    long jA003 = C48296Myo.A00(c48296Myo);
                    if (jA003 != j2) {
                        if (jA003 != -1) {
                            if (jA003 == -2) {
                                jA003 = -2;
                            }
                        }
                        throw AnonymousClass001.A0H(String.format("expected non-string scope or scope %s but found %s", Long.valueOf(j2), Long.valueOf(jA003)));
                    }
                }
                jA002 = C48296Myo.A00(c48296Myo);
                if (jA002 == 1) {
                }
            } else if (b2 == 31) {
                c48296Myo = this.A01;
                long jA004 = C48296Myo.A00(c48296Myo);
                if (jA004 >= 0) {
                    throw AnonymousClass001.A0H(String.format("expected indefinite length scope but found %s", C18N.A1a(jA004)));
                }
                if (jA004 == -5) {
                    throw AnonymousClass001.A0H("expected a value for dangling key in indefinite-length map");
                }
                c48296Myo.A00.pop();
            }
            c48296Myo = this.A01;
            jA00 = C48296Myo.A00(c48296Myo);
            if (jA00 != -1) {
            }
            throw AnonymousClass001.A0H(String.format("expected non-string scope but found %s", C18N.A1a(jA00)));
        }
        return this.A00;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.A02.close();
        this.A01.A01();
    }
}
