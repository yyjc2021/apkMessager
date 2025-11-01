package p000X;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.Rak */
/* loaded from: classes10.dex */
public final class C55129Rak implements InterfaceC56200Ry1 {
    public byte A00;
    public int A01;
    public int A02;
    public int A03;
    public InterfaceC56221RyP A04;
    public short A05;

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007a, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    @Override // p000X.InterfaceC56200Ry1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Ckm(C5MX c5mx, long j) throws IOException {
        while (true) {
            int i = this.A01;
            InterfaceC56221RyP interfaceC56221RyP = this.A04;
            if (i == 0) {
                interfaceC56221RyP.DB2(this.A05);
                this.A05 = (short) 0;
                if ((this.A00 & 4) != 0) {
                    break;
                }
                int i2 = this.A03;
                InterfaceC56221RyP interfaceC56221RyP2 = this.A04;
                int i3 = (interfaceC56221RyP2.readByte() & 255) | ((interfaceC56221RyP2.readByte() & 255) << 16) | ((interfaceC56221RyP2.readByte() & 255) << 8);
                this.A01 = i3;
                this.A02 = i3;
                byte b = (byte) (interfaceC56221RyP2.readByte() & 255);
                this.A00 = (byte) (interfaceC56221RyP2.readByte() & 255);
                Logger logger = RJW.A04;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(C53966Qk2.A00(b, this.A00, this.A03, this.A02, true));
                }
                int i4 = interfaceC56221RyP2.readInt() & Integer.MAX_VALUE;
                this.A03 = i4;
                if (b != 9) {
                    C53966Qk2.A01("%s != TYPE_CONTINUATION", Byte.valueOf(b));
                    break;
                }
                if (i4 != i2) {
                    C53966Qk2.A01("TYPE_CONTINUATION streamId changed", new Object[0]);
                    break;
                }
            } else {
                long jCkm = interfaceC56221RyP.Ckm(c5mx, Math.min(j, i));
                if (jCkm != -1) {
                    this.A01 = (int) (this.A01 - jCkm);
                    return jCkm;
                }
            }
        }
        return -1L;
    }

    @Override // p000X.InterfaceC56200Ry1
    public C5MT DEx() {
        return this.A04.DEx();
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
