package p000X;

import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Ric */
/* loaded from: classes10.dex */
public final class C55482Ric extends AbstractC55483Rid {
    public long A00;
    public boolean A01;
    public final C54056QnG A02;
    public final /* synthetic */ C55117RaY A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55482Ric(C54056QnG c54056QnG, C55117RaY c55117RaY) {
        super(c55117RaY);
        this.A03 = c55117RaY;
        this.A00 = -1L;
        this.A01 = true;
        this.A02 = c54056QnG;
    }

    @Override // p000X.AbstractC55483Rid, p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) throws ProtocolException, NumberFormatException {
        if (j < 0) {
            throw AbstractC93754aD.A0k("byteCount < 0: ", j);
        }
        if (super.A00) {
            throw AbstractC50865Og0.A0j();
        }
        if (!this.A01) {
            return -1L;
        }
        long j2 = this.A00;
        if (j2 == 0 || j2 == -1) {
            if (j2 != -1) {
                this.A03.A06.Cl5();
            }
            try {
                C55117RaY c55117RaY = this.A03;
                InterfaceC56221RyP interfaceC56221RyP = c55117RaY.A06;
                this.A00 = interfaceC56221RyP.Ckw();
                String strTrim = interfaceC56221RyP.Cl5().trim();
                long j3 = this.A00;
                if (j3 < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException(AbstractC10760Rg.A0u("expected chunk size and optional extensions but was \"", strTrim, "\"", j3));
                }
                if (j3 == 0) {
                    this.A01 = false;
                    Qm5 qm5A00 = C55117RaY.A00(c55117RaY);
                    c55117RaY.A02 = qm5A00;
                    AbstractC53965Qk1.A01(c55117RaY.A03.A0F, qm5A00, this.A02);
                    A00();
                }
                if (!this.A01) {
                    return -1L;
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }
        long jCkm = super.Ckm(c5mx, Math.min(j, this.A00));
        if (jCkm != -1) {
            this.A00 -= jCkm;
            return jCkm;
        }
        this.A03.A04.A01();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        A00();
        throw protocolException;
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (super.A00) {
            return;
        }
        if (this.A01) {
            if (!AbstractC54088QoN.A0B(TimeUnit.MILLISECONDS, this, 100)) {
                this.A03.A04.A01();
                A00();
            }
        }
        super.A00 = true;
    }
}
