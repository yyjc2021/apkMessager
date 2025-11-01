package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.google.protobuf.UnsafeUtil;
import java.util.logging.Level;
import java.util.logging.Logger;
import redex.C$StoreFenceHelper;

/* renamed from: X.PRk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51995PRk extends AbstractC54024QmR {
    public static final Logger A04 = AbstractC50863Ofy.A1A(C51995PRk.class);
    public static final boolean A05 = UnsafeUtil.A03;
    public int A00;
    public int A01;
    public C52745Psf A02;
    public byte[] A03;

    public C51995PRk() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static int A00(final int value) {
        if ((value & (-128)) == 0) {
            return 1;
        }
        if ((value & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & value) == 0) {
            return 3;
        }
        return (value & (-268435456)) == 0 ? 4 : 5;
    }

    public static int A01(long value) {
        if (((-128) & value) == 0) {
            return 1;
        }
        if (value < 0) {
            return 10;
        }
        int i = 2;
        if (((-34359738368L) & value) != 0) {
            i = 6;
            value >>>= 28;
        }
        if (((-2097152) & value) != 0) {
            i += 2;
            value >>>= 14;
        }
        return (value & (-16384)) != 0 ? i + 1 : i;
    }

    private final void A0A(byte[] value, int offset, int length) throws C52145Pcv {
        try {
            System.arraycopy(value, offset, this.A03, this.A01, length);
            this.A01 += length;
        } catch (IndexOutOfBoundsException e) {
            throw new C52145Pcv(AbstractC10760Rg.A0Z("CodedOutputStream was writing to a flat byte array and ran out of space.: ", String.format("Pos: %d, limit: %d, len: %d", AbstractC44815L6u.A1Z(Integer.valueOf(this.A01), this.A00, length))), e);
        }
    }

    public final void A02(byte value) throws C52145Pcv {
        try {
            byte[] bArr = this.A03;
            int i = this.A01;
            this.A01 = i + 1;
            bArr[i] = value;
        } catch (IndexOutOfBoundsException e) {
            throw new C52145Pcv(AbstractC50865Og0.A0t(Integer.valueOf(this.A01), this.A00), e);
        }
    }

    public final void A03(int value) {
        try {
            byte[] bArr = this.A03;
            int i = this.A01;
            int i2 = i + 1;
            this.A01 = i2;
            AbstractC50863Ofy.A1C(value, bArr, i);
            int i3 = i2 + 1;
            this.A01 = i3;
            AbstractC50863Ofy.A1C(value >> 8, bArr, i2);
            int i4 = i3 + 1;
            this.A01 = i4;
            AbstractC50863Ofy.A1C(value >> 16, bArr, i3);
            this.A01 = i4 + 1;
            AbstractC50863Ofy.A1C(value >> 24, bArr, i4);
        } catch (IndexOutOfBoundsException e) {
            throw new C52145Pcv(AbstractC50865Og0.A0t(Integer.valueOf(this.A01), this.A00), e);
        }
    }

    public final void A04(int value) {
        while ((value & (-128)) != 0) {
            try {
                byte[] bArr = this.A03;
                int i = this.A01;
                this.A01 = i + 1;
                bArr[i] = (byte) ((value & StringTreeSet.OFFSET_BASE_ENCODING) | 128);
                value >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new C52145Pcv(AbstractC50865Og0.A0t(Integer.valueOf(this.A01), this.A00), e);
            }
        }
        byte[] bArr2 = this.A03;
        int i2 = this.A01;
        this.A01 = i2 + 1;
        bArr2[i2] = (byte) value;
    }

    public final void A05(final int fieldNumber, final int value) {
        A04(fieldNumber << 3);
        if (value >= 0) {
            A04(value);
        } else {
            A08(value);
        }
    }

    public final void A06(final int fieldNumber, final String value) throws C52145Pcv {
        int iA00;
        AbstractC54024QmR.A04(this, fieldNumber);
        int i = this.A01;
        try {
            int length = value.length();
            int iA002 = A00(length * 3);
            int iA003 = A00(length);
            if (iA003 == iA002) {
                int i2 = i + iA003;
                this.A01 = i2;
                iA00 = AbstractC53649QUt.A00.A00(value, this.A03, i2, this.A00 - i2);
                this.A01 = i;
                A04((iA00 - i) - iA003);
            } else {
                A04(AbstractC53649QUt.A00(value));
                byte[] bArr = this.A03;
                int i3 = this.A01;
                iA00 = AbstractC53649QUt.A00.A00(value, bArr, i3, this.A00 - i3);
            }
            this.A01 = iA00;
        } catch (C52320Pkb e) {
            this.A01 = i;
            A04.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
            byte[] bytes = value.getBytes(AbstractC53354QDk.A04);
            try {
                int length2 = bytes.length;
                A04(length2);
                A0A(bytes, 0, length2);
            } catch (IndexOutOfBoundsException e2) {
                throw new C52145Pcv("CodedOutputStream was writing to a flat byte array and ran out of space.", e2);
            }
        } catch (IndexOutOfBoundsException e3) {
            throw new C52145Pcv("CodedOutputStream was writing to a flat byte array and ran out of space.", e3);
        }
    }

    public final void A07(long value) {
        try {
            byte[] bArr = this.A03;
            int i = this.A01;
            int i2 = i + 1;
            this.A01 = i2;
            AbstractC50863Ofy.A1C((int) value, bArr, i);
            int i3 = i2 + 1;
            this.A01 = i3;
            AbstractC50866Og1.A0w(value, bArr, 8, i2);
            int i4 = i3 + 1;
            this.A01 = i4;
            AbstractC50866Og1.A0w(value, bArr, 16, i3);
            int i5 = i4 + 1;
            this.A01 = i5;
            AbstractC50866Og1.A0w(value, bArr, 24, i4);
            int i6 = i5 + 1;
            this.A01 = i6;
            AbstractC50866Og1.A0w(value, bArr, 32, i5);
            int i7 = i6 + 1;
            this.A01 = i7;
            AbstractC50866Og1.A0w(value, bArr, 40, i6);
            int i8 = i7 + 1;
            this.A01 = i8;
            AbstractC50866Og1.A0w(value, bArr, 48, i7);
            this.A01 = i8 + 1;
            AbstractC50866Og1.A0w(value, bArr, 56, i8);
        } catch (IndexOutOfBoundsException e) {
            throw new C52145Pcv(AbstractC50865Og0.A0t(Integer.valueOf(this.A01), this.A00), e);
        }
    }

    public final void A08(long value) {
        if (!A05 || this.A00 - this.A01 < 10) {
            while ((value & (-128)) != 0) {
                try {
                    byte[] bArr = this.A03;
                    int i = this.A01;
                    this.A01 = i + 1;
                    bArr[i] = (byte) ((((int) value) & StringTreeSet.OFFSET_BASE_ENCODING) | 128);
                    value >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new C52145Pcv(AbstractC50865Og0.A0t(Integer.valueOf(this.A01), this.A00), e);
                }
            }
            byte[] bArr2 = this.A03;
            int i2 = this.A01;
            this.A01 = i2 + 1;
            bArr2[i2] = (byte) value;
            return;
        }
        while (true) {
            long j = value & (-128);
            byte[] bArr3 = this.A03;
            int i3 = this.A01;
            this.A01 = i3 + 1;
            long j2 = i3;
            int i4 = (int) value;
            if (j == 0) {
                UnsafeUtil.A07(bArr3, (byte) i4, j2);
                return;
            } else {
                UnsafeUtil.A07(bArr3, (byte) ((i4 & StringTreeSet.OFFSET_BASE_ENCODING) | 128), j2);
                value >>>= 7;
            }
        }
    }

    public final void A09(final RKS fieldNumber, final int value) throws C52145Pcv {
        AbstractC54024QmR.A04(this, value);
        A04(fieldNumber.A02());
        C51997PRm c51997PRm = (C51997PRm) fieldNumber;
        A0A(c51997PRm.bytes, c51997PRm.A05(), c51997PRm.A02());
    }
}
