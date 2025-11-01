package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NOW {
    public static final Charset A09 = Charset.forName("UTF-8");
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public ByteBuffer A05;
    public boolean A06;
    public int[] A07;
    public int[] A08;

    private int A00(int[] iArr, boolean z) {
        int length = iArr.length;
        if (length == 0 && z) {
            return 0;
        }
        if (this.A06) {
            throw AnonymousClass001.A0J("FlatBuffers: object serialization must not be nested.");
        }
        int i = length * 4;
        A03(this, 4, i);
        A03(this, 4, i);
        for (int i2 = length - 1; i2 >= 0; i2--) {
            int i3 = iArr[i2];
            int iA02 = 0;
            if (i3 == 0) {
                A03(this, 4, 0);
            } else {
                A03(this, 4, 0);
                iA02 = (AbstractC44814L6t.A02(this) - i3) + 4;
            }
            A01(this, iA02);
        }
        A01(this, length);
        return AbstractC44814L6t.A02(this);
    }

    public static void A01(NOW now, int i) {
        ByteBuffer byteBuffer = now.A05;
        int i2 = now.A03 - 4;
        now.A03 = i2;
        byteBuffer.putInt(i2, i);
    }

    public static void A02(NOW now, int i) {
        C0OO.A00(now.A07);
        if (i >= now.A04) {
            throw new AssertionError();
        }
        now.A07[i] = AbstractC44814L6t.A02(now);
    }

    public static void A03(NOW now, int i, int i2) {
        ByteBuffer byteBufferAllocate;
        if (i > now.A00) {
            now.A00 = i;
        }
        int iA02 = (((AbstractC44814L6t.A02(now) + i2) ^ (-1)) + 1) & (i - 1);
        int i3 = i + iA02 + i2;
        int iCapacity = now.A05.capacity();
        int iCapacity2 = now.A03;
        int i4 = iCapacity - iCapacity2;
        while (iCapacity2 < i3) {
            int iCapacity3 = now.A05.capacity();
            ByteBuffer byteBuffer = now.A05;
            int i5 = i3 + i4;
            int iCapacity4 = byteBuffer.capacity();
            if (((-1073741824) & iCapacity4) != 0) {
                throw AnonymousClass001.A0J(C18M.A00(283));
            }
            int iMax = Math.max(Math.min(iCapacity4, 65536), i5 - iCapacity4) + iCapacity4;
            byteBuffer.position(0);
            try {
                byteBufferAllocate = ByteBuffer.allocate(iMax);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            } catch (OutOfMemoryError unused) {
                byteBufferAllocate = ByteBuffer.allocate(i5);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                iMax = i5;
            }
            byteBufferAllocate.position(iMax - iCapacity4);
            byteBufferAllocate.put(byteBuffer);
            now.A05 = byteBufferAllocate;
            iCapacity2 = now.A03 + (byteBufferAllocate.capacity() - iCapacity3);
            now.A03 = iCapacity2;
        }
        for (int i6 = 0; i6 < iA02; i6++) {
            ByteBuffer byteBuffer2 = now.A05;
            int i7 = now.A03 - 1;
            now.A03 = i7;
            byteBuffer2.put(i7, (byte) 0);
        }
    }

    public int A04() {
        int i;
        A03(this, 4, 0);
        A01(this, 0);
        int iA02 = AbstractC44814L6t.A02(this);
        int i2 = this.A04;
        while (true) {
            i2--;
            if (i2 < 0) {
                short s = (short) (iA02 - this.A02);
                A03(this, 2, 0);
                ByteBuffer byteBuffer = this.A05;
                int i3 = this.A03 - 2;
                this.A03 = i3;
                byteBuffer.putShort(i3, s);
                short s2 = (short) ((this.A04 + 2) * 2);
                A03(this, 2, 0);
                ByteBuffer byteBuffer2 = this.A05;
                int i4 = this.A03 - 2;
                this.A03 = i4;
                byteBuffer2.putShort(i4, s2);
                int i5 = 0;
                while (true) {
                    if (i5 >= this.A01) {
                        break;
                    }
                    int iCapacity = this.A05.capacity() - this.A08[i5];
                    int i6 = this.A03;
                    short s3 = this.A05.getShort(iCapacity);
                    if (s3 == this.A05.getShort(i6)) {
                        while (i < s3) {
                            i = this.A05.getShort(iCapacity + i) == this.A05.getShort(i6 + i) ? i + 2 : 2;
                        }
                        int i7 = this.A08[i5];
                        if (i7 != 0) {
                            int iCapacity2 = this.A05.capacity() - iA02;
                            this.A03 = iCapacity2;
                            this.A05.putInt(iCapacity2, i7 - iA02);
                        }
                    }
                    i5++;
                }
                int i8 = this.A01;
                int[] iArrCopyOf = this.A08;
                if (i8 == iArrCopyOf.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i8 * 2);
                    this.A08 = iArrCopyOf;
                }
                int i9 = this.A01;
                this.A01 = i9 + 1;
                iArrCopyOf[i9] = AbstractC44814L6t.A02(this);
                ByteBuffer byteBuffer3 = this.A05;
                byteBuffer3.putInt(byteBuffer3.capacity() - iA02, AbstractC44814L6t.A02(this) - iA02);
                this.A06 = false;
                this.A04 = 0;
                return iA02;
            }
            int i10 = this.A07[i2];
            int i11 = 0;
            if (i10 != 0 && (i11 = iA02 - i10) > 32767) {
                throw AnonymousClass001.A0T("Object size exceeded 32K limit during flatbuffer serialzation");
            }
            short s4 = (short) i11;
            A03(this, 2, 0);
            ByteBuffer byteBuffer4 = this.A05;
            int i12 = this.A03 - 2;
            this.A03 = i12;
            byteBuffer4.putShort(i12, s4);
        }
    }

    public int A05(OWF owf, List list) {
        if (list == null) {
            return 0;
        }
        list.size();
        int[] iArr = new int[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            iArr[i] = next != null ? owf.AUv(this, next) : 0;
            i = i2;
        }
        return A00(iArr, false);
    }

    public int A06(String str) {
        if (str == null) {
            return 0;
        }
        byte[] bytes = str.getBytes(A09);
        A03(this, 1, 0);
        ByteBuffer byteBuffer = this.A05;
        int i = this.A03 - 1;
        this.A03 = i;
        byteBuffer.put(i, (byte) 0);
        int length = bytes.length;
        if (this.A06) {
            throw AnonymousClass001.A0J("FlatBuffers: object serialization must not be nested.");
        }
        A03(this, 4, length);
        A03(this, 1, length);
        ByteBuffer byteBuffer2 = this.A05;
        int i2 = this.A03 - length;
        this.A03 = i2;
        byteBuffer2.position(i2);
        this.A05.put(bytes, 0, length);
        A01(this, length);
        return AbstractC44814L6t.A02(this);
    }

    public int A07(List list, boolean z) {
        int i = 0;
        if (list == null || (list.size() == 0 && z)) {
            return 0;
        }
        int[] iArr = new int[list.size()];
        Iterator it = list.iterator();
        while (it.hasNext()) {
            iArr[i] = A06(AnonymousClass001.A0h(it));
            i++;
        }
        return A00(iArr, z);
    }

    public int A08(Map map) {
        if (map == null) {
            return 0;
        }
        map.isEmpty();
        Set setEntrySet = map.entrySet();
        RXX rxx = new RXX();
        rxx.A00 = setEntrySet;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iA07 = A07(rxx, true);
        RXY rxy = new RXY();
        rxy.A00 = setEntrySet;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iA072 = A07(rxy, true);
        A09(2);
        A0A(0, iA07);
        A0A(1, iA072);
        return A04();
    }

    public void A09(int i) {
        if (this.A06) {
            throw AnonymousClass001.A0J("FlatBuffers: object serialization must not be nested.");
        }
        int[] iArr = this.A07;
        if (iArr == null || i > iArr.length) {
            this.A07 = new int[i];
        } else {
            Arrays.fill(iArr, 0, i, 0);
        }
        this.A04 = i;
        this.A02 = AbstractC44814L6t.A02(this);
        this.A06 = true;
    }

    public void A0A(int i, int i2) {
        if (i2 != 0) {
            A03(this, 4, 0);
            A01(this, (AbstractC44814L6t.A02(this) - i2) + 4);
            A02(this, i);
        }
    }

    public void A0B(int i, boolean z) {
        if (z) {
            A03(this, 1, 0);
            ByteBuffer byteBuffer = this.A05;
            int i2 = this.A03 - 1;
            this.A03 = i2;
            byteBuffer.put(i2, (byte) 1);
            A02(this, i);
        }
    }

    public void A0C(long j, int i) {
        if (j != 0) {
            A03(this, 8, 0);
            ByteBuffer byteBuffer = this.A05;
            int i2 = this.A03 - 8;
            this.A03 = i2;
            byteBuffer.putLong(i2, j);
            A02(this, i);
        }
    }
}
