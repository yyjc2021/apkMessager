package com.google.repack.protobuf;

import com.facebook.common.dextricks.StringTreeSet;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC51192OmL;
import p000X.AbstractC51203Omc;
import p000X.AbstractC51206Omg;
import p000X.AbstractC53355QDl;
import p000X.C51188OmG;
import p000X.C51193OmM;
import p000X.C51204Omd;
import p000X.C51205Omf;
import p000X.C52321Pkc;
import p000X.PTR;
import p000X.Pcw;

/* loaded from: classes10.dex */
public abstract class CodedOutputStream extends AbstractC51206Omg {
    public static final Logger A01 = AbstractC50863Ofy.A1A(CodedOutputStream.class);
    public static final boolean A02 = C51188OmG.A04;
    public C51205Omf A00;

    public static int A01(final int value) {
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

    public static int A02(long value) {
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

    private void A0I(byte[] value, int offset, int length) throws IOException {
        if (this instanceof C51204Omd) {
            C51204Omd.A00((C51204Omd) this, value, offset, length);
        } else {
            PTR.A07((PTR) this, value, offset, length);
        }
    }

    public void A03(byte value) throws IOException {
        if (this instanceof C51204Omd) {
            C51204Omd c51204Omd = (C51204Omd) this;
            try {
                byte[] bArr = c51204Omd.A02;
                int i = c51204Omd.A00;
                c51204Omd.A00 = i + 1;
                bArr[i] = value;
                return;
            } catch (IndexOutOfBoundsException e) {
                throw new Pcw(AbstractC50865Og0.A0t(Integer.valueOf(c51204Omd.A00), c51204Omd.A01), e);
            }
        }
        PTR ptr = (PTR) this;
        if (ptr.A01 == ptr.A00) {
            PTR.A00(ptr);
        }
        byte[] bArr2 = ptr.A04;
        int i2 = ptr.A01;
        ptr.A01 = i2 + 1;
        bArr2[i2] = value;
        ptr.A02++;
    }

    public void A04(int value) throws IOException {
        if (this instanceof PTR) {
            PTR ptr = (PTR) this;
            PTR.A06(ptr, 4);
            ptr.A0J(value);
            return;
        }
        C51204Omd c51204Omd = (C51204Omd) this;
        try {
            byte[] bArr = c51204Omd.A02;
            int i = c51204Omd.A00;
            int i2 = i + 1;
            c51204Omd.A00 = i2;
            AbstractC50863Ofy.A1C(value, bArr, i);
            int i3 = i2 + 1;
            c51204Omd.A00 = i3;
            AbstractC50863Ofy.A1C(value >> 8, bArr, i2);
            int i4 = i3 + 1;
            c51204Omd.A00 = i4;
            AbstractC50863Ofy.A1C(value >> 16, bArr, i3);
            c51204Omd.A00 = i4 + 1;
            AbstractC50863Ofy.A1C(value >> 24, bArr, i4);
        } catch (IndexOutOfBoundsException e) {
            throw new Pcw(AbstractC50865Og0.A0t(Integer.valueOf(c51204Omd.A00), c51204Omd.A01), e);
        }
    }

    public void A05(int value) {
        if (!(this instanceof C51204Omd)) {
            PTR ptr = (PTR) this;
            PTR.A06(ptr, 5);
            ptr.A0K(value);
            return;
        }
        C51204Omd c51204Omd = (C51204Omd) this;
        while ((value & (-128)) != 0) {
            try {
                byte[] bArr = c51204Omd.A02;
                int i = c51204Omd.A00;
                c51204Omd.A00 = i + 1;
                bArr[i] = (byte) ((value & StringTreeSet.OFFSET_BASE_ENCODING) | 128);
                value >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new Pcw(AbstractC50865Og0.A0t(Integer.valueOf(c51204Omd.A00), c51204Omd.A01), e);
            }
        }
        byte[] bArr2 = c51204Omd.A02;
        int i2 = c51204Omd.A00;
        c51204Omd.A00 = i2 + 1;
        bArr2[i2] = (byte) value;
    }

    public void A08(int fieldNumber, int value) throws IOException {
        if (!(this instanceof PTR)) {
            A05((fieldNumber << 3) | 5);
            A04(value);
        } else {
            PTR ptr = (PTR) this;
            PTR.A06(ptr, 14);
            ptr.A0K((fieldNumber << 3) | 5);
            ptr.A0J(value);
        }
    }

    public void A09(int fieldNumber, int value) throws IOException {
        if (this instanceof C51204Omd) {
            A05(fieldNumber << 3);
            if (value >= 0) {
                A05(value);
                return;
            } else {
                A0F(value);
                return;
            }
        }
        PTR ptr = (PTR) this;
        PTR.A06(ptr, 20);
        ptr.A0K(fieldNumber << 3);
        if (value >= 0) {
            ptr.A0K(value);
        } else {
            ptr.A0M(value);
        }
    }

    public void A0A(int fieldNumber, int value) throws IOException {
        if (!(this instanceof PTR)) {
            A05(fieldNumber << 3);
            A05(value);
        } else {
            PTR ptr = (PTR) this;
            PTR.A06(ptr, 20);
            ptr.A0K(fieldNumber << 3);
            ptr.A0K(value);
        }
    }

    public void A0B(int fieldNumber, long value) throws IOException {
        if (!(this instanceof PTR)) {
            A05((fieldNumber << 3) | 1);
            A0E(value);
        } else {
            PTR ptr = (PTR) this;
            PTR.A06(ptr, 18);
            ptr.A0K((fieldNumber << 3) | 1);
            ptr.A0L(value);
        }
    }

    public void A0C(int fieldNumber, long value) throws IOException {
        if (!(this instanceof PTR)) {
            A05(fieldNumber << 3);
            A0F(value);
        } else {
            PTR ptr = (PTR) this;
            PTR.A06(ptr, 20);
            ptr.A0K(fieldNumber << 3);
            ptr.A0M(value);
        }
    }

    public void A0D(int i, boolean z) throws IOException {
        if (this instanceof C51204Omd) {
            A05(i << 3);
            A03(z ? (byte) 1 : (byte) 0);
            return;
        }
        PTR ptr = (PTR) this;
        PTR.A06(ptr, 11);
        ptr.A0K(i << 3);
        byte b = z ? (byte) 1 : (byte) 0;
        byte[] bArr = ptr.A04;
        int i2 = ptr.A01;
        ptr.A01 = i2 + 1;
        bArr[i2] = b;
        ptr.A02++;
    }

    public void A0E(long value) throws IOException {
        if (this instanceof PTR) {
            PTR ptr = (PTR) this;
            PTR.A06(ptr, 8);
            ptr.A0L(value);
            return;
        }
        C51204Omd c51204Omd = (C51204Omd) this;
        try {
            byte[] bArr = c51204Omd.A02;
            int i = c51204Omd.A00;
            int i2 = i + 1;
            c51204Omd.A00 = i2;
            AbstractC50863Ofy.A1C((int) value, bArr, i);
            int i3 = i2 + 1;
            c51204Omd.A00 = i3;
            AbstractC50866Og1.A0w(value, bArr, 8, i2);
            int i4 = i3 + 1;
            c51204Omd.A00 = i4;
            AbstractC50866Og1.A0w(value, bArr, 16, i3);
            int i5 = i4 + 1;
            c51204Omd.A00 = i5;
            AbstractC50866Og1.A0w(value, bArr, 24, i4);
            int i6 = i5 + 1;
            c51204Omd.A00 = i6;
            AbstractC50866Og1.A0w(value, bArr, 32, i5);
            int i7 = i6 + 1;
            c51204Omd.A00 = i7;
            AbstractC50866Og1.A0w(value, bArr, 40, i6);
            int i8 = i7 + 1;
            c51204Omd.A00 = i8;
            AbstractC50866Og1.A0w(value, bArr, 48, i7);
            c51204Omd.A00 = i8 + 1;
            AbstractC50866Og1.A0w(value, bArr, 56, i8);
        } catch (IndexOutOfBoundsException e) {
            throw new Pcw(AbstractC50865Og0.A0t(Integer.valueOf(c51204Omd.A00), c51204Omd.A01), e);
        }
    }

    public void A0F(long value) throws IOException {
        if (this instanceof PTR) {
            PTR ptr = (PTR) this;
            PTR.A06(ptr, 10);
            ptr.A0M(value);
            return;
        }
        C51204Omd c51204Omd = (C51204Omd) this;
        if (!A02 || c51204Omd.A01 - c51204Omd.A00 < 10) {
            while ((value & (-128)) != 0) {
                try {
                    byte[] bArr = c51204Omd.A02;
                    int i = c51204Omd.A00;
                    c51204Omd.A00 = i + 1;
                    bArr[i] = (byte) ((((int) value) & StringTreeSet.OFFSET_BASE_ENCODING) | 128);
                    value >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new Pcw(AbstractC50865Og0.A0t(Integer.valueOf(c51204Omd.A00), c51204Omd.A01), e);
                }
            }
            byte[] bArr2 = c51204Omd.A02;
            int i2 = c51204Omd.A00;
            c51204Omd.A00 = i2 + 1;
            bArr2[i2] = (byte) value;
            return;
        }
        while (true) {
            long j = value & (-128);
            byte[] bArr3 = c51204Omd.A02;
            int i3 = c51204Omd.A00;
            c51204Omd.A00 = i3 + 1;
            long j2 = i3;
            int i4 = (int) value;
            if (j == 0) {
                C51188OmG.A07(bArr3, (byte) i4, j2);
                return;
            } else {
                C51188OmG.A07(bArr3, (byte) ((i4 & StringTreeSet.OFFSET_BASE_ENCODING) | 128), j2);
                value >>>= 7;
            }
        }
    }

    public void A0G(final AbstractC51192OmL value) throws IOException {
        A05(value.A02());
        C51193OmM c51193OmM = (C51193OmM) value;
        A0I(c51193OmM.bytes, c51193OmM.A06(), c51193OmM.A02());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.PTR, com.google.repack.protobuf.CodedOutputStream] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.google.repack.protobuf.CodedOutputStream] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.Omd, com.google.repack.protobuf.CodedOutputStream] */
    public void A0H(String value) throws IOException {
        ?? r4;
        int iA00;
        int iA01;
        int iA012;
        if (this instanceof C51204Omd) {
            r4 = (C51204Omd) this;
            int i = r4.A00;
            try {
                int length = value.length();
                int iA013 = A01(length * 3);
                int iA014 = A01(length);
                if (iA014 == iA013) {
                    int i2 = i + iA014;
                    r4.A00 = i2;
                    iA012 = AbstractC51203Omc.A00.A01(value, r4.A02, i2, r4.A01 - i2);
                    r4.A00 = i;
                    r4.A05((iA012 - i) - iA014);
                } else {
                    r4.A05(AbstractC51203Omc.A00(value));
                    byte[] bArr = r4.A02;
                    int i3 = r4.A00;
                    iA012 = AbstractC51203Omc.A00.A01(value, bArr, i3, r4.A01 - i3);
                }
                r4.A00 = iA012;
                return;
            } catch (C52321Pkc e) {
                e = e;
                r4.A00 = i;
            } catch (IndexOutOfBoundsException e2) {
                throw new Pcw("CodedOutputStream was writing to a flat byte array and ran out of space.", e2);
            }
        } else {
            r4 = (PTR) this;
            try {
                int length2 = value.length();
                int i4 = length2 * 3;
                int iA015 = A01(i4);
                int i5 = iA015 + i4;
                int i6 = r4.A00;
                if (i5 > i6) {
                    byte[] bArr2 = new byte[i4];
                    int iA016 = AbstractC51203Omc.A00.A01(value, bArr2, 0, i4);
                    r4.A05(iA016);
                    r4.A0I(bArr2, 0, iA016);
                    return;
                }
                if (i5 > i6 - r4.A01) {
                    PTR.A00(r4);
                }
                int iA017 = A01(length2);
                int i7 = r4.A01;
                try {
                    try {
                        if (iA017 == iA015) {
                            int i8 = i7 + iA017;
                            r4.A01 = i8;
                            iA01 = AbstractC51203Omc.A00.A01(value, r4.A04, i8, i6 - i8);
                            r4.A01 = i7;
                            iA00 = (iA01 - i7) - iA017;
                            r4.A0K(iA00);
                        } else {
                            iA00 = AbstractC51203Omc.A00(value);
                            r4.A0K(iA00);
                            iA01 = AbstractC51203Omc.A00.A01(value, r4.A04, r4.A01, iA00);
                        }
                        r4.A01 = iA01;
                        r4.A02 += iA00;
                        return;
                    } catch (ArrayIndexOutOfBoundsException e3) {
                        throw new Pcw("CodedOutputStream was writing to a flat byte array and ran out of space.", e3);
                    }
                } catch (C52321Pkc e4) {
                    r4.A02 -= r4.A01 - i7;
                    r4.A01 = i7;
                    throw e4;
                }
            } catch (C52321Pkc e5) {
                e = e5;
            }
        }
        A01.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
        byte[] bytes = value.getBytes(AbstractC53355QDl.A04);
        try {
            int length3 = bytes.length;
            r4.A05(length3);
            r4.A0I(bytes, 0, length3);
        } catch (IndexOutOfBoundsException e6) {
            throw new Pcw("CodedOutputStream was writing to a flat byte array and ran out of space.", e6);
        }
    }
}
