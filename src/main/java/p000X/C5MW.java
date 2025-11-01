package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.5MW */
/* loaded from: classes4.dex */
public final class C5MW implements InterfaceC56221RyP {
    public boolean A00;
    public final C5MX A01 = new C5MX();
    public final InterfaceC56200Ry1 A02;

    public C5MW(InterfaceC56200Ry1 interfaceC56200Ry1) {
        this.A02 = interfaceC56200Ry1;
    }

    private long A00(byte b, long j) {
        long jMax = 0;
        if (this.A00) {
            throw AnonymousClass001.A0P("closed");
        }
        if (j < 0) {
            throw C18O.A0T("fromIndex=%s toIndex=%s", AbstractC93754aD.A1a(0L, j));
        }
        while (jMax < j) {
            C5MX c5mx = this.A01;
            long jA04 = c5mx.A04(b, jMax, j);
            if (jA04 != -1) {
                return jA04;
            }
            long j2 = c5mx.A00;
            if (j2 >= j || A01(c5mx, this) == -1) {
                break;
            }
            jMax = Math.max(jMax, j2);
        }
        return -1L;
    }

    public static long A01(C5MX c5mx, C5MW c5mw) {
        return c5mw.A02.Ckm(c5mx, OdexSchemeArtXdex.STATE_PGO_ATTEMPTED);
    }

    public void A02(byte[] bArr) throws EOFException {
        try {
            int length = bArr.length;
            Crg(length);
            C5MX c5mx = this.A01;
            int i = 0;
            while (i < length) {
                int iA03 = c5mx.A03(bArr, i, length - i);
                if (iA03 == -1) {
                    throw new EOFException();
                }
                i += iA03;
            }
        } catch (EOFException e) {
            int i2 = 0;
            while (true) {
                C5MX c5mx2 = this.A01;
                long j = c5mx2.A00;
                if (j <= 0) {
                    throw e;
                }
                int iA032 = c5mx2.A03(bArr, i2, (int) j);
                if (iA032 == -1) {
                    throw new AssertionError();
                }
                i2 += iA032;
            }
        }
    }

    @Override // p000X.InterfaceC56221RyP
    public C5MX ACN() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56221RyP
    public boolean ASh() {
        if (this.A00) {
            throw AnonymousClass001.A0P("closed");
        }
        C5MX c5mx = this.A01;
        return c5mx.ASh() && A01(c5mx, this) == -1;
    }

    @Override // p000X.InterfaceC56221RyP
    public C5MX AcY() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56221RyP
    public long BT9() {
        return A00((byte) 0, Long.MAX_VALUE);
    }

    @Override // p000X.InterfaceC56221RyP
    public long BTA(C111865Md c111865Md) {
        long jMax = 0;
        if (this.A00) {
            throw AnonymousClass001.A0P("closed");
        }
        while (true) {
            C5MX c5mx = this.A01;
            long jA05 = c5mx.A05(c111865Md, jMax);
            if (jA05 != -1) {
                return jA05;
            }
            long j = c5mx.A00;
            if (A01(c5mx, this) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j);
        }
    }

    @Override // p000X.InterfaceC56221RyP
    public InputStream BUD() {
        return new PdC(this);
    }

    @Override // p000X.InterfaceC56221RyP
    public InterfaceC56221RyP Cgp() {
        C5MY c5my = new C5MY();
        c5my.A02 = this;
        C5MX c5mx = this.A01;
        c5my.A01 = c5mx;
        C111835Ma c111835Ma = c5mx.A01;
        c5my.A03 = c111835Ma;
        c5my.A00 = c111835Ma != null ? c111835Ma.A01 : -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C5MW(c5my);
    }

    @Override // p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) {
        if (c5mx == null) {
            throw AnonymousClass001.A0L("sink == null");
        }
        if (j < 0) {
            throw AbstractC93754aD.A0k("byteCount < 0: ", j);
        }
        if (this.A00) {
            throw AnonymousClass001.A0P("closed");
        }
        C5MX c5mx2 = this.A01;
        if (c5mx2.A00 == 0 && A01(c5mx2, this) == -1) {
            return -1L;
        }
        return c5mx2.Ckm(c5mx, Math.min(j, c5mx2.A00));
    }

    @Override // p000X.InterfaceC56221RyP
    public byte[] Ckp(long j) throws EOFException {
        Crg(j);
        return this.A01.Ckp(j);
    }

    @Override // p000X.InterfaceC56221RyP
    public C111865Md Ckq(long j) throws EOFException {
        Crg(j);
        return this.A01.Ckq(j);
    }

    @Override // p000X.InterfaceC56221RyP
    public long Ckw() throws EOFException {
        byte b;
        Crg(1L);
        for (int i = 0; Cr7(i + 1); i++) {
            byte bA01 = this.A01.A01(i);
            if (bA01 >= 48) {
                if (bA01 > 57) {
                    if (bA01 >= 97) {
                        b = 102;
                    } else if (bA01 >= 65) {
                        b = 70;
                    }
                    if (bA01 > b) {
                    }
                }
            }
            if (i == 0) {
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bA01)));
            }
            return this.A01.Ckw();
        }
        return this.A01.Ckw();
    }

    @Override // p000X.InterfaceC56221RyP
    public int Ckx() throws EOFException {
        Crg(4L);
        return this.A01.Ckx();
    }

    @Override // p000X.InterfaceC56221RyP
    public short Cl4() throws EOFException {
        Crg(2L);
        return this.A01.Cl4();
    }

    @Override // p000X.InterfaceC56221RyP
    public String Cl5() {
        return Cl6(Long.MAX_VALUE);
    }

    @Override // p000X.InterfaceC56221RyP
    public String Cl6(long j) throws EOFException {
        if (j < 0) {
            throw AbstractC93754aD.A0k("limit < 0: ", j);
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA00 = A00((byte) 10, j2);
        if (jA00 != -1) {
            return this.A01.A07(jA00);
        }
        if (j2 < Long.MAX_VALUE && Cr7(j2)) {
            C5MX c5mx = this.A01;
            if (c5mx.A01(j2 - 1) == 13 && Cr7(1 + j2) && c5mx.A01(j2) == 10) {
                return c5mx.A07(j2);
            }
        }
        C5MX c5mx2 = new C5MX();
        C5MX c5mx3 = this.A01;
        c5mx3.A0H(c5mx2, 0L, Math.min(32L, c5mx3.A00));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\\n not found: limit=");
        sbA0k.append(Math.min(c5mx3.A00, j));
        sbA0k.append(" content=");
        sbA0k.append(c5mx2.A08().A08());
        throw new EOFException(AnonymousClass001.A0g(sbA0k, '\u2026'));
    }

    @Override // p000X.InterfaceC56221RyP
    public boolean Cr7(long j) {
        C5MX c5mx;
        if (j < 0) {
            throw AbstractC93754aD.A0k("byteCount < 0: ", j);
        }
        if (this.A00) {
            throw AnonymousClass001.A0P("closed");
        }
        do {
            c5mx = this.A01;
            if (c5mx.A00 >= j) {
                return true;
            }
        } while (this.A02.Ckm(c5mx, OdexSchemeArtXdex.STATE_PGO_ATTEMPTED) != -1);
        return false;
    }

    @Override // p000X.InterfaceC56221RyP
    public void Crg(long j) throws EOFException {
        if (!Cr7(j)) {
            throw new EOFException();
        }
    }

    @Override // p000X.InterfaceC56221RyP
    public int Cuh(C111915Mi c111915Mi) throws EOFException {
        C5MX c5mx;
        if (this.A00) {
            throw AnonymousClass001.A0P("closed");
        }
        do {
            c5mx = this.A01;
            int iA02 = c5mx.A02(c111915Mi, true);
            if (iA02 == -1) {
                break;
            }
            if (iA02 != -2) {
                c5mx.DB2(c111915Mi.A01[iA02].A06());
                return iA02;
            }
        } while (A01(c5mx, this) != -1);
        return -1;
    }

    @Override // p000X.InterfaceC56221RyP
    public void DB2(long j) throws EOFException {
        if (this.A00) {
            throw AnonymousClass001.A0P("closed");
        }
        while (j > 0) {
            C5MX c5mx = this.A01;
            if (c5mx.A00 == 0 && A01(c5mx, this) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, c5mx.A00);
            c5mx.DB2(jMin);
            j -= jMin;
        }
    }

    @Override // p000X.InterfaceC56200Ry1
    public C5MT DEx() {
        return this.A02.DEx();
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        this.A02.close();
        this.A01.A0A();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.A00;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        C5MX c5mx = this.A01;
        if (c5mx.A00 == 0 && A01(c5mx, this) == -1) {
            return -1;
        }
        return c5mx.read(byteBuffer);
    }

    @Override // p000X.InterfaceC56221RyP
    public byte readByte() throws EOFException {
        Crg(1L);
        return this.A01.readByte();
    }

    @Override // p000X.InterfaceC56221RyP
    public int readInt() throws EOFException {
        Crg(4L);
        return this.A01.readInt();
    }

    @Override // p000X.InterfaceC56221RyP
    public short readShort() throws EOFException {
        Crg(2L);
        return this.A01.readShort();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("buffer(");
        sbA0k.append(this.A02);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
