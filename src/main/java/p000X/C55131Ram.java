package p000X;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* renamed from: X.Ram, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55131Ram implements InterfaceC56200Ry1 {
    public final /* synthetic */ C55496Riq A00;
    public final /* synthetic */ InterfaceC56200Ry1 A01;

    public C55131Ram(C55496Riq c55496Riq, InterfaceC56200Ry1 interfaceC56200Ry1) {
        this.A00 = c55496Riq;
        this.A01 = interfaceC56200Ry1;
    }

    @Override // p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) throws IOException {
        C55496Riq c55496Riq = this.A00;
        c55496Riq.A07();
        try {
            try {
                long jCkm = this.A01.Ckm(c5mx, j);
                c55496Riq.A08();
                return jCkm;
            } catch (IOException e) {
                if (!c55496Riq.A09()) {
                    throw e;
                }
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                socketTimeoutException.initCause(e);
                throw socketTimeoutException;
            }
        } catch (Throwable th) {
            c55496Riq.A09();
            throw th;
        }
    }

    @Override // p000X.InterfaceC56200Ry1
    public C5MT DEx() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        C55496Riq c55496Riq = this.A00;
        c55496Riq.A07();
        try {
            try {
                this.A01.close();
                c55496Riq.A08();
            } catch (IOException e) {
                if (!c55496Riq.A09()) {
                    throw e;
                }
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                socketTimeoutException.initCause(e);
                throw socketTimeoutException;
            }
        } catch (Throwable th) {
            c55496Riq.A09();
            throw th;
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AsyncTimeout.source(");
        return AbstractC50864Ofz.A15(this.A01, sbA0k);
    }
}
