package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.io.IOException;
import java.net.SocketTimeoutException;

/* renamed from: X.Raf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55124Raf implements InterfaceC56201Ry2 {
    public final /* synthetic */ C55496Riq A00;
    public final /* synthetic */ InterfaceC56201Ry2 A01;

    public C55124Raf(C55496Riq c55496Riq, InterfaceC56201Ry2 interfaceC56201Ry2) {
        this.A00 = c55496Riq;
        this.A01 = interfaceC56201Ry2;
    }

    @Override // p000X.InterfaceC56201Ry2
    public C5MT DEx() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56201Ry2
    public void DM8(C5MX c5mx, long j) throws IOException {
        long j2 = j;
        AbstractC111845Mb.A00(c5mx.A00, 0L, j2);
        while (true) {
            long j3 = 0;
            if (j2 <= 0) {
                return;
            }
            C111835Ma c111835Ma = c5mx.A01;
            while (true) {
                j3 += c111835Ma.A00 - c111835Ma.A01;
                if (j3 < j2) {
                    c111835Ma = c111835Ma.A02;
                    if (j3 >= OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED) {
                        break;
                    }
                } else {
                    j3 = j2;
                    break;
                }
            }
            C55496Riq c55496Riq = this.A00;
            c55496Riq.A07();
            try {
                try {
                    this.A01.DM8(c5mx, j3);
                    j2 -= j3;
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
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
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

    @Override // p000X.InterfaceC56201Ry2, java.io.Flushable
    public void flush() throws IOException {
        C55496Riq c55496Riq = this.A00;
        c55496Riq.A07();
        try {
            try {
                this.A01.flush();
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
        sbA0k.append("AsyncTimeout.sink(");
        return AbstractC50864Ofz.A15(this.A01, sbA0k);
    }
}
