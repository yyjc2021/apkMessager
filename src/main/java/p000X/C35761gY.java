package p000X;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.1gY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35761gY extends L7E implements Serializable {
    public static final long serialVersionUID = 0;
    public final int seed;

    public C35761gY(int seed) {
        this.seed = seed;
    }

    @Override // p000X.L7E
    public L78 A00() {
        final int i = this.seed;
        return new L78(i) { // from class: X.29J
            public long A01;
            public long A02;
            public final ByteBuffer A05 = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);
            public final int A03 = 16;
            public final int A04 = 16;
            public int A00 = 0;

            {
                long j = i;
                this.A01 = j;
                this.A02 = j;
            }

            private void A00() {
                ByteBuffer byteBuffer = this.A05;
                byteBuffer.flip();
                while (byteBuffer.remaining() >= this.A04) {
                    A07(byteBuffer);
                }
                byteBuffer.compact();
            }

            private void A07(ByteBuffer bb) {
                long j = bb.getLong();
                long j2 = bb.getLong();
                long jRotateLeft = (Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.A01;
                this.A01 = jRotateLeft;
                long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
                long j3 = this.A02;
                this.A01 = ((jRotateLeft2 + j3) * 5) + 1390208809;
                long jRotateLeft3 = (Long.rotateLeft(j2 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j3;
                this.A02 = jRotateLeft3;
                this.A02 = ((Long.rotateLeft(jRotateLeft3, 31) + this.A01) * 5) + 944331445;
                this.A00 += 16;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // p000X.L78
            public final AbstractC63062tG A03() {
                long j;
                long j2;
                long j3;
                long j4;
                long j5;
                long j6;
                long j7;
                A00();
                ByteBuffer byteBuffer = this.A05;
                byteBuffer.flip();
                if (byteBuffer.remaining() > 0) {
                    this.A00 += byteBuffer.remaining();
                    long j8 = 0;
                    switch (byteBuffer.remaining()) {
                        case 1:
                            j7 = 0;
                            j = (byteBuffer.get(0) & 255) ^ j7;
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 2:
                            j6 = 0;
                            j7 = j6 ^ ((byteBuffer.get(1) & 255) << 8);
                            j = (byteBuffer.get(0) & 255) ^ j7;
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 3:
                            j5 = 0;
                            j6 = j5 ^ ((byteBuffer.get(2) & 255) << 16);
                            j7 = j6 ^ ((byteBuffer.get(1) & 255) << 8);
                            j = (byteBuffer.get(0) & 255) ^ j7;
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 4:
                            j4 = 0;
                            j5 = j4 ^ ((byteBuffer.get(3) & 255) << 24);
                            j6 = j5 ^ ((byteBuffer.get(2) & 255) << 16);
                            j7 = j6 ^ ((byteBuffer.get(1) & 255) << 8);
                            j = (byteBuffer.get(0) & 255) ^ j7;
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 5:
                            j3 = 0;
                            j4 = j3 ^ ((byteBuffer.get(4) & 255) << 32);
                            j5 = j4 ^ ((byteBuffer.get(3) & 255) << 24);
                            j6 = j5 ^ ((byteBuffer.get(2) & 255) << 16);
                            j7 = j6 ^ ((byteBuffer.get(1) & 255) << 8);
                            j = (byteBuffer.get(0) & 255) ^ j7;
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 6:
                            j2 = 0;
                            j3 = j2 ^ ((byteBuffer.get(5) & 255) << 40);
                            j4 = j3 ^ ((byteBuffer.get(4) & 255) << 32);
                            j5 = j4 ^ ((byteBuffer.get(3) & 255) << 24);
                            j6 = j5 ^ ((byteBuffer.get(2) & 255) << 16);
                            j7 = j6 ^ ((byteBuffer.get(1) & 255) << 8);
                            j = (byteBuffer.get(0) & 255) ^ j7;
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 7:
                            j2 = (byteBuffer.get(6) & 255) << 48;
                            j3 = j2 ^ ((byteBuffer.get(5) & 255) << 40);
                            j4 = j3 ^ ((byteBuffer.get(4) & 255) << 32);
                            j5 = j4 ^ ((byteBuffer.get(3) & 255) << 24);
                            j6 = j5 ^ ((byteBuffer.get(2) & 255) << 16);
                            j7 = j6 ^ ((byteBuffer.get(1) & 255) << 8);
                            j = (byteBuffer.get(0) & 255) ^ j7;
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 8:
                            j = byteBuffer.getLong();
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 9:
                            j8 ^= byteBuffer.get(8) & 255;
                            j = byteBuffer.getLong();
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 10:
                            j8 ^= (byteBuffer.get(9) & 255) << 8;
                            j8 ^= byteBuffer.get(8) & 255;
                            j = byteBuffer.getLong();
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 11:
                            j8 ^= (byteBuffer.get(10) & 255) << 16;
                            j8 ^= (byteBuffer.get(9) & 255) << 8;
                            j8 ^= byteBuffer.get(8) & 255;
                            j = byteBuffer.getLong();
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 12:
                            j8 ^= (byteBuffer.get(11) & 255) << 24;
                            j8 ^= (byteBuffer.get(10) & 255) << 16;
                            j8 ^= (byteBuffer.get(9) & 255) << 8;
                            j8 ^= byteBuffer.get(8) & 255;
                            j = byteBuffer.getLong();
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 13:
                            j8 ^= (byteBuffer.get(12) & 255) << 32;
                            j8 ^= (byteBuffer.get(11) & 255) << 24;
                            j8 ^= (byteBuffer.get(10) & 255) << 16;
                            j8 ^= (byteBuffer.get(9) & 255) << 8;
                            j8 ^= byteBuffer.get(8) & 255;
                            j = byteBuffer.getLong();
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 14:
                            j8 ^= (byteBuffer.get(13) & 255) << 40;
                            j8 ^= (byteBuffer.get(12) & 255) << 32;
                            j8 ^= (byteBuffer.get(11) & 255) << 24;
                            j8 ^= (byteBuffer.get(10) & 255) << 16;
                            j8 ^= (byteBuffer.get(9) & 255) << 8;
                            j8 ^= byteBuffer.get(8) & 255;
                            j = byteBuffer.getLong();
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        case 15:
                            j8 = (byteBuffer.get(14) & 255) << 48;
                            j8 ^= (byteBuffer.get(13) & 255) << 40;
                            j8 ^= (byteBuffer.get(12) & 255) << 32;
                            j8 ^= (byteBuffer.get(11) & 255) << 24;
                            j8 ^= (byteBuffer.get(10) & 255) << 16;
                            j8 ^= (byteBuffer.get(9) & 255) << 8;
                            j8 ^= byteBuffer.get(8) & 255;
                            j = byteBuffer.getLong();
                            this.A01 ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                            this.A02 ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer.position(byteBuffer.limit());
                            break;
                        default:
                            throw AnonymousClass001.A0J("Should never get here.");
                    }
                }
                long j9 = this.A01;
                long j10 = this.A00;
                long j11 = this.A02 ^ j10;
                long j12 = (j9 ^ j10) + j11;
                this.A01 = j12;
                long j13 = j11 + j12;
                this.A02 = j13;
                long j14 = (j12 ^ (j12 >>> 33)) * (-49064778989728563L);
                long j15 = (j14 ^ (j14 >>> 33)) * (-4265267296055464877L);
                long j16 = j15 ^ (j15 >>> 33);
                this.A01 = j16;
                long j17 = (j13 ^ (j13 >>> 33)) * (-49064778989728563L);
                long j18 = (j17 ^ (j17 >>> 33)) * (-4265267296055464877L);
                long j19 = j18 ^ (j18 >>> 33);
                long j20 = j16 + j19;
                this.A01 = j20;
                this.A02 = j19 + j20;
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder.putLong(this.A01);
                byteBufferOrder.putLong(this.A02);
                return new C1JD(byteBufferOrder.array());
            }

            @Override // p000X.L78
            public /* bridge */ /* synthetic */ void A04(byte b) {
                ByteBuffer byteBuffer = this.A05;
                byteBuffer.put(b);
                if (byteBuffer.remaining() < 8) {
                    A00();
                }
            }

            @Override // p000X.L78
            public final void A05(long l) {
                ByteBuffer byteBuffer = this.A05;
                byteBuffer.putLong(l);
                if (byteBuffer.remaining() < 8) {
                    A00();
                }
            }

            @Override // p000X.L78
            public final void A06(byte[] bytes, int off, int len) {
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bytes, off, len).order(ByteOrder.LITTLE_ENDIAN);
                int iRemaining = byteBufferOrder.remaining();
                ByteBuffer byteBuffer = this.A05;
                if (iRemaining <= byteBuffer.remaining()) {
                    byteBuffer.put(byteBufferOrder);
                    if (byteBuffer.remaining() < 8) {
                        A00();
                        return;
                    }
                    return;
                }
                int iPosition = this.A03 - byteBuffer.position();
                for (int i2 = 0; i2 < iPosition; i2++) {
                    byteBuffer.put(byteBufferOrder.get());
                }
                A00();
                while (byteBufferOrder.remaining() >= this.A04) {
                    A07(byteBufferOrder);
                }
                byteBuffer.put(byteBufferOrder);
            }
        };
    }

    public boolean equals(Object object) {
        return (object instanceof C35761gY) && this.seed == ((C35761gY) object).seed;
    }

    public int hashCode() {
        return getClass().hashCode() ^ this.seed;
    }

    public String toString() {
        return AbstractC10760Rg.A0i("Hashing.murmur3_128(", ")", this.seed);
    }
}
