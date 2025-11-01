package p000X;

import com.facebook.common.dextricks.Constants;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class RI9 implements InterfaceC56108Rw8 {
    public static final RI9 $redex_init_class = null;
    public int A00;
    public int A01;
    public long A02;
    public final long A04;
    public final InterfaceC55595RlI A05;
    public byte[] A03 = new byte[65536];
    public final byte[] A06 = new byte[4096];

    static {
        C115885cg.A00("media3.extractor");
    }

    public RI9(InterfaceC55595RlI interfaceC55595RlI, long j, long j2) {
        this.A05 = interfaceC55595RlI;
        this.A02 = j;
        this.A04 = j2;
    }

    private int A00(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.A05.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw AbstractC50863Ofy.A0c();
    }

    private void A01(int i) {
        int i2 = this.A01 + i;
        byte[] bArr = this.A03;
        int length = bArr.length;
        if (i2 > length) {
            this.A03 = Arrays.copyOf(bArr, AbstractC50864Ofz.A04(length * 2, i2 + Constants.LOAD_RESULT_WITH_VDEX_ODEX, 65536 + i2));
        }
    }

    private void A02(int i) {
        int i2 = this.A00 - i;
        this.A00 = i2;
        this.A01 = 0;
        byte[] bArr = this.A03;
        byte[] bArr2 = i2 < bArr.length - Constants.LOAD_RESULT_WITH_VDEX_ODEX ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.A03 = bArr2;
    }

    private boolean A03(int i, boolean z) throws EOFException, InterruptedIOException {
        A01(i);
        int i2 = this.A00;
        int i3 = this.A01;
        int iA00 = i2 - i3;
        while (iA00 < i) {
            iA00 = A00(this.A03, i3, i, iA00, z);
            if (iA00 == -1) {
                return false;
            }
            i3 = this.A01;
            this.A00 = i3 + iA00;
        }
        this.A01 = i3 + i;
        return true;
    }

    @Override // p000X.InterfaceC56108Rw8
    public void A81(int i) throws EOFException, InterruptedIOException {
        A03(i, false);
    }

    @Override // p000X.InterfaceC56108Rw8
    public long B55() {
        return this.A02 + this.A01;
    }

    @Override // p000X.InterfaceC56108Rw8
    public long B6d() {
        return this.A02;
    }

    @Override // p000X.InterfaceC56108Rw8
    public int Cgo(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        int iMin;
        A01(i2);
        int i3 = this.A00;
        int i4 = this.A01;
        int i5 = i3 - i4;
        if (i5 == 0) {
            iMin = A00(this.A03, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.A00 += iMin;
        } else {
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(this.A03, this.A01, bArr, i, iMin);
        this.A01 += iMin;
        return iMin;
    }

    @Override // p000X.InterfaceC56108Rw8
    public void Cgq(byte[] bArr, int i, int i2) {
        Cgr(bArr, i, i2, false);
    }

    @Override // p000X.InterfaceC56108Rw8
    public boolean Cgr(byte[] bArr, int i, int i2, boolean z) {
        if (!A03(i2, z)) {
            return false;
        }
        System.arraycopy(this.A03, this.A01 - i2, bArr, i, i2);
        return true;
    }

    @Override // p000X.InterfaceC56108Rw8
    public boolean Ckv(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.A00;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.A03, 0, bArr, i, iMin);
            A02(iMin);
        }
        while (true) {
            if (iMin < i2) {
                if (iMin == -1) {
                    break;
                }
                iMin = A00(bArr, i, i2, iMin, z);
            } else if (iMin != -1) {
                this.A02 += iMin;
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC56108Rw8
    public void Cs1() {
        this.A01 = 0;
    }

    @Override // p000X.InterfaceC56108Rw8
    public int DB0(int i) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.A00, i);
        A02(iMin);
        if (iMin == 0) {
            iMin = A00(this.A06, 0, Math.min(i, 4096), 0, true);
        }
        if (iMin != -1) {
            this.A02 += iMin;
        }
        return iMin;
    }

    @Override // p000X.InterfaceC56108Rw8
    public void DB5(int i) throws EOFException, InterruptedIOException {
        DB6(i, false);
    }

    @Override // p000X.InterfaceC56108Rw8
    public boolean DB6(int i, boolean z) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.A00, i);
        A02(iMin);
        while (iMin < i) {
            if (iMin == -1) {
                return false;
            }
            iMin = A00(this.A06, -iMin, Math.min(i, 4096 + iMin), iMin, z);
        }
        if (iMin == -1) {
            return false;
        }
        this.A02 += iMin;
        return true;
    }

    @Override // p000X.InterfaceC56108Rw8
    public long getLength() {
        return this.A04;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @Override // p000X.InterfaceC56108Rw8, p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        int iA00;
        int i3 = this.A00;
        if (i3 != 0) {
            iA00 = Math.min(i3, i2);
            System.arraycopy(this.A03, 0, bArr, i, iA00);
            A02(iA00);
            if (iA00 == 0) {
                iA00 = A00(bArr, i, i2, 0, true);
            }
        }
        if (iA00 != -1) {
            this.A02 += iA00;
        }
        return iA00;
    }

    @Override // p000X.InterfaceC56108Rw8
    public void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        Ckv(bArr, i, i2, false);
    }
}
