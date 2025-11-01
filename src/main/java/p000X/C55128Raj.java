package p000X;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* renamed from: X.Raj */
/* loaded from: classes10.dex */
public final class C55128Raj implements InterfaceC56200Ry1 {
    public int A00;
    public Inflater A01;
    public InterfaceC56221RyP A02;
    public boolean A03;

    @Override // p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) throws DataFormatException, IOException {
        boolean z;
        if (j < 0) {
            throw AbstractC93754aD.A0k("byteCount < 0: ", j);
        }
        if (this.A03) {
            throw AbstractC50865Og0.A0j();
        }
        if (j == 0) {
            return 0L;
        }
        do {
            Inflater inflater = this.A01;
            z = false;
            if (inflater.needsInput()) {
                int i = this.A00;
                if (i != 0) {
                    int remaining = i - this.A01.getRemaining();
                    this.A00 -= remaining;
                    this.A02.DB2(remaining);
                }
                if (inflater.getRemaining() != 0) {
                    throw AnonymousClass001.A0P("?");
                }
                InterfaceC56221RyP interfaceC56221RyP = this.A02;
                if (interfaceC56221RyP.ASh()) {
                    z = true;
                } else {
                    C111835Ma c111835Ma = interfaceC56221RyP.ACN().A01;
                    int i2 = c111835Ma.A00;
                    int i3 = c111835Ma.A01;
                    int i4 = i2 - i3;
                    this.A00 = i4;
                    inflater.setInput(c111835Ma.A06, i3, i4);
                }
            }
            try {
                C111835Ma c111835MaA09 = c5mx.A09(1);
                int i5 = c111835MaA09.A00;
                int iA09 = AbstractC50863Ofy.A09(j, 8192 - i5);
                Inflater inflater2 = this.A01;
                int iInflate = inflater2.inflate(c111835MaA09.A06, i5, iA09);
                if (iInflate > 0) {
                    c111835MaA09.A00 += iInflate;
                    long j2 = iInflate;
                    c5mx.A00 += j2;
                    return j2;
                }
                if (inflater2.finished() || inflater2.needsDictionary()) {
                    int i6 = this.A00;
                    if (i6 != 0) {
                        int remaining2 = i6 - this.A01.getRemaining();
                        this.A00 -= remaining2;
                        this.A02.DB2(remaining2);
                    }
                    if (c111835MaA09.A01 != c111835MaA09.A00) {
                        return -1L;
                    }
                    c5mx.A01 = c111835MaA09.A00();
                    C5MZ.A02(c111835MaA09);
                    return -1L;
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!z);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // p000X.InterfaceC56200Ry1
    public C5MT DEx() {
        return this.A02.DEx();
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.A03) {
            return;
        }
        this.A01.end();
        this.A03 = true;
        this.A02.close();
    }
}
