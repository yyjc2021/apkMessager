package p000X;

import com.facebook.tigon.TigonBodyStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* renamed from: X.LCv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44928LCv extends OutputStream {
    public ByteBuffer A00;
    public boolean A01;
    public final int A02;
    public final TigonBodyStream A03;
    public final /* synthetic */ C677335j A04;

    public C44928LCv(TigonBodyStream tigonBodyStream, C677335j c677335j, int i) {
        this.A04 = c677335j;
        int iMax = Math.max(i, 4096);
        this.A02 = iMax;
        this.A00 = ByteBuffer.allocateDirect(iMax);
        this.A03 = tigonBodyStream;
    }

    public void A00() {
        if (this.A00.position() > 0) {
            TigonBodyStream tigonBodyStream = this.A03;
            ByteBuffer byteBuffer = this.A00;
            if (1 == tigonBodyStream.transferBytes(byteBuffer, byteBuffer.position())) {
                this.A01 = true;
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        if (!this.A00.hasRemaining()) {
            A00();
            this.A00 = ByteBuffer.allocateDirect(this.A02);
        }
        if (this.A01) {
            return;
        }
        AnonymousClass066.A05(this.A00.hasRemaining());
        this.A00.put((byte) i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            if (!this.A00.hasRemaining()) {
                A00();
                this.A00 = ByteBuffer.allocateDirect(this.A02);
            }
            if (!this.A01) {
                boolean zHasRemaining = this.A00.hasRemaining();
                if (zHasRemaining) {
                    int iMin = Math.min(this.A00.remaining(), i2);
                    this.A00.put(bArr, i, iMin);
                    i += iMin;
                    i2 -= iMin;
                } else {
                    AnonymousClass066.A05(zHasRemaining);
                    throw C0RU.createAndThrow();
                }
            } else {
                return;
            }
        }
    }
}
