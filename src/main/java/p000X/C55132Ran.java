package p000X;

import java.io.IOException;
import java.net.ProtocolException;

/* renamed from: X.Ran, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55132Ran implements InterfaceC56200Ry1 {
    public long A00;
    public boolean A01;
    public boolean A02;
    public final InterfaceC56200Ry1 A03;
    public final long A04;
    public final /* synthetic */ QOG A05;

    public C55132Ran(QOG qog, InterfaceC56200Ry1 interfaceC56200Ry1, long j) {
        this.A05 = qog;
        if (interfaceC56200Ry1 == null) {
            throw AnonymousClass001.A0L("delegate == null");
        }
        this.A03 = interfaceC56200Ry1;
        this.A04 = j;
        if (j == 0) {
            A00(null);
        }
    }

    private IOException A00(IOException iOException) {
        if (this.A02) {
            return iOException;
        }
        this.A02 = true;
        QOG qog = this.A05;
        if (iOException != null) {
            QOG.A00(iOException, qog);
        }
        return qog.A03.A02(iOException, qog, false, true);
    }

    @Override // p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) throws IOException {
        if (this.A01) {
            throw AbstractC50865Og0.A0j();
        }
        try {
            long jCkm = this.A03.Ckm(c5mx, j);
            if (jCkm == -1) {
                A00(null);
                return -1L;
            }
            long j2 = this.A00 + jCkm;
            long j3 = this.A04;
            if (j3 != -1 && j2 > j3) {
                throw new ProtocolException(AbstractC10760Rg.A0j("expected ", " bytes but received ", j3, j2));
            }
            this.A00 = j2;
            if (j2 == j3) {
                A00(null);
            }
            return jCkm;
        } catch (IOException e) {
            throw A00(e);
        }
    }

    @Override // p000X.InterfaceC56200Ry1
    public C5MT DEx() {
        return this.A03.DEx();
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        try {
            this.A03.close();
            A00(null);
        } catch (IOException e) {
            throw A00(e);
        }
    }

    public String toString() {
        return AbstractC10760Rg.A0x(AnonymousClass001.A0X(this), "(", this.A03.toString(), ")");
    }
}
