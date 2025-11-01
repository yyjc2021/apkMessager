package p000X;

import com.facebook.privacy.hpke.HpkeException;
import com.facebook.privacy.hpke.SodiumBasedHpke;

/* loaded from: classes9.dex */
public final class N6K {
    public static final MRC A00(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        C24750yX.A0G(bArr, 0);
        C18Q.A0W(bArr2, bArr3, bArr4);
        byte[] bArr5 = new byte[32];
        try {
            byte[] bArrSealSingleShotNative = SodiumBasedHpke.sealSingleShotNative(bArr5, bArr, bArr2, bArr3, bArr4);
            C24750yX.A0G(bArrSealSingleShotNative, 1);
            MRC mrc = new MRC();
            mrc.A00 = bArrSealSingleShotNative;
            mrc.A01 = bArr5;
            return mrc;
        } catch (Exception e) {
            String strA1C = AbstractC10760Rg.A1C("Failed to seal single shot: ", e);
            C24750yX.A0G(strA1C, 1);
            throw new HpkeException(strA1C);
        }
    }
}
