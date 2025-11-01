package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6Km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132336Km extends AbstractC51003OiN {
    public static final int A00 = Float.floatToIntBits(Float.NaN);

    @Override // p000X.AbstractC51003OiN
    public C132246Kc A03(C132246Kc c132246Kc) throws C52303PkH {
        int i = c132246Kc.A02;
        if (i == 21 || i == 1342177280 || i == 22 || i == 1610612736) {
            return new C132246Kc(c132246Kc.A03, c132246Kc.A01, 4);
        }
        if (i == 4) {
            return C132246Kc.A04;
        }
        throw new C52303PkH(c132246Kc);
    }

    @Override // p000X.C6KZ
    public void CkS(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferA02;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int i2 = this.A00.A02;
        if (i2 == 21) {
            byteBufferA02 = A02((i / 3) * 4);
            while (iPosition < iLimit) {
                int iFloatToIntBits = Float.floatToIntBits((float) ((((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24)) * 4.656612875245797E-10d));
                if (iFloatToIntBits == A00) {
                    iFloatToIntBits = Float.floatToIntBits(0.0f);
                }
                byteBufferA02.putInt(iFloatToIntBits);
                iPosition += 3;
            }
        } else {
            if (i2 != 22) {
                throw new IllegalStateException();
            }
            byteBufferA02 = A02(i);
            while (iPosition < iLimit) {
                int iFloatToIntBits2 = Float.floatToIntBits((float) (((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24)) * 4.656612875245797E-10d));
                if (iFloatToIntBits2 == A00) {
                    iFloatToIntBits2 = Float.floatToIntBits(0.0f);
                }
                byteBufferA02.putInt(iFloatToIntBits2);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferA02.flip();
    }
}
