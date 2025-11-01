package p000X;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rao, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55133Rao implements InterfaceC56200Ry1 {
    public int A00 = 0;
    public final CRC32 A01 = new CRC32();
    public final Inflater A02;
    public final InterfaceC56221RyP A03;
    public final C55128Raj A04;

    public C55133Rao(InterfaceC56200Ry1 interfaceC56200Ry1) {
        if (interfaceC56200Ry1 == null) {
            throw AnonymousClass001.A0L("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.A02 = inflater;
        C5MW c5mw = new C5MW(interfaceC56200Ry1);
        this.A03 = c5mw;
        C55128Raj c55128Raj = new C55128Raj();
        c55128Raj.A02 = c5mw;
        c55128Raj.A01 = inflater;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c55128Raj;
    }

    public static void A00(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw AnonymousClass001.A0H(String.format("%s: actual 0x%08x != expected 0x%08x", AbstractC44815L6u.A1Z(str, i2, i)));
        }
    }

    private void A01(C5MX c5mx, long j, long j2) {
        C111835Ma c111835Ma = c5mx.A01;
        while (j >= c111835Ma.A00 - c111835Ma.A01) {
            j -= c111835Ma.A00 - c111835Ma.A01;
            c111835Ma = c111835Ma.A02;
        }
        while (j2 > 0) {
            int iA09 = AbstractC50863Ofy.A09(c111835Ma.A00 - r3, j2);
            this.A01.update(c111835Ma.A06, (int) (c111835Ma.A01 + j), iA09);
            j2 -= iA09;
            c111835Ma = c111835Ma.A02;
            j = 0;
        }
    }

    @Override // p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) throws DataFormatException, IOException {
        long j2 = 0;
        if (j < 0) {
            throw AbstractC93754aD.A0k("byteCount < 0: ", j);
        }
        if (j != 0) {
            int i = this.A00;
            if (i == 0) {
                InterfaceC56221RyP interfaceC56221RyP = this.A03;
                interfaceC56221RyP.Crg(10L);
                C5MX c5mxACN = interfaceC56221RyP.ACN();
                byte bA01 = c5mxACN.A01(3L);
                boolean z = false;
                if (((bA01 >> 1) & 1) == 1) {
                    z = true;
                    A01(c5mxACN, 0L, 10L);
                }
                A00("ID1ID2", 8075, interfaceC56221RyP.readShort());
                interfaceC56221RyP.DB2(8L);
                if (((bA01 >> 2) & 1) == 1) {
                    interfaceC56221RyP.Crg(2L);
                    if (z) {
                        A01(c5mxACN, 0L, 2L);
                    }
                    long jCl4 = c5mxACN.Cl4() & 65535;
                    interfaceC56221RyP.Crg(jCl4);
                    if (z) {
                        A01(c5mxACN, 0L, jCl4);
                    }
                    interfaceC56221RyP.DB2(jCl4);
                }
                if (((bA01 >> 3) & 1) == 1) {
                    long jBT9 = interfaceC56221RyP.BT9();
                    if (jBT9 == -1) {
                        throw AbstractC50863Ofy.A0c();
                    }
                    if (z) {
                        A01(c5mxACN, 0L, jBT9 + 1);
                    }
                    interfaceC56221RyP.DB2(jBT9 + 1);
                }
                if (((bA01 >> 4) & 1) == 1) {
                    long jBT92 = interfaceC56221RyP.BT9();
                    if (jBT92 == -1) {
                        throw AbstractC50863Ofy.A0c();
                    }
                    if (z) {
                        A01(c5mxACN, 0L, jBT92 + 1);
                    }
                    interfaceC56221RyP.DB2(jBT92 + 1);
                }
                if (z) {
                    short sCl4 = interfaceC56221RyP.Cl4();
                    CRC32 crc32 = this.A01;
                    A00("FHCRC", sCl4, (short) crc32.getValue());
                    crc32.reset();
                }
                this.A00 = 1;
                i = 1;
            }
            j2 = -1;
            if (i == 1) {
                long j3 = c5mx.A00;
                long jCkm = this.A04.Ckm(c5mx, j);
                if (jCkm != -1) {
                    A01(c5mx, j3, jCkm);
                    return jCkm;
                }
                this.A00 = 2;
            } else if (i == 2) {
            }
            InterfaceC56221RyP interfaceC56221RyP2 = this.A03;
            A00("CRC", interfaceC56221RyP2.Ckx(), (int) this.A01.getValue());
            A00("ISIZE", interfaceC56221RyP2.Ckx(), (int) this.A02.getBytesWritten());
            this.A00 = 3;
            if (!interfaceC56221RyP2.ASh()) {
                throw AnonymousClass001.A0H("gzip finished without exhausting source");
            }
        }
        return j2;
    }

    @Override // p000X.InterfaceC56200Ry1
    public C5MT DEx() {
        return this.A03.DEx();
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A04.close();
    }
}
