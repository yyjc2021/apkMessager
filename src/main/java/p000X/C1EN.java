package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;

/* renamed from: X.1EN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1EN {
    public static final Charset A0A = Charset.forName("UTF-8");
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public ByteBuffer A06;
    public boolean A07;
    public int[] A08;
    public int[] A09;

    public C1EN(int i) {
        this.A00 = 1;
        this.A08 = null;
        this.A05 = 0;
        this.A07 = false;
        this.A09 = new int[16];
        this.A01 = 0;
        this.A04 = 0;
        this.A03 = i;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        this.A06 = byteBufferAllocate;
    }

    public static void A00(C1EN c1en, int i) {
        c1en.A08[i] = c1en.A06.capacity() - c1en.A03;
    }

    public static void A01(C1EN c1en, short s) {
        c1en.A0B(2, 0);
        ByteBuffer byteBuffer = c1en.A06;
        int i = c1en.A03 - 2;
        c1en.A03 = i;
        byteBuffer.putShort(i, s);
    }

    public int A02() {
        int i;
        if (this.A08 == null || !this.A07) {
            throw AnonymousClass001.A0J("FlatBuffers: endObject called without startObject");
        }
        A0B(4, 0);
        ByteBuffer byteBuffer = this.A06;
        int i2 = this.A03 - 4;
        this.A03 = i2;
        byteBuffer.putInt(i2, 0);
        int iCapacity = this.A06.capacity() - this.A03;
        int i3 = this.A05;
        while (true) {
            i3--;
            if (i3 < 0) {
                break;
            }
            int i4 = this.A08[i3];
            int i5 = 0;
            if (i4 != 0) {
                i5 = iCapacity - i4;
            }
            A01(this, (short) i5);
        }
        A01(this, (short) (iCapacity - this.A02));
        A01(this, (short) ((this.A05 + 2) * 2));
        int i6 = 0;
        while (true) {
            if (i6 >= this.A01) {
                break;
            }
            int iCapacity2 = this.A06.capacity() - this.A09[i6];
            int i7 = this.A03;
            short s = this.A06.getShort(iCapacity2);
            if (s == this.A06.getShort(i7)) {
                while (i < s) {
                    i = this.A06.getShort(iCapacity2 + i) == this.A06.getShort(i7 + i) ? i + 2 : 2;
                }
                int i8 = this.A09[i6];
                if (i8 != 0) {
                    int iCapacity3 = this.A06.capacity() - iCapacity;
                    this.A03 = iCapacity3;
                    this.A06.putInt(iCapacity3, i8 - iCapacity);
                }
            }
            i6++;
        }
        int i9 = this.A01;
        int[] iArrCopyOf = this.A09;
        if (i9 == iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i9 * 2);
            this.A09 = iArrCopyOf;
        }
        int i10 = this.A01;
        this.A01 = i10 + 1;
        iArrCopyOf[i10] = this.A06.capacity() - this.A03;
        ByteBuffer byteBuffer2 = this.A06;
        byteBuffer2.putInt(byteBuffer2.capacity() - iCapacity, (this.A06.capacity() - this.A03) - iCapacity);
        this.A07 = false;
        return iCapacity;
    }

    public int A03() {
        int i = this.A04;
        ByteBuffer byteBuffer = this.A06;
        int i2 = this.A03 - 4;
        this.A03 = i2;
        byteBuffer.putInt(i2, i);
        return this.A06.capacity() - this.A03;
    }

    public int A04(String str) {
        byte[] bytes = str.getBytes(A0A);
        A0B(1, 0);
        ByteBuffer byteBuffer = this.A06;
        int i = this.A03 - 1;
        this.A03 = i;
        byteBuffer.put(i, (byte) 0);
        int length = bytes.length;
        A0D(1, length, 1);
        ByteBuffer byteBuffer2 = this.A06;
        int i2 = this.A03 - length;
        this.A03 = i2;
        byteBuffer2.position(i2);
        this.A06.put(bytes, 0, length);
        return A03();
    }

    public void A05(float f, int i) {
        if (f != 0.0d) {
            A0B(4, 0);
            ByteBuffer byteBuffer = this.A06;
            int i2 = this.A03 - 4;
            this.A03 = i2;
            byteBuffer.putFloat(i2, f);
            A00(this, i);
        }
    }

    public void A06(int i) {
        A0B(4, 0);
        int iCapacity = this.A06.capacity();
        int i2 = this.A03;
        int i3 = ((iCapacity - i2) - i) + 4;
        ByteBuffer byteBuffer = this.A06;
        int i4 = i2 - 4;
        this.A03 = i4;
        byteBuffer.putInt(i4, i3);
    }

    public void A07(int i) {
        A0B(this.A00, 4);
        A06(i);
        this.A06.position(this.A03);
    }

    public void A08(int i) {
        if (this.A07) {
            throw AnonymousClass001.A0J(AbstractC44809L6o.A00(16));
        }
        int[] iArr = this.A08;
        if (iArr == null || iArr.length < i) {
            iArr = new int[i];
            this.A08 = iArr;
        }
        this.A05 = i;
        Arrays.fill(iArr, 0, i, 0);
        this.A07 = true;
        this.A02 = this.A06.capacity() - this.A03;
    }

    public void A09(int i, byte b) {
        if (b != 0) {
            A0B(1, 0);
            ByteBuffer byteBuffer = this.A06;
            int i2 = this.A03 - 1;
            this.A03 = i2;
            byteBuffer.put(i2, b);
            A00(this, i);
        }
    }

    public void A0A(int i, int i2) {
        if (i2 != 0) {
            A06(i2);
            A00(this, i);
        }
    }

    public void A0B(int i, int i2) {
        if (i > this.A00) {
            this.A00 = i;
        }
        int iCapacity = this.A06.capacity();
        int iCapacity2 = this.A03;
        int i3 = ((((iCapacity - iCapacity2) + i2) ^ (-1)) + 1) & (i - 1);
        while (iCapacity2 < i3 + i + i2) {
            int iCapacity3 = this.A06.capacity();
            ByteBuffer byteBuffer = this.A06;
            int iCapacity4 = byteBuffer.capacity();
            if (((-1073741824) & iCapacity4) != 0) {
                throw AnonymousClass001.A0J("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
            }
            int i4 = iCapacity4 << 1;
            byteBuffer.position(0);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.position(i4 - iCapacity4);
            byteBufferAllocate.put(byteBuffer);
            this.A06 = byteBufferAllocate;
            iCapacity2 = this.A03 + (byteBufferAllocate.capacity() - iCapacity3);
            this.A03 = iCapacity2;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            ByteBuffer byteBuffer2 = this.A06;
            int i6 = this.A03 - 1;
            this.A03 = i6;
            byteBuffer2.put(i6, (byte) 0);
        }
    }

    public void A0C(int i, int i2, int i3) {
        if (i2 != i3) {
            A0B(4, 0);
            ByteBuffer byteBuffer = this.A06;
            int i4 = this.A03 - 4;
            this.A03 = i4;
            byteBuffer.putInt(i4, i2);
            A00(this, i);
        }
    }

    public void A0D(int i, int i2, int i3) {
        if (this.A07) {
            throw AnonymousClass001.A0J(AbstractC44809L6o.A00(16));
        }
        this.A04 = i2;
        int i4 = i * i2;
        A0B(4, i4);
        A0B(i3, i4);
    }

    public void A0E(int i, boolean z) {
        if (z) {
            A0B(1, 0);
            ByteBuffer byteBuffer = this.A06;
            int i2 = this.A03 - 1;
            this.A03 = i2;
            byteBuffer.put(i2, z ? (byte) 1 : (byte) 0);
            A00(this, i);
        }
    }

    public void A0F(long j) {
        ByteBuffer byteBuffer = this.A06;
        int i = this.A03 - 8;
        this.A03 = i;
        byteBuffer.putLong(i, j);
    }

    public void A0G(long j, int i) {
        if (j != 0) {
            A0B(8, 0);
            A0F(j);
            A00(this, i);
        }
    }

    public C1EN() {
        this(1024);
    }
}
