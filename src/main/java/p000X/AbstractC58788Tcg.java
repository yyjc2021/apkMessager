package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Tcg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58788Tcg implements InterfaceC60179UCj {
    public static final byte[] A08 = new byte[0];
    public ByteBuffer A03;
    public ByteBuffer A04;
    public ByteBuffer A05;
    public final C58455TGw A07;
    public int A01 = 31760;
    public int A02 = 3969;
    public int A06 = 0;
    public int A00 = -1;

    public AbstractC58788Tcg(C58438TFl c58438TFl, String str) {
        this.A07 = new C58455TGw(c58438TFl, str, null);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        this.A03 = byteBufferAllocate;
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(0);
        this.A04 = byteBufferAllocate2;
        byteBufferAllocate2.order(byteOrder);
        ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(0);
        this.A05 = byteBufferAllocate3;
        byteBufferAllocate3.order(byteOrder);
    }

    private int A00() {
        return Math.min(Math.max(((int) ((this.A03.capacity() * 1.0d) / 4.0d)) - 1, 0), AbstractC56226RyZ.A0M(this.A04));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01() throws C56839SYc {
        int iA0B;
        int iA0B2;
        int iCapacity = (this.A03.capacity() / 4) * 2;
        if (iCapacity == 0) {
            int i = this.A02;
            iCapacity = 7942;
            if (i > 0) {
                iCapacity = i + 1;
                if (iCapacity + 1 < 0) {
                    throw new C56839SYc("Value Count cannot be Negative!");
                }
            }
        } else if (iCapacity + 1 < 0) {
        }
        if (iCapacity < 0) {
            throw new C56839SYc("Value Count cannot be Negative!");
        }
        long jA00 = AbstractC57446SnR.A00((((((iCapacity + 7) >> 3) + 7) / 8) * 8) + AbstractC56225RyY.A0B(iCapacity * 4));
        int i2 = (int) ((jA00 * 8.0d) / 33.0d);
        while (true) {
            iA0B = AbstractC56225RyY.A0B((i2 + 7) >> 3);
            iA0B2 = AbstractC56225RyY.A0B(i2 * 4);
            if (iA0B + iA0B2 <= jA00) {
                break;
            } else {
                i2--;
            }
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iA0B2);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(iA0B);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        byteBufferAllocate.order(byteOrder);
        byteBufferAllocate.order(byteOrder);
        for (int i3 = 0; i3 < this.A03.capacity(); i3++) {
            byteBufferAllocate.position(i3);
            byteBufferAllocate.put(this.A03.get(i3));
        }
        this.A03 = byteBufferAllocate;
        byteBufferAllocate2.order(byteOrder);
        for (int i4 = 0; i4 < this.A04.capacity(); i4++) {
            byteBufferAllocate2.position(i4);
            byteBufferAllocate2.put(this.A04.get(i4));
        }
        this.A04 = byteBufferAllocate2;
        this.A02 = A00();
    }

    private void A02() {
        ByteBuffer byteBuffer;
        int i = 0;
        this.A04.position(0);
        this.A03.position(0);
        int i2 = this.A06;
        if (i2 == 0) {
            this.A04.position(0);
            this.A03.position(0);
            byteBuffer = this.A05;
        } else {
            this.A04.position((i2 + 7) >> 3);
            byteBuffer = this.A03;
            i = (this.A06 + 1) * 4;
        }
        byteBuffer.position(i);
    }

    public static final void A03(AbstractC58788Tcg abstractC58788Tcg, int i) {
        int i2 = abstractC58788Tcg.A00;
        while (true) {
            i2++;
            if (i2 >= i) {
                abstractC58788Tcg.A00 = i - 1;
                return;
            }
            int i3 = abstractC58788Tcg.A03.getInt(i2 * 4);
            abstractC58788Tcg.A03.position((i2 + 1) * 4);
            abstractC58788Tcg.A03.putInt(i3);
            abstractC58788Tcg.A05.position(i3);
        }
    }

    public void A04(int i) throws C56839SYc {
        while (i >= AbstractC56226RyZ.A0M(this.A04)) {
            A01();
        }
        AbstractC58549TNi.A02(i, this.A04);
    }

    public void A05(int i) throws C56839SYc {
        while (i >= AbstractC56226RyZ.A0M(this.A04)) {
            A01();
        }
        AbstractC58549TNi.A01(i, this.A04);
    }

    public final void A06(int i, int i2) throws C56839SYc {
        while (i >= A00()) {
            A01();
        }
        int i3 = this.A03.getInt(i * 4);
        while (this.A05.capacity() < i3 + i2) {
            int iCapacity = this.A05.capacity();
            long j = iCapacity * 2;
            if (j == 0) {
                int i4 = this.A01;
                j = i4 > 0 ? i4 : 63520L;
            }
            long jA00 = AbstractC57446SnR.A00(j);
            if (jA00 < 1) {
                throw new C56839SYc("newAllocationSize is < 1");
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) jA00);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            for (int i5 = 0; i5 < iCapacity; i5++) {
                byteBufferAllocate.position(i5);
                byteBufferAllocate.put(this.A05.get(i5));
            }
            byteBufferAllocate.position(iCapacity);
            this.A05 = byteBufferAllocate;
            this.A01 = byteBufferAllocate.capacity();
        }
    }

    @Override // p000X.InterfaceC60211UDq
    public boolean A8D() throws C56839SYc {
        int iA0B;
        int iA0B2;
        if (this.A02 + 1 < 0) {
            throw new C56839SYc("Value Count cannot be Negative!");
        }
        clear();
        int i = this.A01;
        int i2 = this.A02;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        this.A05 = byteBufferAllocate;
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        if (i2 + 1 < 0) {
            throw new C56839SYc("Value Count cannot be Negative!");
        }
        long jA00 = AbstractC57446SnR.A00((((((r1 + 7) >> 3) + 7) / 8) * 8) + AbstractC56225RyY.A0B(r1 * 4));
        int i3 = (int) ((jA00 * 8.0d) / 33.0d);
        while (true) {
            iA0B = AbstractC56225RyY.A0B((i3 + 7) >> 3);
            iA0B2 = AbstractC56225RyY.A0B(i3 * 4);
            if (iA0B + iA0B2 <= jA00) {
                break;
            }
            i3--;
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(iA0B2);
        ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(iA0B);
        byteBufferAllocate2.order(byteOrder);
        byteBufferAllocate2.order(byteOrder);
        this.A03 = byteBufferAllocate2;
        this.A04 = byteBufferAllocate3;
        for (int i4 = 0; i4 < this.A03.capacity(); i4++) {
            this.A03.put(i4, (byte) 0);
        }
        this.A03.position(0);
        for (int i5 = 0; i5 < this.A04.capacity(); i5++) {
            this.A04.put(i5, (byte) 0);
        }
        this.A04.position(0);
        this.A02 = A00();
        this.A01 = this.A05.capacity();
        return true;
    }

    @Override // p000X.InterfaceC60179UCj
    public List Aeb() {
        return Collections.emptyList();
    }

    @Override // p000X.InterfaceC60211UDq
    public C58455TGw Aog() {
        return this.A07;
    }

    @Override // p000X.InterfaceC60179UCj
    public List Aoi() {
        ArrayList arrayListA0u = AnonymousClass001.A0u(3);
        A02();
        arrayListA0u.add(this.A04);
        arrayListA0u.add(this.A03);
        arrayListA0u.add(this.A05);
        return arrayListA0u;
    }

    @Override // p000X.InterfaceC60211UDq
    public int B2c() {
        return AbstractC58549TNi.A00(this.A04, this.A06);
    }

    @Override // p000X.InterfaceC60211UDq
    public int BMh() {
        return this.A06;
    }

    @Override // p000X.InterfaceC60179UCj
    public void BU0(List list) {
        if (!list.isEmpty()) {
            throw AnonymousClass001.A0L("primitive type vector can not have children");
        }
    }

    @Override // p000X.InterfaceC60211UDq
    public void D00(int i) throws C56839SYc {
        long j = i * 8;
        if (i + 1 < 0) {
            throw new C56839SYc("Value Count cannot be Negative!");
        }
        this.A01 = (int) j;
        this.A02 = i;
    }

    @Override // p000X.InterfaceC60211UDq
    public void D64(int i) throws C56839SYc {
        if (i < 0) {
            throw new C56839SYc("Value Count cannot be Negative!");
        }
        this.A06 = i;
        while (i > A00()) {
            A01();
        }
        A03(this, i);
        this.A00 = i - 1;
        A02();
    }

    @Override // p000X.InterfaceC60211UDq
    public void clear() {
        this.A04 = ByteBuffer.allocate(0);
        this.A05 = ByteBuffer.allocate(0);
        this.A03 = ByteBuffer.allocate(0);
        this.A00 = -1;
        this.A06 = 0;
    }

    @Override // p000X.InterfaceC60211UDq, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        clear();
    }
}
