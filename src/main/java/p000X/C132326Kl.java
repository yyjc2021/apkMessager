package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6Kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132326Kl extends AbstractC51003OiN {
    @Override // p000X.AbstractC51003OiN
    public C132246Kc A03(C132246Kc c132246Kc) throws C52303PkH {
        int i = c132246Kc.A02;
        if (i != 3) {
            if (i == 2) {
                return C132246Kc.A04;
            }
            if (i != 268435456 && i != 21 && i != 22 && i != 4) {
                throw new C52303PkH(c132246Kc);
            }
        }
        return new C132246Kc(c132246Kc.A03, c132246Kc.A01, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    @Override // p000X.C6KZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CkS(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int i2 = this.A00.A02;
        if (i2 == 3) {
            i *= 2;
        } else if (i2 == 4) {
            i /= 2;
        } else if (i2 == 21) {
            i /= 3;
            i *= 2;
        } else if (i2 != 22) {
            if (i2 != 268435456) {
                throw new IllegalStateException();
            }
        }
        ByteBuffer byteBufferA02 = A02(i);
        int i3 = this.A00.A02;
        if (i3 == 3) {
            while (iPosition < iLimit) {
                byteBufferA02.put((byte) 0);
                byteBufferA02.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i3 == 4) {
            while (iPosition < iLimit) {
                short sMax = (short) (Math.max(-1.0f, Math.min(byteBuffer.getFloat(iPosition), 1.0f)) * 32767.0f);
                byteBufferA02.put((byte) (sMax & 255));
                byteBufferA02.put((byte) ((sMax >> 8) & 255));
                iPosition += 4;
            }
        } else if (i3 == 21) {
            while (iPosition < iLimit) {
                byteBufferA02.put(byteBuffer.get(iPosition + 1));
                byteBufferA02.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i3 == 22) {
            while (iPosition < iLimit) {
                byteBufferA02.put(byteBuffer.get(iPosition + 2));
                byteBufferA02.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else {
            if (i3 != 268435456) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferA02.put(byteBuffer.get(iPosition + 1));
                byteBufferA02.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferA02.flip();
    }
}
