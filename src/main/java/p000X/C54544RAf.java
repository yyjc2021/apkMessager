package p000X;

import android.media.MediaCodec;
import com.facebook.proxygen.LigerSamplePolicy;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* renamed from: X.RAf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54544RAf implements InterfaceC55979Rtf {
    public int A00;
    public int A01;
    public long A02;
    public RC0 A03;

    @Override // p000X.InterfaceC55979Rtf
    public AHU B9Y() {
        return null;
    }

    @Override // p000X.InterfaceC55979Rtf
    public void Cj9(ByteBuffer byteBuffer) throws MediaCodec.CryptoException {
        String str;
        C24750yX.A0G(byteBuffer, 0);
        RC0 rc0 = this.A03;
        QGI qgi = rc0.A0E;
        if (qgi == null) {
            str = "audioEncoder";
        } else {
            C53783Qb5 c53783Qb5 = qgi.A00;
            if (c53783Qb5 != null) {
                RB6 rb6A01 = c53783Qb5.A01(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                if (rb6A01 == null) {
                    return;
                }
                ByteBuffer byteBuffer2 = rb6A01.getByteBuffer();
                if (byteBuffer2 == null) {
                    throw AnonymousClass001.A0O();
                }
                byteBuffer2.put(byteBuffer);
                rb6A01.Cwk(byteBuffer.position(), TimeUnit.NANOSECONDS.toMicros((this.A02 * AbstractC50864Ofz.A0K()) / this.A01), 1);
                QGI qgi2 = rc0.A0E;
                if (qgi2 != null) {
                    C53783Qb5 c53783Qb52 = qgi2.A00;
                    if (c53783Qb52 != null) {
                        c53783Qb52.A06(rb6A01);
                        this.A02 += byteBuffer.position() / this.A00;
                        return;
                    }
                }
                str = "audioEncoder";
            }
            str = "encoderCodec";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55979Rtf
    public boolean DAt() {
        return this.A03.DAr();
    }

    @Override // p000X.InterfaceC55979Rtf
    public void DAu(Throwable th) {
        RC0 rc0 = this.A03;
        rc0.A09.set(th);
        if (rc0.DAr()) {
            try {
                rc0.DLJ();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // p000X.InterfaceC55979Rtf
    public void DLJ() throws ExecutionException, InterruptedException {
        this.A03.DLJ();
    }

    @Override // p000X.InterfaceC55979Rtf
    public void cancel() throws Throwable {
        this.A03.cancel();
    }

    @Override // p000X.InterfaceC55979Rtf
    public void flush() {
        this.A03.flush();
    }

    @Override // p000X.InterfaceC55979Rtf
    public void release() throws Throwable {
        this.A03.release();
    }
}
