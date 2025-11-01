package p000X;

import android.os.SystemClock;
import java.nio.MappedByteBuffer;

/* renamed from: X.0qN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20700qN {
    public byte A00;
    public int A02;
    public boolean A04;
    public final int A05;
    public final int A06;
    public final InterfaceC13780cP A07;
    public final MappedByteBuffer A08;
    public final byte[] A09;
    public final byte[] A0A;
    public final int[] A0B;
    public final int[] A0C;
    public final byte A0D;
    public final boolean A0E;
    public final boolean A0F;
    public boolean A03 = false;
    public int A01 = -1;

    private boolean A09(byte[] bArr, int i, boolean z) {
        boolean z2 = false;
        if (i != 0) {
            A01();
            MappedByteBuffer mappedByteBuffer = this.A08;
            int iPosition = mappedByteBuffer.position() + i;
            int i2 = this.A05;
            if (iPosition >= i2) {
                boolean zA08 = A08(z);
                int iPosition2 = i2 - mappedByteBuffer.position();
                mappedByteBuffer.put(bArr, 0, iPosition2);
                mappedByteBuffer.position(this.A06);
                mappedByteBuffer.put(bArr, iPosition2, i - iPosition2);
                z2 = zA08;
            } else {
                mappedByteBuffer.put(bArr, 0, i);
            }
            if (this.A02 == 0) {
                this.A02 = this.A06;
            }
        }
        return z2;
    }

    private int A00(int i) {
        MappedByteBuffer mappedByteBuffer;
        int iPosition;
        int i2 = this.A02;
        if (i2 == 0) {
            int i3 = this.A05;
            mappedByteBuffer = this.A08;
            iPosition = i3 - mappedByteBuffer.position();
        } else {
            mappedByteBuffer = this.A08;
            iPosition = i2 - mappedByteBuffer.position();
            if (iPosition < 0) {
                iPosition += this.A05 - this.A06;
            }
        }
        int[] iArr = this.A0C;
        int i4 = iArr[i - 1];
        byte[] bArr = this.A0A;
        int length = bArr.length;
        int length2 = this.A09.length;
        int i5 = i4 + length + length2;
        boolean z = false;
        while (i5 > iPosition) {
            byte b = 0;
            if (this.A02 != 0) {
                int iPosition2 = mappedByteBuffer.position();
                mappedByteBuffer.position(this.A02);
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        b = mappedByteBuffer.get();
                        break;
                    }
                    byte b2 = mappedByteBuffer.get();
                    if (i6 == 0 && b2 == 0) {
                        break;
                    }
                    if (mappedByteBuffer.position() >= this.A05) {
                        mappedByteBuffer.position(this.A06);
                    }
                    if (b2 != bArr[i6]) {
                        throw AnonymousClass001.A0P("Invalid start record marker");
                    }
                    i6++;
                }
                mappedByteBuffer.position(iPosition2);
                if (b > 0 && b <= ((byte) iArr.length)) {
                    int i7 = iArr[b - 1] + length + length2;
                    iPosition += i7;
                    int i8 = this.A02 + i7;
                    this.A02 = i8;
                    int i9 = this.A05;
                    if (i8 >= i9) {
                        this.A02 = (i8 - i9) + this.A06;
                    }
                    z = true;
                }
            }
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0s("Invalid type for next record: ", " space: ", " size: ", b, iPosition, i5));
        }
        int i10 = z ? iPosition - i5 : 0;
        if (this.A02 != 0) {
            if (z) {
            }
            return i10;
        }
        this.A02 = this.A06;
        A02();
        return i10;
    }

    private void A01() {
        int iPosition = this.A08.position();
        if (iPosition < this.A06) {
            throw AnonymousClass001.A0P("Writing on header");
        }
        if (iPosition >= this.A05) {
            throw AnonymousClass001.A0P("Wrote past buffer end");
        }
    }

    private void A02() {
        MappedByteBuffer mappedByteBuffer = this.A08;
        int iPosition = mappedByteBuffer.position();
        try {
            mappedByteBuffer.position(2);
            if (this.A0E) {
                mappedByteBuffer.putShort((short) this.A02);
            } else {
                mappedByteBuffer.putInt(this.A02);
            }
        } finally {
            mappedByteBuffer.position(iPosition);
        }
    }

    public static void A03(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
    }

    public static void A04(long j, byte[] bArr, int i) {
        bArr[i] = (byte) (j >>> 56);
        bArr[i + 1] = (byte) (j >>> 48);
        bArr[i + 2] = (byte) (j >>> 40);
        bArr[i + 3] = (byte) (j >>> 32);
        bArr[i + 4] = (byte) (j >>> 24);
        bArr[i + 5] = (byte) (j >>> 16);
        bArr[i + 6] = (byte) (j >>> 8);
        bArr[i + 7] = (byte) j;
    }

    public static void A05(C20700qN c20700qN) {
        if (!c20700qN.A03) {
            throw AnonymousClass001.A0P("Buffer not initialized before write");
        }
    }

    public static void A06(byte[] bArr, short s, int i) {
        bArr[i] = (byte) (s >>> 8);
        bArr[i + 1] = (byte) s;
    }

    private boolean A08(boolean z) {
        if (!z || this.A00 >= 127) {
            return false;
        }
        MappedByteBuffer mappedByteBuffer = this.A08;
        int iPosition = mappedByteBuffer.position();
        this.A00 = (byte) (this.A00 + 1);
        try {
            mappedByteBuffer.position(1);
            mappedByteBuffer.put(this.A00);
            return true;
        } finally {
            mappedByteBuffer.position(iPosition);
        }
    }

    public long A0A() {
        MappedByteBuffer mappedByteBuffer = this.A08;
        mappedByteBuffer.position(0);
        mappedByteBuffer.put(this.A0D);
        mappedByteBuffer.put((byte) 0);
        boolean z = this.A0E;
        int i = this.A06;
        if (z) {
            mappedByteBuffer.putShort((short) i);
        } else {
            mappedByteBuffer.putInt(i);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        mappedByteBuffer.putLong(jUptimeMillis);
        InterfaceC13780cP interfaceC13780cP = this.A07;
        if (interfaceC13780cP != null) {
            for (int i2 = 0; i2 < interfaceC13780cP.B2k(); i2++) {
                int iBEK = interfaceC13780cP.BEK(i2);
                if (iBEK == 1) {
                    mappedByteBuffer.put(interfaceC13780cP.Acx(i2));
                } else if (iBEK == 2) {
                    mappedByteBuffer.putShort(interfaceC13780cP.BDc(i2));
                } else if (iBEK == 4) {
                    mappedByteBuffer.putInt(interfaceC13780cP.Ats(i2));
                } else {
                    if (iBEK != 8) {
                        throw AbstractC10760Rg.A03("Invalid field size: ", iBEK);
                    }
                    mappedByteBuffer.putLong(interfaceC13780cP.AxO(i2));
                }
            }
        }
        mappedByteBuffer.put(new byte[this.A05 - i]);
        mappedByteBuffer.position(i);
        this.A03 = true;
        return jUptimeMillis;
    }

    public void A0C() {
        MappedByteBuffer mappedByteBuffer = this.A08;
        int i = this.A06;
        mappedByteBuffer.position(i);
        for (int i2 = i; i2 < this.A05; i2++) {
            mappedByteBuffer.put((byte) 0);
        }
        mappedByteBuffer.position(2);
        if (this.A0E) {
            mappedByteBuffer.putShort((short) i);
        } else {
            mappedByteBuffer.putInt(i);
        }
        mappedByteBuffer.position(i);
        this.A02 = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008a  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int[]] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0F(int i, byte... bArr) {
        MappedByteBuffer mappedByteBuffer;
        if (!this.A03) {
            A05(this);
        }
        boolean z = this.A0F;
        int iPosition = this.A0C;
        boolean z2 = true;
        int i2 = iPosition[i - 1] - 1;
        int length = bArr.length;
        try {
            if (z) {
                if (length < i2) {
                    return;
                }
                mappedByteBuffer = this.A08;
                this.A01 = mappedByteBuffer.position();
                int iA00 = A00(i);
                byte[] bArr2 = this.A0A;
                boolean zA09 = A09(bArr2, bArr2.length, true);
                if (!A09(new byte[]{(byte) i}, 1, true)) {
                    boolean z3 = zA09;
                    if (!A09(bArr, i2, true)) {
                        boolean z4 = z3;
                        byte[] bArr3 = this.A09;
                        if (!A09(bArr3, bArr3.length, true) && !z4) {
                            z2 = false;
                        }
                        if (iA00 > 0) {
                            iPosition = mappedByteBuffer.position();
                            A09(new byte[iA00], iA00, false);
                        }
                    }
                }
            } else {
                if (length < i2) {
                    return;
                }
                mappedByteBuffer = this.A08;
                this.A01 = mappedByteBuffer.position();
                int iA002 = A00(i);
                byte[] bArr4 = this.A0A;
                int length2 = bArr4.length;
                boolean zA092 = length2 == 0 ? false : A09(bArr4, length2, true);
                if (!A07((byte) i, true)) {
                    boolean z5 = zA092;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (!A07(bArr[i3], true)) {
                            boolean z6 = z5;
                            z5 = false;
                            if (z6) {
                                z5 = true;
                            }
                        }
                    }
                    byte[] bArr5 = this.A09;
                    int length3 = bArr5.length;
                    if ((length3 == 0 || !A09(bArr5, length3, true)) && !z5) {
                        z2 = false;
                    }
                    if (iA002 > 0) {
                        iPosition = mappedByteBuffer.position();
                        int i4 = 0;
                        do {
                            A07((byte) 0, false);
                            i4++;
                        } while (i4 < iA002);
                    }
                }
            }
            this.A04 = z2;
        } finally {
            mappedByteBuffer.position(iPosition);
        }
    }

    public C20700qN(InterfaceC13780cP interfaceC13780cP, MappedByteBuffer mappedByteBuffer, int[] iArr, byte b, int i, boolean z) {
        int iB2k;
        int iBEK;
        if (i <= 0) {
            throw AnonymousClass001.A0L("Invalid buffer size");
        }
        this.A0E = i <= 32767;
        this.A08 = mappedByteBuffer;
        this.A05 = i;
        this.A07 = interfaceC13780cP;
        if (interfaceC13780cP != null) {
            iB2k = interfaceC13780cP.B2k();
            iBEK = 0;
            for (int i2 = 0; i2 < iB2k; i2++) {
                iBEK += this.A07.BEK(i2);
            }
            if (iBEK > i) {
                throw AnonymousClass001.A0L("Header size too big");
            }
        } else {
            iB2k = 0;
            iBEK = 0;
        }
        this.A0B = new int[iB2k];
        int i3 = (this.A0E ? 2 : 4) + 10;
        if (this.A07 != null) {
            int iBEK2 = i3;
            for (int i4 = 0; i4 < iB2k; i4++) {
                if (i4 > 0) {
                    iBEK2 += this.A07.BEK(i4 - 1);
                }
                this.A0B[i4] = iBEK2;
            }
        }
        this.A0D = b;
        int i5 = iBEK + i3;
        this.A06 = i5;
        if (iArr.length >= 127) {
            throw AnonymousClass001.A0L("Too many record types");
        }
        this.A0C = iArr;
        int i6 = 0;
        for (int i7 : iArr) {
            if (i7 > i6) {
                i6 = i7;
            }
        }
        if (i6 > this.A05 - i5) {
            throw AbstractC10760Rg.A05("Record size of ", " too big", i6);
        }
        this.A0F = z;
        this.A0A = new byte[0];
        this.A09 = new byte[0];
    }

    private boolean A07(byte b, boolean z) {
        A01();
        MappedByteBuffer mappedByteBuffer = this.A08;
        mappedByteBuffer.put(b);
        if (mappedByteBuffer.position() < this.A05) {
            return false;
        }
        boolean zA08 = A08(z);
        mappedByteBuffer.position(this.A06);
        return zA08;
    }

    public void A0B() {
        A05(this);
        int i = this.A01;
        if (i == -1) {
            throw AnonymousClass001.A0P("Cannot remove");
        }
        int i2 = this.A05;
        MappedByteBuffer mappedByteBuffer = this.A08;
        if (i >= i2) {
            mappedByteBuffer.position(this.A06);
        } else {
            mappedByteBuffer.position(i);
        }
        try {
            mappedByteBuffer.put((byte) 0);
            if (this.A04) {
                this.A00 = (byte) (this.A00 - 1);
                mappedByteBuffer.position(1);
                mappedByteBuffer.put(this.A00);
                this.A04 = false;
            }
            mappedByteBuffer.position(this.A01);
            if (this.A01 == this.A06 && this.A00 == 0) {
                this.A02 = 0;
                A02();
            }
            this.A01 = -1;
        } finally {
        }
    }

    public void A0D(int i, byte b) {
        A05(this);
        int i2 = this.A0B[i];
        MappedByteBuffer mappedByteBuffer = this.A08;
        int iPosition = mappedByteBuffer.position();
        try {
            mappedByteBuffer.position(i2);
            mappedByteBuffer.put(b);
        } finally {
            mappedByteBuffer.position(iPosition);
        }
    }

    public void A0E(int i, long j) {
        A05(this);
        int i2 = this.A0B[i];
        MappedByteBuffer mappedByteBuffer = this.A08;
        int iPosition = mappedByteBuffer.position();
        try {
            mappedByteBuffer.position(i2);
            mappedByteBuffer.putLong(j);
        } finally {
            mappedByteBuffer.position(iPosition);
        }
    }
}
