package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Tcf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58787Tcf implements InterfaceC60179UCj {
    public int A00;
    public int A01;
    public ByteBuffer A02;
    public ByteBuffer A03;
    public int A04 = 0;
    public final C58455TGw A05;

    public AbstractC58787Tcf(C58438TFl c58438TFl, String str, int i) {
        this.A01 = i;
        this.A05 = new C58455TGw(c58438TFl, str, null);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        this.A02 = byteBufferAllocate;
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(0);
        this.A03 = byteBufferAllocate2;
        byteBufferAllocate2.order(byteOrder);
        this.A00 = 3970;
    }

    private int A01() {
        return Math.min((int) ((this.A03.capacity() * 1.0d) / this.A01), AbstractC56226RyZ.A0M(this.A02));
    }

    private long A02(int i, int i2) throws C56839SYc {
        if (i < 0) {
            throw new C56839SYc("Value Count is negative!");
        }
        long j = ((((i + 7) >> 3) + 7) / 8) * 8;
        return AbstractC57446SnR.A00(i2 == 0 ? j * 2 : j + AbstractC56225RyY.A0B(i * i2));
    }

    private void A03() throws C56839SYc {
        int i;
        int iA0B;
        int iA01 = A01() * 2;
        if (iA01 == 0 && (iA01 = this.A00) <= 0) {
            iA01 = 7940;
        }
        int i2 = this.A01;
        A02(iA01, i2);
        long jA02 = A02(iA01, i2);
        if (i2 != 0) {
            int i3 = (int) ((jA02 * 8.0d) / ((i2 * 8) + 1));
            while (true) {
                i = (int) (((((i3 + 7) >> 3) + 7) / 8) * 8);
                iA0B = AbstractC56225RyY.A0B(i3 * i2);
                if (i + iA0B <= jA02) {
                    break;
                } else {
                    i3--;
                }
            }
        } else {
            iA0B = (int) (jA02 / 2);
            i = iA0B;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iA0B);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        byteBufferAllocate.order(byteOrder);
        for (int i4 = 0; i4 < this.A03.capacity(); i4++) {
            byteBufferAllocate.put(i4, this.A03.get(i4));
        }
        this.A03 = byteBufferAllocate;
        for (int i5 = 0; i5 < this.A02.capacity(); i5++) {
            byteBufferAllocate2.put(i5, this.A02.get(i5));
        }
        this.A02 = byteBufferAllocate2;
        this.A00 = A01();
    }

    public void A04(int i) throws C56839SYc {
        while (i >= A01()) {
            A03();
        }
        AbstractC58549TNi.A01(i, this.A02);
    }

    @Override // p000X.InterfaceC60211UDq
    public boolean A8D() throws C56839SYc {
        int i;
        int iA0B;
        int i2 = this.A00;
        int i3 = this.A01;
        A02(i2, i3);
        clear();
        long jA02 = A02(this.A00, i3);
        if (i3 != 0) {
            int i4 = (int) ((jA02 * 8.0d) / ((i3 * 8) + 1));
            while (true) {
                i = (int) (((((i4 + 7) >> 3) + 7) / 8) * 8);
                iA0B = AbstractC56225RyY.A0B(i4 * i3);
                if (i + iA0B <= jA02) {
                    break;
                }
                i4--;
            }
        } else {
            iA0B = (int) (jA02 / 2);
            i = iA0B;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iA0B);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        byteBufferAllocate.order(byteOrder);
        this.A03 = byteBufferAllocate;
        this.A02 = byteBufferAllocate2;
        this.A00 = A01();
        return true;
    }

    @Override // p000X.InterfaceC60179UCj
    public List Aeb() {
        return Collections.emptyList();
    }

    @Override // p000X.InterfaceC60211UDq
    public C58455TGw Aog() {
        return this.A05;
    }

    @Override // p000X.InterfaceC60179UCj
    public List Aoi() {
        ArrayList arrayListA0u = AnonymousClass001.A0u(2);
        arrayListA0u.add(this.A02);
        arrayListA0u.add(this.A03);
        return arrayListA0u;
    }

    @Override // p000X.InterfaceC60211UDq
    public int B2c() {
        return AbstractC58549TNi.A00(this.A02, this.A04);
    }

    @Override // p000X.InterfaceC60211UDq
    public int BMh() {
        return this.A04;
    }

    @Override // p000X.InterfaceC60179UCj
    public void BU0(List list) {
        if (!list.isEmpty()) {
            throw AnonymousClass001.A0L("primitive type vector can not have children");
        }
    }

    @Override // p000X.InterfaceC60211UDq
    public void D00(int i) throws C56839SYc {
        A02(i, this.A01);
        this.A00 = i;
    }

    @Override // p000X.InterfaceC60211UDq
    public void D64(int i) {
        this.A04 = i;
        while (i > A01()) {
            try {
                A03();
            } catch (C56839SYc e) {
                e.printStackTrace();
            }
        }
    }

    @Override // p000X.InterfaceC60211UDq
    public void clear() {
        this.A04 = 0;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        this.A02 = byteBufferAllocate;
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(0);
        this.A03 = byteBufferAllocate2;
        byteBufferAllocate2.order(byteOrder);
    }

    @Override // p000X.InterfaceC60211UDq, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        clear();
    }
}
