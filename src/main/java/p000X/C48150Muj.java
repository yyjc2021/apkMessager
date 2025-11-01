package p000X;

import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.Muj */
/* loaded from: classes9.dex */
public final class C48150Muj {
    public final MU7 A00;
    public final PublicKey A01;
    public final byte[] A02;
    public final byte[] A03;
    public final byte[] A04;

    public /* synthetic */ C48150Muj(String str, PublicKey publicKey, byte[] bArr, byte b) throws NoSuchAlgorithmException {
        UUID uuidFromString = UUID.fromString("fdc39538-ce6c-421a-b0be-8d5558467a8f");
        C24750yX.A0C(uuidFromString);
        AbstractC48713NMm abstractC48713NMm = AbstractC48713NMm.$redex_init_class;
        byte[] bArrA1Y = AbstractC44815L6u.A1Y(uuidFromString);
        C24750yX.A0G(str, 1);
        this.A02 = bArrA1Y;
        this.A03 = bArr;
        this.A01 = publicKey;
        RSAPublicKey rSAPublicKey = (RSAPublicKey) publicKey;
        byte[] byteArray = rSAPublicKey.getModulus().toByteArray();
        C24750yX.A0C(byteArray);
        byte[] byteArray2 = rSAPublicKey.getPublicExponent().toByteArray();
        C24750yX.A0C(byteArray2);
        MU7 mu7 = new MU7();
        mu7.A01 = 3;
        mu7.A00 = -257;
        mu7.A03 = byteArray;
        mu7.A02 = byteArray2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = mu7;
        byte[] bArrA1Z = AbstractC44812L6r.A1Z(str);
        C24750yX.A0G(bArrA1Z, 0);
        byte[] bArrA1a = AbstractC44813L6s.A1a(bArrA1Z);
        C24750yX.A0C(bArrA1a);
        byte[] bArr2 = new byte[32];
        int length = bArrA1a.length;
        int i = 32 - length;
        i = i < 0 ? 0 : i;
        int i2 = length - 32;
        i2 = i2 < 0 ? 0 : i2;
        System.arraycopy(bArrA1a, i2, bArr2, i, length - i2);
        byte[] bArrA0R = C14O.A0R(C14O.A0R(bArr2, new byte[]{b}), new byte[4]);
        byte[] bArr3 = new byte[16];
        int length2 = bArrA1Y.length;
        int i3 = 16 - length2;
        i3 = i3 < 0 ? 0 : i3;
        int i4 = length2 - 16;
        i4 = i4 < 0 ? 0 : i4;
        System.arraycopy(bArrA1Y, i4, bArr3, i3, length2 - i4);
        byte[] bArrA0R2 = C14O.A0R(bArrA0R, bArr3);
        int length3 = bArr.length;
        int i5 = 2;
        byte[] bArr4 = new byte[2];
        while (true) {
            i5--;
            if (i5 < 0 || length3 <= 0) {
                break;
            }
            bArr4[i5] = (byte) (length3 & 255);
            length3 >>= 8;
        }
        byte[] bArrA0R3 = C14O.A0R(C14O.A0R(bArrA0R2, bArr4), bArr);
        byte[] bArrA0Z = AbstractC47551MkH.A00.A0Z(AbstractC165637oT.A10(-2, mu7.A02, C18O.A0y(1, mu7.A01), C18O.A0y(3, mu7.A00), C18N.A17(AbstractC22354AkF.A0r(), mu7.A03)));
        C24750yX.A0C(bArrA0Z);
        this.A04 = C14O.A0R(bArrA0R3, bArrA0Z);
    }
}
