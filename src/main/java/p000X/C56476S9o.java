package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.S9o */
/* loaded from: classes11.dex */
public final class C56476S9o extends AbstractC58789Tch implements InterfaceC60179UCj {
    public static final InterfaceC60179UCj A08 = C58786Tce.A00;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C58438TFl A04;
    public InterfaceC60179UCj A05;
    public ByteBuffer A06;
    public ByteBuffer A07;

    private int A00() {
        return Math.min(Math.max(((int) ((this.A06.capacity() * 1.0d) / 4.0d)) - 1, 0), AbstractC56226RyZ.A0M(this.A07));
    }

    private void A01() throws C56839SYc {
        int iCapacity = this.A06.capacity();
        long j = this.A00;
        long j2 = iCapacity;
        if (j < j2) {
            j = j2;
        }
        int iA00 = (int) AbstractC57446SnR.A00(j * 2);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iA00);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        for (int i = 0; i < iCapacity; i++) {
            byteBufferAllocate.put(i, this.A06.get(i));
        }
        this.A06 = byteBufferAllocate;
        this.A00 = iA00;
        int iCapacity2 = this.A07.capacity();
        long j3 = this.A03;
        long j4 = iCapacity2;
        if (j3 < j4) {
            j3 = j4;
        }
        long jA00 = AbstractC57446SnR.A00(j3 * 2);
        if (jA00 < 1 || jA00 > AbstractC58789Tch.A01) {
            throw new C56839SYc("Realloc failed!");
        }
        int i2 = (int) jA00;
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i2);
        byteBufferAllocate2.order(byteOrder);
        for (int i3 = 0; i3 < iCapacity2; i3++) {
            byteBufferAllocate2.put(i3, this.A07.get(i3));
        }
        this.A07 = byteBufferAllocate2;
        this.A03 = i2;
    }

    public int A02(int i) throws C56839SYc {
        while (i >= A00()) {
            A01();
        }
        int i2 = this.A02;
        while (i2 <= i) {
            int i3 = this.A06.getInt(i2 * 4);
            i2++;
            this.A06.putInt(i2 * 4, i3);
        }
        AbstractC58549TNi.A02(i, this.A07);
        int i4 = i + 1;
        this.A02 = i4;
        return this.A06.getInt(i4 * 4);
    }

    @Override // p000X.InterfaceC60211UDq
    public boolean A8D() {
        try {
            clear();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
            this.A07 = byteBufferAllocate;
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocate.order(byteOrder);
            this.A03 = i;
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i);
            this.A06 = byteBufferAllocate2;
            byteBufferAllocate2.order(byteOrder);
            this.A00 = i;
            boolean zA8D = this.A05.A8D();
            if (!zA8D) {
                clear();
            }
            return zA8D;
        } finally {
            clear();
        }
    }

    @Override // p000X.InterfaceC60179UCj
    public List Aeb() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(this.A05);
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC60211UDq
    public C58455TGw Aog() {
        return new C58455TGw(this.A04, super.A00, Collections.singletonList(this.A05.Aog()));
    }

    @Override // p000X.InterfaceC60179UCj
    public List Aoi() {
        ByteBuffer byteBuffer;
        ArrayList arrayListA0u = AnonymousClass001.A0u(2);
        int i = 0;
        this.A07.position(0);
        this.A06.position(0);
        int i2 = this.A01;
        ByteBuffer byteBuffer2 = this.A07;
        if (i2 == 0) {
            byteBuffer2.position(0);
            byteBuffer = this.A06;
        } else {
            byteBuffer2.position((i2 + 7) >> 3);
            byteBuffer = this.A06;
            i = (this.A01 + 1) * 4;
        }
        byteBuffer.position(i);
        arrayListA0u.add(this.A07);
        arrayListA0u.add(this.A06);
        return arrayListA0u;
    }

    @Override // p000X.InterfaceC60211UDq
    public int B2c() {
        return AbstractC58549TNi.A00(this.A07, this.A01);
    }

    @Override // p000X.InterfaceC60211UDq
    public int BMh() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60179UCj
    public void BU0(List list) {
        if (list.size() != 1) {
            throw AnonymousClass002.A05(list, "Lists have only one child. Found: ", AnonymousClass001.A0k());
        }
        C58455TGw c58455TGw = (C58455TGw) C18N.A0p(list);
        C58438TFl c58438TFl = c58455TGw.A00;
        InterfaceC60179UCj interfaceC60179UCjA00 = c58438TFl.A00.A00().A00(c58438TFl, "$data$");
        this.A05 = interfaceC60179UCjA00;
        interfaceC60179UCjA00.BU0(c58455TGw.A02);
    }

    @Override // p000X.InterfaceC60211UDq
    public void D00(int i) {
        this.A03 = (i + 7) >> 3;
        this.A00 = (i + 1) * 4;
        InterfaceC60179UCj interfaceC60179UCj = this.A05;
        if ((interfaceC60179UCj instanceof AbstractC58787Tcf) || (interfaceC60179UCj instanceof AbstractC58788Tcg)) {
            i *= 5;
        }
        interfaceC60179UCj.D00(i);
    }

    @Override // p000X.InterfaceC60211UDq
    public void D64(int i) throws C56839SYc {
        int i2;
        this.A01 = i;
        if (i <= 0) {
            if (i == 0) {
                i2 = 0;
            }
            this.A05.D64(i2);
        } else {
            while (i > A00()) {
                A01();
            }
            int i3 = this.A02;
            while (i3 < i) {
                int i4 = this.A06.getInt(i3 * 4);
                i3++;
                this.A06.putInt(i3 * 4, i4);
            }
        }
        i2 = this.A06.getInt(this.A02 * 4);
        this.A05.D64(i2);
    }
}
