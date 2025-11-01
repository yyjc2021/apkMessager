package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.8R0 */
/* loaded from: classes5.dex */
public final class C8R0 extends OutputStream implements InterfaceC39291nF {
    public static final byte[] A05 = new byte[0];
    public int A00;
    public byte[] A01;
    public int A02;
    public final C39311nH A03;
    public final LinkedList A04;

    public C8R0(C39311nH c39311nH) {
        this.A04 = new LinkedList();
        this.A03 = c39311nH;
        this.A01 = c39311nH == null ? new byte[500] : c39311nH.A02(2, 0);
    }

    public static void A00(C8R0 c8r0) {
        int i = c8r0.A02;
        byte[] bArr = c8r0.A01;
        int length = i + bArr.length;
        if (length < 0) {
            throw AnonymousClass001.A0P("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        c8r0.A02 = length;
        int iMax = Math.max(length >> 1, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        if (iMax > 131072) {
            iMax = 131072;
        }
        c8r0.A04.add(bArr);
        c8r0.A01 = new byte[iMax];
        c8r0.A00 = 0;
    }

    public void A01() {
        this.A02 = 0;
        this.A00 = 0;
        LinkedList linkedList = this.A04;
        if (linkedList.isEmpty()) {
            return;
        }
        linkedList.clear();
    }

    public void A02(int i) {
        if (this.A00 >= this.A01.length) {
            A00(this);
        }
        byte[] bArr = this.A01;
        int i2 = this.A00;
        this.A00 = i2 + 1;
        bArr[i2] = (byte) i;
    }

    public void A03(int i) {
        int i2 = this.A00;
        int i3 = i2 + 2;
        byte[] bArr = this.A01;
        if (i3 >= bArr.length) {
            A02(i >> 16);
            A02(i >> 8);
            A02(i);
            return;
        }
        int i4 = i2 + 1;
        this.A00 = i4;
        bArr[i2] = (byte) (i >> 16);
        int i5 = i4 + 1;
        this.A00 = i5;
        bArr[i4] = (byte) (i >> 8);
        this.A00 = i5 + 1;
        bArr[i5] = (byte) i;
    }

    public void A04(int i) {
        int i2 = this.A00;
        int i3 = i2 + 1;
        byte[] bArr = this.A01;
        if (i3 >= bArr.length) {
            A02(i >> 8);
            A02(i);
        } else {
            this.A00 = i3;
            bArr[i2] = (byte) (i >> 8);
            this.A00 = i3 + 1;
            bArr[i3] = (byte) i;
        }
    }

    public byte[] A05() {
        int i = this.A02 + this.A00;
        if (i == 0) {
            return A05;
        }
        byte[] bArr = new byte[i];
        LinkedList linkedList = this.A04;
        Iterator it = linkedList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i2, length);
            i2 += length;
        }
        System.arraycopy(this.A01, 0, bArr, i2, this.A00);
        int i3 = i2 + this.A00;
        if (i3 != i) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0q("Internal error: total len assumed to be ", ", copied ", " bytes", i, i3));
        }
        if (linkedList.isEmpty()) {
            return bArr;
        }
        A01();
        return bArr;
    }

    @Override // p000X.InterfaceC39291nF
    public C39311nH ACO() {
        return this.A03;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public C8R0(int i) {
        this.A04 = new LinkedList();
        this.A03 = null;
        this.A01 = new byte[i > 131072 ? 131072 : i];
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        A02(i);
    }

    public C8R0(byte[] bArr, int i) {
        this.A04 = new LinkedList();
        this.A03 = null;
        this.A01 = bArr;
        this.A00 = i;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        while (true) {
            byte[] bArr2 = this.A01;
            int length = bArr2.length;
            int i3 = this.A00;
            int iMin = Math.min(length - i3, i2);
            if (iMin > 0) {
                System.arraycopy(bArr, i, bArr2, i3, iMin);
                i += iMin;
                this.A00 += iMin;
                i2 -= iMin;
            }
            if (i2 <= 0) {
                return;
            } else {
                A00(this);
            }
        }
    }

    public C8R0() {
        this((C39311nH) null);
    }
}
