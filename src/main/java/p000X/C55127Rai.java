package p000X;

import java.io.IOException;
import java.net.ProtocolException;

/* renamed from: X.Rai, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55127Rai implements InterfaceC56201Ry2 {
    public long A00;
    public boolean A01;
    public boolean A02;
    public final InterfaceC56201Ry2 A03;
    public final /* synthetic */ QOG A04;

    public C55127Rai(QOG qog, InterfaceC56201Ry2 interfaceC56201Ry2) {
        this.A04 = qog;
        if (interfaceC56201Ry2 == null) {
            throw AnonymousClass001.A0L("delegate == null");
        }
        this.A03 = interfaceC56201Ry2;
    }

    private IOException A00(IOException iOException) {
        if (this.A02) {
            return iOException;
        }
        this.A02 = true;
        QOG qog = this.A04;
        if (iOException != null) {
            QOG.A00(iOException, qog);
        }
        return qog.A03.A02(iOException, qog, true, false);
    }

    @Override // p000X.InterfaceC56201Ry2
    public C5MT DEx() {
        return this.A03.DEx();
    }

    @Override // p000X.InterfaceC56201Ry2
    public void DM8(C5MX c5mx, long j) throws IOException {
        if (this.A01) {
            throw AbstractC50865Og0.A0j();
        }
        long j2 = this.A00 + j;
        if (j2 > 0) {
            throw new ProtocolException(AbstractC10760Rg.A0j("expected ", " bytes but received ", 0L, j2));
        }
        try {
            this.A03.DM8(c5mx, j);
            this.A00 += j;
        } catch (IOException e) {
            throw A00(e);
        }
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        if (this.A00 != 0) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            this.A03.close();
            A00(null);
        } catch (IOException e) {
            throw A00(e);
        }
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.A03.flush();
        } catch (IOException e) {
            throw A00(e);
        }
    }

    public String toString() {
        return AbstractC10760Rg.A0x(AnonymousClass001.A0X(this), "(", this.A03.toString(), ")");
    }
}
