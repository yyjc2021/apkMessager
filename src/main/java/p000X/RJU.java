package p000X;

import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes10.dex */
public final class RJU implements Closeable {
    public static final Logger A06 = AbstractC50863Ofy.A1A(C53966Qk2.class);
    public int A00;
    public C53872Qhj A01;
    public C5MX A02;
    public InterfaceC56220RyO A03;
    public boolean A04;
    public boolean A05;

    public static void A00(RJU rju, byte b, byte b2, int i, int i2) {
        Object[] objArrA1b;
        String str;
        Logger logger = A06;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C53966Qk2.A00(b, b2, i, i2, false));
        }
        int i3 = rju.A00;
        if (i2 > i3) {
            objArrA1b = AbstractC44813L6s.A1b(i3, i2);
            str = "FRAME_SIZE_ERROR length > %d: %d";
        } else {
            if ((Integer.MIN_VALUE & i) == 0) {
                InterfaceC56220RyO interfaceC56220RyO = rju.A03;
                interfaceC56220RyO.DME((i2 >>> 16) & 255);
                interfaceC56220RyO.DME((i2 >>> 8) & 255);
                interfaceC56220RyO.DME(i2 & 255);
                interfaceC56220RyO.DME(b & 255);
                interfaceC56220RyO.DME(b2 & 255);
                interfaceC56220RyO.DMP(i & Integer.MAX_VALUE);
                return;
            }
            objArrA1b = AnonymousClass001.A1Z(i);
            str = "reserved bit set: %s";
        }
        String[] strArr = C53966Qk2.A01;
        throw AnonymousClass001.A0L(AbstractC50865Og0.A0v(str, objArrA1b));
    }

    public synchronized void A01() {
        if (this.A05) {
            throw AnonymousClass001.A0H("closed");
        }
        this.A03.flush();
    }

    public synchronized void A02(int i, long j) throws IOException {
        if (this.A05) {
            throw AnonymousClass001.A0H("closed");
        }
        if (j == 0 || j > 2147483647L) {
            Object[] objArr = {Long.valueOf(j)};
            String[] strArr = C53966Qk2.A01;
            throw AnonymousClass001.A0L(AbstractC50865Og0.A0v("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", objArr));
        }
        A00(this, (byte) 8, (byte) 0, i, 4);
        InterfaceC56220RyO interfaceC56220RyO = this.A03;
        interfaceC56220RyO.DMP((int) j);
        interfaceC56220RyO.flush();
    }

    public synchronized void A03(PfW pfW, int i) throws IOException {
        if (this.A05) {
            throw AnonymousClass001.A0H("closed");
        }
        if (pfW.httpCode == -1) {
            throw AbstractC50863Ofy.A0f();
        }
        A00(this, (byte) 3, (byte) 0, i, 4);
        InterfaceC56220RyO interfaceC56220RyO = this.A03;
        interfaceC56220RyO.DMP(pfW.httpCode);
        interfaceC56220RyO.flush();
    }

    public synchronized void A04(C5MX c5mx, int i, int i2, boolean z) {
        if (this.A05) {
            throw AnonymousClass001.A0H("closed");
        }
        A00(this, (byte) 0, AnonymousClass001.A1N(z ? 1 : 0) ? (byte) 1 : (byte) 0, i, i2);
        if (i2 > 0) {
            this.A03.DM8(c5mx, i2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.A05 = true;
        this.A03.close();
    }
}
