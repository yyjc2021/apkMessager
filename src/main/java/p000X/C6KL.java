package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import java.nio.ByteBuffer;

/* renamed from: X.6KL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6KL extends C6KI {
    public int A00;
    public int A01;
    public long A02;

    public C6KL() {
        super(2);
        this.A00 = 32;
    }

    @Override // p000X.C6KI
    public void A01() {
        super.A01();
        this.A01 = 0;
    }

    public boolean A04(C6KI c6ki) {
        ByteBuffer byteBuffer;
        AbstractC116205dI.A05(!c6ki.A00(Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
        AbstractC116205dI.A05(!c6ki.A00(268435456));
        AbstractC116205dI.A05(!c6ki.A00(4));
        int i = this.A01;
        if (i > 0) {
            if (i >= this.A00 || c6ki.A00(Integer.MIN_VALUE) != A00(Integer.MIN_VALUE)) {
                return false;
            }
            ByteBuffer byteBuffer2 = c6ki.A01;
            if (byteBuffer2 != null && (byteBuffer = super.A01) != null && byteBuffer.position() + byteBuffer2.remaining() > 3072000) {
                return false;
            }
        }
        int i2 = this.A01;
        this.A01 = i2 + 1;
        if (i2 == 0) {
            ((C6KI) this).A00 = c6ki.A00;
            if (c6ki.A00(1)) {
                ((AbstractC50902Ogg) this).A00 = 1;
            }
        }
        if (c6ki.A00(Integer.MIN_VALUE)) {
            ((AbstractC50902Ogg) this).A00 = Integer.MIN_VALUE;
        }
        ByteBuffer byteBuffer3 = c6ki.A01;
        if (byteBuffer3 != null) {
            A03(byteBuffer3.remaining());
            super.A01.put(byteBuffer3);
        }
        this.A02 = c6ki.A00;
        return true;
    }
}
