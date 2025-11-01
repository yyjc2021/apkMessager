package p000X;

import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Ria */
/* loaded from: classes10.dex */
public final class C55480Ria extends AbstractC55483Rid {
    public long A00;
    public final /* synthetic */ C55117RaY A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55480Ria(C55117RaY c55117RaY, long j) {
        super(c55117RaY);
        this.A01 = c55117RaY;
        this.A00 = j;
        if (j == 0) {
            A00();
        }
    }

    @Override // p000X.AbstractC55483Rid, p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) throws ProtocolException {
        if (j < 0) {
            throw AbstractC93754aD.A0k("byteCount < 0: ", j);
        }
        if (super.A00) {
            throw AbstractC50865Og0.A0j();
        }
        long j2 = this.A00;
        if (j2 == 0) {
            return -1L;
        }
        long jCkm = super.Ckm(c5mx, Math.min(j2, j));
        if (jCkm == -1) {
            this.A01.A04.A01();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            A00();
            throw protocolException;
        }
        long j3 = this.A00 - jCkm;
        this.A00 = j3;
        if (j3 == 0) {
            A00();
        }
        return jCkm;
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (super.A00) {
            return;
        }
        if (this.A00 != 0) {
            if (!AbstractC54088QoN.A0B(TimeUnit.MILLISECONDS, this, 100)) {
                this.A01.A04.A01();
                A00();
            }
        }
        super.A00 = true;
    }
}
