package p000X;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.5MV */
/* loaded from: classes4.dex */
public final class C5MV implements InterfaceC56200Ry1 {
    public final /* synthetic */ InputStream A00;
    public final /* synthetic */ C5MT A01;

    public C5MV(InputStream inputStream, C5MT c5mt) {
        this.A01 = c5mt;
        this.A00 = inputStream;
    }

    @Override // p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) throws IOException {
        if (j < 0) {
            throw AbstractC93754aD.A0k("byteCount < 0: ", j);
        }
        if (j == 0) {
            return 0L;
        }
        try {
            this.A01.A05();
            C111835Ma c111835MaA09 = c5mx.A09(1);
            int i = this.A00.read(c111835MaA09.A06, c111835MaA09.A00, (int) Math.min(j, 8192 - r4));
            if (i == -1) {
                if (c111835MaA09.A01 != c111835MaA09.A00) {
                    return -1L;
                }
                C5MZ.A01(c5mx, c111835MaA09);
                return -1L;
            }
            c111835MaA09.A00 += i;
            long j2 = i;
            c5mx.A00 += j2;
            return j2;
        } catch (AssertionError e) {
            if (e.getCause() == null || e.getMessage() == null || !e.getMessage().contains(AbstractC50862Ofx.A00(238))) {
                throw e;
            }
            throw new IOException(e);
        }
    }

    @Override // p000X.InterfaceC56200Ry1
    public C5MT DEx() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.A00.close();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("source(");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
