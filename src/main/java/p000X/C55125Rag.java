package p000X;

import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.Rag, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55125Rag implements InterfaceC56201Ry2 {
    public final /* synthetic */ OutputStream A00;
    public final /* synthetic */ C5MT A01;

    public C55125Rag(OutputStream outputStream, C5MT c5mt) {
        this.A01 = c5mt;
        this.A00 = outputStream;
    }

    @Override // p000X.InterfaceC56201Ry2
    public C5MT DEx() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56201Ry2
    public void DM8(C5MX c5mx, long j) throws IOException {
        long j2 = j;
        AbstractC111845Mb.A00(c5mx.A00, 0L, j2);
        while (j2 > 0) {
            this.A01.A05();
            C111835Ma c111835Ma = c5mx.A01;
            int i = c111835Ma.A00;
            int i2 = c111835Ma.A01;
            int iA09 = AbstractC50863Ofy.A09(j2, i - i2);
            this.A00.write(c111835Ma.A06, i2, iA09);
            int i3 = c111835Ma.A01 + iA09;
            c111835Ma.A01 = i3;
            long j3 = iA09;
            j2 -= j3;
            c5mx.A00 -= j3;
            if (i3 == c111835Ma.A00) {
                c5mx.A01 = c111835Ma.A00();
                C5MZ.A02(c111835Ma);
            }
        }
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        this.A00.close();
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Flushable
    public void flush() throws IOException {
        this.A00.flush();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("sink(");
        return AbstractC50864Ofz.A15(this.A00, sbA0k);
    }
}
