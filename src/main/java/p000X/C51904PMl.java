package p000X;

import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.PMl */
/* loaded from: classes10.dex */
public final class C51904PMl extends QTW {
    public static final Logger A04 = AbstractC50863Ofy.A1A(C51904PMl.class);
    public static final boolean A05 = C54095Qou.A0P();
    public int A00;
    public C54615RDx A01;
    public final int A02;
    public final byte[] A03;

    public /* synthetic */ C51904PMl(Pl5 pl5) {
    }

    public static int A00(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int A01(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int A02(InterfaceC56188Rxm interfaceC56188Rxm, InterfaceC55988Rtp interfaceC55988Rtp) {
        int iA0I = ((AbstractC54610RDs) interfaceC56188Rxm).A0I(interfaceC55988Rtp);
        return A00(iA0I) + iA0I;
    }

    @Deprecated
    public static int A03(InterfaceC56188Rxm interfaceC56188Rxm, InterfaceC55988Rtp interfaceC55988Rtp, int i) {
        int iA09 = QTW.A09(i);
        return iA09 + iA09 + ((AbstractC54610RDs) interfaceC56188Rxm).A0I(interfaceC55988Rtp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public static int A04(String str) {
        int length;
        try {
            str = AbstractC54026QmW.A00(str);
            length = str;
        } catch (C52318PkZ unused) {
            length = str.getBytes(Qlj.A03).length;
        }
        return A00(length) + length;
    }

    public static C51904PMl A05(byte[] bArr, int i) {
        return new C51904PMl(bArr, i);
    }

    public static Pd5 A06(C51904PMl c51904PMl, Throwable th) {
        return new Pd5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(c51904PMl.A00), Integer.valueOf(c51904PMl.A02), 1), th);
    }

    private final void A07(String str) throws Pd5 {
        int iA01;
        int i = this.A00;
        try {
            int length = str.length();
            int iA00 = A00(length * 3);
            int iA002 = A00(length);
            if (iA002 == iA00) {
                int i2 = i + iA002;
                this.A00 = i2;
                iA01 = AbstractC54026QmW.A01(str, this.A03, i2, this.A02 - i2);
                this.A00 = i;
                A0E((iA01 - i) - iA002);
            } else {
                A0E(AbstractC54026QmW.A00(str));
                byte[] bArr = this.A03;
                int i3 = this.A00;
                iA01 = AbstractC54026QmW.A01(str, bArr, i3, this.A02 - i3);
            }
            this.A00 = iA01;
        } catch (C52318PkZ e) {
            this.A00 = i;
            A0Q(e, str);
        } catch (IndexOutOfBoundsException e2) {
            throw new Pd5(e2);
        }
    }

    private final int A09() {
        return this.A02 - this.A00;
    }

    private final void A0Q(C52318PkZ c52318PkZ, String str) throws Pd5 {
        A04.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) c52318PkZ);
        byte[] bytes = str.getBytes(Qlj.A03);
        try {
            int length = bytes.length;
            A0E(length);
            A0S(bytes, length);
        } catch (IndexOutOfBoundsException e) {
            throw new Pd5(e);
        }
    }

    private final void A0S(byte[] bArr, int i) {
        A0R(bArr, i);
    }

    public final void A0A() {
        if (A09() != 0) {
            throw AnonymousClass001.A0P("Did not write as much data as expected.");
        }
    }

    public final void A0B(byte b) throws Pd5 {
        try {
            byte[] bArr = this.A03;
            int i = this.A00;
            this.A00 = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw A06(this, e);
        }
    }

    public final void A0C(int i) throws Pd5 {
        try {
            byte[] bArr = this.A03;
            int i2 = this.A00;
            int i3 = i2 + 1;
            this.A00 = i3;
            AbstractC50863Ofy.A1C(i, bArr, i2);
            int i4 = i3 + 1;
            this.A00 = i4;
            AbstractC50863Ofy.A1C(i >> 8, bArr, i3);
            int i5 = i4 + 1;
            this.A00 = i5;
            AbstractC50863Ofy.A1C(i >> 16, bArr, i4);
            this.A00 = i5 + 1;
            AbstractC50863Ofy.A1C(i >> 24, bArr, i5);
        } catch (IndexOutOfBoundsException e) {
            throw A06(this, e);
        }
    }

    public final void A0D(int i) throws Pd5 {
        if (i >= 0) {
            A0E(i);
        } else {
            A0O(i);
        }
    }

    public final void A0E(int i) throws Pd5 {
        while ((i & (-128)) != 0) {
            try {
                byte[] bArr = this.A03;
                int i2 = this.A00;
                this.A00 = i2 + 1;
                AbstractC50863Ofy.A1C(i | 128, bArr, i2);
                i >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw A06(this, e);
            }
        }
        byte[] bArr2 = this.A03;
        int i3 = this.A00;
        this.A00 = i3 + 1;
        bArr2[i3] = (byte) i;
    }

    public final void A0F(int i, int i2) throws Pd5 {
        A0E((i << 3) | 5);
        A0C(i2);
    }

    public final void A0G(int i, int i2) throws Pd5 {
        A0E(i << 3);
        A0D(i2);
    }

    public final void A0H(int i, int i2) throws Pd5 {
        A0E((i << 3) | i2);
    }

    public final void A0I(int i, int i2) throws Pd5 {
        A0E(i << 3);
        A0E(i2);
    }

    public final void A0J(int i, long j) throws Pd5 {
        A0E((i << 3) | 1);
        A0N(j);
    }

    public final void A0K(int i, long j) throws Pd5 {
        A0E(i << 3);
        A0O(j);
    }

    public final void A0L(int i, String str) throws Pd5 {
        A0E((i << 3) | 2);
        A07(str);
    }

    public final void A0M(int i, boolean z) throws Pd5 {
        A0E(i << 3);
        A0B(z ? (byte) 1 : (byte) 0);
    }

    public final void A0N(long j) throws Pd5 {
        try {
            byte[] bArr = this.A03;
            int i = this.A00;
            int i2 = i + 1;
            this.A00 = i2;
            AbstractC50863Ofy.A1C((int) j, bArr, i);
            int i3 = i2 + 1;
            this.A00 = i3;
            AbstractC50866Og1.A0w(j, bArr, 8, i2);
            int i4 = i3 + 1;
            this.A00 = i4;
            AbstractC50866Og1.A0w(j, bArr, 16, i3);
            int i5 = i4 + 1;
            this.A00 = i5;
            AbstractC50866Og1.A0w(j, bArr, 24, i4);
            int i6 = i5 + 1;
            this.A00 = i6;
            AbstractC50866Og1.A0w(j, bArr, 32, i5);
            int i7 = i6 + 1;
            this.A00 = i7;
            AbstractC50866Og1.A0w(j, bArr, 40, i6);
            int i8 = i7 + 1;
            this.A00 = i8;
            AbstractC50866Og1.A0w(j, bArr, 48, i7);
            this.A00 = i8 + 1;
            AbstractC50866Og1.A0w(j, bArr, 56, i8);
        } catch (IndexOutOfBoundsException e) {
            throw A06(this, e);
        }
    }

    public final void A0O(long j) throws Pd5 {
        if (!A05 || this.A02 - this.A00 < 10) {
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr = this.A03;
                    int i = this.A00;
                    this.A00 = i + 1;
                    AbstractC50863Ofy.A1C(((int) j) | 128, bArr, i);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw A06(this, e);
                }
            }
            byte[] bArr2 = this.A03;
            int i2 = this.A00;
            this.A00 = i2 + 1;
            bArr2[i2] = (byte) j;
            return;
        }
        while (true) {
            long j2 = j & (-128);
            int i3 = (int) j;
            byte[] bArr3 = this.A03;
            int i4 = this.A00;
            this.A00 = i4 + 1;
            long j3 = i4;
            if (j2 == 0) {
                C54095Qou.A0O(bArr3, (byte) i3, j3);
                return;
            } else {
                C54095Qou.A0O(bArr3, (byte) ((i3 | 128) & 255), j3);
                j >>>= 7;
            }
        }
    }

    public final void A0P(RKT rkt, int i) throws Pd5 {
        A0E((i << 3) | 2);
        A0E(rkt.A05());
        rkt.A0A(this);
    }

    public final void A0R(byte[] bArr, int i) {
        try {
            System.arraycopy(bArr, 0, this.A03, this.A00, i);
            this.A00 += i;
        } catch (IndexOutOfBoundsException e) {
            throw new Pd5(String.format("Pos: %d, limit: %d, len: %d", AbstractC44815L6u.A1Z(Integer.valueOf(this.A00), this.A02, i)), e);
        }
    }

    public C51904PMl(byte[] bArr, int i) {
        this(null);
        int length = bArr.length;
        if (((length - i) | i) >= 0) {
            this.A03 = bArr;
            this.A00 = 0;
            this.A02 = i;
            return;
        }
        throw C18O.A0T("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", AbstractC44815L6u.A1Z(Integer.valueOf(length), 0, i));
    }

    public C51904PMl() {
        throw null;
    }
}
